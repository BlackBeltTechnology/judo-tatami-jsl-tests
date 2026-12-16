#!/usr/bin/env bash
set -e

# Runs from the repository root. JUDO_MVN selects the Maven like judo.sh: unset or empty means mvnd, falling back to the
# project's ./mvnw with one notice when mvnd is not available; JUDO_MVN=mvnw selects the wrapper (pinned Maven, no daemon);
# JUDO_MVN=mvnd requires mvnd (also with a path); any other value is rejected. JUDO_SDKMAN=0 skips sdkman (JDK and mvnd
# come from the environment); otherwise sdk env applies .sdkmanrc, and a failing sdk env only prints a message.
cd "$(dirname "${BASH_SOURCE[0]}")"
PROJECT_ROOT="$(pwd -P)"

# Syntax only, before anything else runs.
name="${JUDO_MVN:-}"
name="${name##*[/\\]}"
if [ -n "${JUDO_MVN:-}" ]; then
    case "$name" in
        mvnd | mvnd.cmd | mvnd.exe) ;;
        mvnw | mvnw.cmd)
            dir="${JUDO_MVN%[/\\]*}"
            if [ "$name" != "$JUDO_MVN" ] && ! { [ -d "${dir:-/}" ] && [ "$(cd "${dir:-/}" && pwd -P)" = "$PROJECT_ROOT" ]; }; then
                echo "JUDO_MVN must name mvnd (file name mvnd, mvnd.cmd or mvnd.exe, also with a path) or the Maven wrapper of this project (mvnw or mvnw.cmd), got: $JUDO_MVN" >&2
                exit 22
            fi
            ;;
        *)
            echo "JUDO_MVN must name mvnd (file name mvnd, mvnd.cmd or mvnd.exe, also with a path) or the Maven wrapper of this project (mvnw or mvnw.cmd), got: $JUDO_MVN" >&2
            echo "Unset JUDO_MVN, or leave it empty, to build with mvnd (falling back to ./mvnw); JUDO_MVN=mvnw selects the wrapper." >&2
            exit 22
            ;;
    esac
fi

if [ "${JUDO_SDKMAN:-}" != "0" ]; then
    if [ -f "$HOME/.sdkman/bin/sdkman-init.sh" ]; then
        # shellcheck disable=SC1091
        source "$HOME/.sdkman/bin/sdkman-init.sh"
    fi
    if type sdk > /dev/null 2>&1; then
        sdk env || echo "sdkman could not apply the project's .sdkmanrc; continuing with the current environment (JUDO_SDKMAN=0 skips sdkman)." >&2
    else
        echo "sdkman is not installed; continuing with the current environment (JUDO_SDKMAN=0 skips sdkman)." >&2
    fi
fi

# Resolved after sdkman, which may put mvnd on the PATH.
MVN=./mvnw
MVN_IS_MVND=0
case "$name" in
    mvnw | mvnw.cmd)
        echo "Maven wrapper selected through JUDO_MVN: ./mvnw (the project's pinned Maven, no daemon)" >&2
        ;;
    mvnd | mvnd.cmd | mvnd.exe)
        MVN="$JUDO_MVN"
        case "$MVN" in *\\*) MVN=$(cygpath -u "$MVN" 2>/dev/null || printf '%s' "$MVN") ;; esac
        found=1
        case "$MVN" in
            */*) [ -x "$MVN" ] && found=0 ;;
            *)
                command -v "$MVN" > /dev/null 2>&1 && found=0
                if [ $found -ne 0 ] && [ "$MVN" = "mvnd" ]; then
                    case "${OSTYPE:-}" in msys* | cygwin*) command -v mvnd.cmd > /dev/null 2>&1 && MVN=mvnd.cmd && found=0 ;; esac
                fi
                ;;
        esac
        if [ $found -ne 0 ]; then
            echo "JUDO_MVN=$JUDO_MVN cannot be executed (no mvnd found). Install it (sdk env applies the project's .sdkmanrc) or run with JUDO_MVN=mvnw." >&2
            exit 22
        fi
        MVN_IS_MVND=1
        echo "Maven daemon selected through JUDO_MVN: $JUDO_MVN (it uses its own embedded Maven, not the project's mvnw)" >&2
        ;;
    *)
        candidate=""
        if command -v mvnd > /dev/null 2>&1; then
            candidate=mvnd
        else
            case "${OSTYPE:-}" in msys* | cygwin*) command -v mvnd.cmd > /dev/null 2>&1 && candidate=mvnd.cmd ;; esac
        fi
        if [ -n "$candidate" ]; then
            MVN="$candidate"
            MVN_IS_MVND=1
        else
            echo "mvnd is not available (sdkman off or install failed), using the project's ./mvnw instead; JUDO_MVN=mvnw selects it explicitly." >&2
        fi
        ;;
esac

MVN_OPTS=(
    -V
    -Dhttp.keepAlive=false
    -Dmaven.wagon.http.pool=false
    -Dmaven.wagon.httpconnectionManager.ttlSeconds=120
    --no-transfer-progress
    --color always
    --fail-fast
    -e
)
if [ $MVN_IS_MVND -eq 1 ]; then
    MVN_OPTS+=(-Dmvnd.threads=4)
    echo "Stop mvnd..."
    "$MVN" --stop
fi

# Tests skipped here: they assert the committed reference roots, which this very script regenerates.
echo "Build tests project generator..."
"$MVN" "${MVN_OPTS[@]}" -DgeneratorCompile=true -DskipTests clean install

echo "Regenerate test model configurations..."
"$MVN" "${MVN_OPTS[@]}" -DmodulesGeneration=true install

cp -rf ./target/tatami-jsl-tests-project/* ./
cp -rf ./target/tatami-jsl-tests-project/.github/* ./.github/
