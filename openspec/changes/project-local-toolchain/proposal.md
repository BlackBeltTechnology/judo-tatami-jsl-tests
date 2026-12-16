## Why

This change is part of the multi-module feature: **project-local-toolchain**

### Master Feature Context
> Master change for feature `project-local-toolchain` (JNG-6469, branch `feature/JNG-6469_ProjectLocalToolchain`).
> Module changes (template-local deltas, created or continued at ship time by the orchestra planner):
> - `template/judo-esm-fullstack-project-template`: draft exists (`template-resources`, `template-test`). It also needs
>   `template-application` (web-root custom-frontend slot) and `template-helpers` (`mavenVersion`, node/pnpm defaults,
>   `customFrontendDir`/`customFrontendDist`). Align it with this master change at ship time.
> - `template/judo-jsl-fullstack-karaf-project-template`: `root-templates`, `application-templates`, `template-helpers`,
>   `template-integration-tests`.
> - `template/judo-ui-react-template`: `application-structure`, `code-generation`, `integration-testing`.
> - `template/judo-ui-e2e-template`: `playwright-template-generator`, `playwright-template-itest`.
> - `runtime/judo-tatami-tests`, `runtime/judo-tatami-jsl-tests`: generator-template and reference projects.
>
> Scope (prospective, confirmed at branch fan-out): `judo-ui-react-template` (rank 6), `judo-ui-e2e-template` (rank 7),
> `judo-esm-fullstack-project-template` and `judo-jsl-fullstack-karaf-project-template` (rank 10),
> `judo-tatami-tests` and `judo-tatami-jsl-tests` (rank 11), `judo-versions` (rank 12, pins at closeout).

## Why

Generated JUDO projects depend on tools installed outside the project:

- Both fullstack templates generate a `judo.sh` that runs Maven through a global `mvnd` (ESM 13, JSL 12 call sites) and a global `mvn` (version evaluation). sdkman installs both machine-wide (`.sdkmanrc`: `maven=3.9.10`, `mvnd=1.0.2`). No Maven wrapper is generated.
- Node and pnpm are pinned only inside Maven (`.nodejs/`). Day-to-day frontend work (`pnpm dev`, vitest, biome, Playwright, `node --inspect`) runs on whatever global node and pnpm are installed.
- Generated React actor frontends ship `setup-node-env.sh`, which installs NVM globally with `curl | bash`. The Playwright e2e README tells users to install NVM, Node 18.15.0 and pnpm globally. Several generated READMEs and a helper script use bare `mvn`.

A real project (GhibliPOC) shows the drift: global node 24.15.0 vs pinned 24.13.1, `./mvnw test` not running the frontend tests, agents and pipelines calling bare `mvn`/`npm`. The rule for JUDO projects is **project-local wrappers only** (`./mvnw`, `./pnpmw`). `mvnd` is allowed only as an explicit opt-in. The templates own the build, so they must make the rule the default for new projects and reachable for existing ones through `./judo.sh update` + `./judo.sh generate-root`.

## What Changes

- **Maven wrapper (ESM, JSL, product-test reference roots)**: generated `mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties` (script-only, `mavenVersion` default 3.9.10, i.e. today's Maven; mirrors via `MVNW_REPOURL`), committed together with `.sdkmanrc` and a new root `.gitattributes` (CRLF `.cmd`). Upgrade stays the standard `./judo.sh update` + `./judo.sh generate-root`. A hand-made wrapper is replaced.
- **`judo.sh` Maven selection** (change `mvnd-default`): build commands use `mvnd` by default, falling back to the project's `mvnw` with one stderr notice when mvnd is not available after sdkman. `JUDO_MVN=mvnw` selects the wrapper, `JUDO_MVN=mvnd` requires mvnd, any other value is an error. Version evaluation and other helpers always use `mvnw` against `MODEL_DIR` from any working directory. `regenerate-project.sh` selects Maven the same way and guards `sdk env`.
- **sdkman**: generated `.sdkmanrc` pins only `java` and `mvnd`. `judo.sh` applies it from the project root (`sdk env install`), and `JUDO_SDKMAN=0` skips sdkman (CI, tests).
- **`pnpmw`**: generated root wrapper with the node/pnpm versions baked in. It provisions `.nodejs/` through `mvnw` only when needed, runs the pinned pnpm on the pinned node, keeps a real TTY on POSIX shells, works under Git Bash, and never lets pnpm switch to a `packageManager` version.
- **One version source**: every node/pnpm pin (module poms, `pnpmw`, React `.nvmrc`) and the frontend-maven-plugin version come from one default per template, overridable through `nodeVersion`/`pnpmVersion`. Pins stay in the modules, as `model-build-pipeline` requires and JNG-6459's separate JSL e2e directory needs.
- **Custom-frontend slot (ESM)**: opt-in `customFrontendDir` (+ `customFrontendDist`, default `dist`) makes `web-root` build a hand-written SPA in its own `.nodejs/web-root`: install/build before packaging, `test` in `test` (honours `skipTests` and `maven.test.skip`), `lint` in `verify`, e2e behind a profile. Conflicting or invalid settings are rejected at generation. It replaces full `web-root/pom.xml.hbs` overrides.
- **React actor frontends**: no more `setup-node-env.sh` (**BREAKING** for anyone running it by hand). The README writes every command as `pnpmw …` and names the expected pnpm/Node versions for other setups. No `packageManager` field.
- **Playwright e2e**: the README drops the global NVM/Node/pnpm instructions and the hard-coded Node version, and uses the project wrapper.
- **Generated docs and scripts**: root/application/module READMEs, `keycloak-theme/test-theme-with-compose.sh`, the `judo.sh` usage and (ESM) `AGENTS.md` use only `./judo.sh`, `./mvnw`, `./pnpmw`.
- **Product tests**: `judo-tatami-tests` and `judo-tatami-jsl-tests` mirror the root contract in their own generator-templates, regenerate and commit their reference projects, and stay green.
- **Verification by execution**: ESM and JSL template builds run a POSIX smoke test of the generated wrappers and `judo.sh` Maven selection (no global `mvn`, decoy global node/pnpm).

## Capabilities

### New Capabilities
- `project-toolchain`: the local build toolchain of a generated JUDO fullstack project. Covers the Maven wrapper, `judo.sh` Maven selection, the sdkman scope, `pnpmw` and the one-source node/pnpm versions, the custom-frontend lifecycle, the generated frontend/e2e modules' use of the project wrapper, generated docs/scripts, and the product-test reference roots.

### Modified Capabilities
- `model-build-pipeline`: the workflow-layout "unchanged" requirement allows the `project-toolchain` outputs, which change identically in both layouts. Module poms keep their node/pnpm properties.
- `actor-frontend-selection`: "HUMAN-only models are unaffected" refers to the reviewed baselines, which later capabilities may re-capture.

Template-local deltas live in the module changes listed above.

## Impact

- **Templates**: ESM/JSL `-root` (`judo.sh.hbs`, `pom.xml.hbs`, `sdkmanrc`, README, new wrapper and `pnpmw` templates, `fullstack-project.yaml`; `AGENTS.md.hbs` ESM). ESM/JSL `-application` (`sdkmanrc`, module poms' default source, READMEs, keycloak-theme script; ESM `web-root`). ESM/JSL `-common` helpers. `judo-ui-react-template` (`ui-react.yaml`, `setup-node-env.sh.hbs` removed, `README.md.hbs`, `package.json.hbs`, new test). `judo-ui-e2e-template` (`README.md.hbs`, itest check).
- **Product tests**: generator-templates and all committed reference projects of `judo-tatami-tests` (8) and `judo-tatami-jsl-tests` (1).
- **Generated projects**: after the upgrade steps, wrappers are present, `judo.sh`/poms/`.sdkmanrc` are rewritten, and an unmodified `setup-node-env.sh` is removed. Full overrides (`judo.sh.hbs`, `web-root/pom.xml.hbs`) must be merged by hand. `AGENTS.md` is one-shot and not updated in existing projects.
- **Out of scope**: `judo-jsl-springboot-archetype` (decided: not yet), override drift detection (`judo-generator-commons`), agent-side enforcement and overlay (JUDO pi plugin, follow-up of JNG-6380), JSL `customFrontendDir`, module developer scripts.
- **Compatibility / rollback**: custom-frontend slot is opt-in. `JUDO_MVN=mvnw` selects the pinned wrapper (the daemon is the default). Pinning the previous template versions restores the old output.


### Module-Specific Context (judo-tatami-jsl-tests)
# judo-tatami-jsl-tests — module agent doctrine

## Module purpose

`judo-tatami-jsl-tests` is the **JSL-front-end proof of the Tatami chain**: it
takes a model written in the JSL textual DSL (`models/<Name>/src/main/model/*.jsl`
— entities, typed value declarations, `widget` bindings, enums, actors), runs
the `judo-tatami-jsl` transformation chain over it (JSL → PSM → ASM / RDBMS /
expression / OpenAPI / SDK on the server side, JSL → UI model → React frontend
on the client side), assembles the result into a Karaf feature and Docker
image, boots it against Keycloak, and drives the running frontend with
Playwright. What is under test is the whole chain from textual model to running
application, not any single class.

The current fixture is `ActionGroupTest` with one test actor
(`ActionGroupTest::God`, `playwrightTest: true`) — a deliberately small model
that exercises action grouping on the generated UI end to end. A failure here
means either the JSL parser/metamodel, one of the downstream transformations,
or one of the generators emitted something the previous revision did not; the
narrow fixture is what makes that fault localisable.

**Difference from `judo-tatami-tests`:** identical intent, different model front
end. `judo-tatami-tests` drives the *same* downstream transformations from
graphically authored ESM models (`.model` + Sirius `.aird`) across ~28 fixtures;
this repo drives them from JSL text. JSL also carries UI intent directly
(`widget` declarations in the model source), so this reactor is the one that
proves the JSL→UI path, where `judo-tatami-tests` proves the ESM→UI (`esm2ui`)
path. A break in exactly one of the two localises the fault to that front end;
a break in both points at the shared core.

The repo is, secondarily, **a generator of itself**: `test-models.yaml` plus the
Handlebars template bundle expand into the model POMs, GitHub workflows, Karaf
feature descriptors and shell scripts committed here. Generated files carry an
XML/HTML marker comment naming their factory expression, path expression and
template — hand-editing one is a defect; edit the registry or the template and
run `./regenerate-project.sh`.

**Repository:** BlackBeltTechnology/judo-tatami-jsl-tests ·
**License:** EPL-2.0 · **Java:** 21 (Zulu, via SDKMAN) ·
**Build:** Maven 3.9.2 with Maven Daemon (mvnd 1.0-m6-m40), `${revision}` = `1.0.0-SNAPSHOT` ·
**Package namespace:** `hu.blackbelt.judo.tatami.jsl.itests.*`.

## Reactor map

The root `pom.xml` declares **no unconditional `<modules>`** — every reactor
entry is activated exclusively by a profile property, so a bare `mvn install`
builds the parent alone.

<modules>
  <!-- profile: generator-modules  (-DgeneratorCompile=true) -->
  <module>generator-engine</module>
  <module>generator-maven-plugin</module>
  <module>generator-template</module>
  <!-- profile: models  (-Dmodels=true) -->
  <module>models</module>
  <!-- profile: e2e  (-De2e=true) -->
  <module>e2e</module>
  <!-- profile: dist  (-Ddist=true) -->
  <module>karaf-features</module>
  <module>karaf-offline</module>
  <module>docker</module>
</modules>

| Module | Profile | What it contributes |
|---|---|---|
| `generator-engine` | `generator-modules` | Decides what files this repository contains. `TatamiTestModelGenerator` reads `TestModels`/`Model`/`Actor` from the YAML registry, evaluates the SpEL `factoryExpression`/`pathExpression` of each template entry, renders Handlebars, and writes output asynchronously through `CompletableFuture`; `TatamiTestsModelGeneratorParameter` carries the run configuration. |
| `generator-maven-plugin` | `generator-modules` | Makes the engine runnable from a build. `TatamiTestsProjectGenerateMojo` (goal `generate`) and `TatamiTestsProjectCalculateChecksumMojo` (goal `checksum`) extend `AbstractTatamiTestsProjectMojo`; the plugin resolves template artifacts through Eclipse Aether and discovers `@TemplateHelper`/`@ContextAccessor` contributions by classpath scan. The checksum goal is what detects a generated file drifting from its template. |
| `generator-template` | `generator-modules` | The template bundle: `tatami-tests.yaml` indexes the template entries defining every generated file, alongside `.hbs` sources for model POMs, `judo.sh`/`judo.properties`/`judo-karaf.env`, Karaf `feature.xml`, and the `build.yml`/`playwright-e2e.yml` CI workflows. `ModelHelper` supplies the name transformations templates call; `StoredVariableHelper` carries per-thread context across the parallel generation run. |
| `models` | `models` | Aggregator over the JSL fixture projects (currently `ActionGroupTest`). Each holds the JSL source under `src/main/model/`, its `judo.properties`/`judo.sh`/`judo-karaf.env` runtime configuration, a `generator-overrides/` slot, and the generated `application/` tree (backend, React frontend per actor, Karaf features). This is where the transformation chain is actually executed. |
| `e2e` | `e2e` | Playwright end-to-end execution for models flagged `playwrightTest: true`, per actor flagged `testActor: true`. Built only under `-De2e=true`; the tree is materialised by the generation/CI flow rather than tracked at rest. |
| `karaf-features` | `dist` | Aggregates the OSGi bundles produced across the models into Karaf feature descriptors — the single install unit for a container. |
| `karaf-offline` | `dist` | Offline Karaf assembly with features pre-provisioned and runtime config (`org.ops4j.pax.logging.cfg`, `users.properties`) baked in, so a test run is reproducible without network resolution. |
| `docker` | `dist` | Packages that Karaf assembly as a container image — the artifact CI and manual test environments boot. |

## Build Commands

```bash
# Full regeneration (recommended for first-time setup)
./regenerate-project.sh

# Build generator modules only
mvn -DgeneratorCompile=true clean install

# Regenerate model POMs, karaf features, and GitHub Actions workflows
mvn -DmodulesGeneration=true install

# Build model projects (JSL compilation + application generation)
mvn -Dmodels=true install

# Run E2E tests
mvn -De2e=true install

# Build Karaf/Docker distributions
mvn -Ddist=true install

# Skip tests during any build
mvn install -DskipTests
```

The Maven wrapper (`./mvnw`) is available; the project primarily drives builds
through SDKMAN-managed `mvnd` for parallelism. `models/<Name>/prepare-test.sh`
prepares a single model project for a test run.

### Maven Profiles

| Profile | Activation | Modules Included |
|---------|-----------|-----------------|
| `generator-modules` | `-DgeneratorCompile=true` | generator-engine, generator-maven-plugin, generator-template |
| `model-modules` | `-DmodulesGeneration=true` | Runs generator plugin to regenerate project structure |
| `models` | `-Dmodels=true` | models/ |
| `e2e` | `-De2e=true` | e2e/ |
| `dist` | `-Ddist=true` | karaf-features, karaf-offline, docker |
| `generate-checksum` | Default (unless `-Dignore_checksum=true`) | Produces artifact checksums (CSV + XML) |
| `sign-artifacts` | Manual | GPG signing via sign-maven-plugin |
| `release-judong` | Manual | Deploy to Judong Nexus |
| `release-central` | Manual | Deploy to Maven Central (Sonatype OSSRH) |
| `release-dummy` | Manual | Deploy to `/tmp/` (testing) |
| `generate-github-asciidoc-diagrams` | Manual | Generate diagrams from AsciiDoc sources |
| `update-source-code-license` | Manual | Update EPL-2.0 license headers |

## Technology stack

### Core technologies
- **Java 21** — compilation target, module opens configured in `.mvn/jvm.config`
- **Handlebars 4.4.0** (via jknack) — template engine for `.hbs` files
- **Spring Expression Language 5.0.0** — expressions in YAML descriptors (`factoryExpression`, `pathExpression`)
- **Jackson 2.17.2** (YAML) — deserialization of `test-models.yaml` and template configs
- **Lombok 1.18.34** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j` throughout
- **Apache Karaf 4.4.7** — OSGi runtime and feature assembly
- **Keycloak 23.0** — authentication for test deployments

### Build & quality
- **Maven 3.9.2** with wrapper (`mvnw`)
- **Maven Daemon (mvnd)** for parallel builds
- **flatten-maven-plugin 1.5.0** — CI-friendly POM resolution using `${revision}`
- **maven-bundle-plugin 5.1.9** — OSGi bundle generation
- **checksum-maven-plugin 1.10** — artifact integrity verification
- **Playwright** (TypeScript) — E2E browser testing
- **JUDO Generator Commons** — `@TemplateHelper`, `@ContextAccessor` annotations, classpath scanning

### Key JUDO dependencies
- `judo-meta-jsl` — JSL metamodel
- `judo-tatami-jsl` — JSL-to-PSM transformation
- `judo-platform` — runtime platform
- `judo-ui-react-template` — React frontend generation
- `judo-ui-e2e-template` — E2E test scaffolding
- `judo-generator-commons` — generator framework (helpers, value resolvers)
- `epsilon-runtime` — model-to-text transformation engine

## Architecture pointers

- `test-models.yaml` is the central registry: every model, its actors, and the
  `testActor` / `playwrightTest` flags that decide which E2E jobs are generated.
- The root `pom.xml` is the aggregator: `${revision}` versioning, every pinned
  JUDO dependency version, and all profiles above. It carries no unconditional
  `<modules>`.
- `generator-template/src/main/resources/tatami-tests.yaml` is the template
  descriptor enumerating every generated file.
- Toolchain pinning lives in `.sdkmanrc` (Java 21.0.4-zulu, Maven 3.9.2, mvnd
  1.0-m6-m40); JVM settings (1–2 GB heap, Java 21 module opens) in
  `.mvn/jvm.config`; wagon extensions (file + WebDAV) in `.mvn/extensions.xml`.
- `regenerate-project.sh` builds the generator, runs generation, and copies the
  output back over the repo root.
- CI workflows under `.github/workflows/` are partially generated from the
  templates in `generator-template/src/main/resources/github/workflows/`.
- [README.md](README.md) — overview, build commands, pipeline diagrams.
- [generator-maven-plugin/README.md](generator-maven-plugin/README.md) — plugin configuration, template descriptor format, override mechanism.
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD orchestration, branching strategy, version numbering.

## Development environment

**Required:**
- Java 21 JDK (install via `sdk env` if using SDKMAN)
- Maven 3.9.2+
- Maven Daemon (mvnd) for parallel builds
- Node.js 18+ and pnpm 8+ (for frontend and E2E tests)

**Recommended:**
- SDKMAN for automatic SDK management (`.sdkmanrc` in repo root)
- Docker for local deployment testing

## Git workflow

- **Main branch:** `develop` · **Release branch:** `master` (latest released sources)
- **Versioning:** `${revision}` = `1.0.0-SNAPSHOT`, resolved by flatten-maven-plugin for CI
- **Branching model:** GitFlow — `feature/`, `release/`, `bugfix/`, `support/`, `hotfix/`
- **Commit rule:** every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI runner:** custom `judong` self-hosted runner
- **Artifacts:** deployed to Judong Nexus (snapshots) or Sonatype OSSRH (releases)

## Scope guard — invariants an edit must not break

1. **Generated files are marked** with XML/HTML comments containing factory
   expression, path expression, and template name — do not edit these manually.
2. **Profile-based build** — modules are NOT listed in the root POM's
   `<modules>` section. They are activated exclusively via Maven profiles
   (`-DgeneratorCompile=true`, `-Dmodels=true`, etc.). A "build passed" claim
   without the relevant `-D` switch says nothing.
3. **Template overrides work in reverse order** — the last URI in the `uris`
   list has highest priority. Use `.generator-ignore` (glob format) to prevent
   regeneration of manually edited files.
4. **Actor-based generation** — each actor (e.g. `God`, `Admin`) gets its own
   frontend, API endpoints, and E2E test scaffold. Adding an actor multiplies
   generated output.
5. **ThreadLocal context** — `StoredVariableHelper` passes template context via
   ThreadLocal because generation runs on multiple threads through
   `CompletableFuture`. Storing context anywhere else races.
6. **Package namespace is fixed:** `hu.blackbelt.judo.tatami.jsl.itests.*` for
   all modules.
7. **Lombok is used heavily** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j`,
   `@AllArgsConstructor`, `@NoArgsConstructor` on model and parameter classes.
8. **Keep parity with `judo-tatami-tests`** — the two reactors exist to
   distinguish a JSL front-end fault from an ESM front-end fault. Silencing a
   failure in one instead of fixing it destroys that signal.

## Code instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.


## What Changes

Changes specific to `judo-tatami-jsl-tests` as part of the project-local-toolchain feature.
See design.md and tasks.md for implementation details.
