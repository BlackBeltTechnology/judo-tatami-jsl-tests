# `generator-template` — template bundle (descriptor, Handlebars sources, helpers)

Paths below are relative to `src/main/resources/`. Java helpers and tests have their own directory `AGENTS.md`.

| File | Purpose |
|---|---|
| `pom.xml` | OSGi bundle. Test scope: JUnit 5 and the JSL fullstack template `-common`/`-root` jars (all transitives excluded) for the toolchain checks. |
| `tatami-tests.yaml` | Template registry. Toolchain entries under `models/<Model>/`: `.sdkmanrc` (`sdkmanrc.hbs`), `.gitattributes`, `mvnw` (rwx), `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`, `pnpmw` (rwx), `pnpmw.cmd`. See change: project-local-toolchain. |
| `models/model/gitattributes.hbs` | Reference root `.gitattributes`: `*.cmd` CRLF; `mvnw`, `pnpmw`, `*.sh` LF. No fragment hook. |
| `models/model/gitignore.hbs` | Reference root `.gitignore`. Ignores `.nodejs`; no toolchain file ignored. |
| `models/model/judo.sh.hbs` | Reference `judo.sh`. Copy of the JSL template `judo.sh.hbs` (`validate_judo_mvn` first, lazy `resolve_maven`: mvnd default, `./mvnw` fallback with one notice, `JUDO_MVN=mvnw`/`mvnd` switch; `JUDO_SDKMAN=0`, `version`; helpers stay on `./mvnw`; msys/cygwin tries `mvnd.cmd`) with three tatami-specific lines kept (keycloak image `23.0`, postgres `16.2`, `calculate_modules ... 1`) and `refresh_root_gitignore` removed (reference pom has no gitignore sync; its `.gitignore` is static). Every `goal@execution-id` it invokes must exist in the reference root pom (`ToolchainContractTest`). Resync on JSL `judo.sh` changes. See change: mvnd-default. |
| `models/model/mvn/wrapper/maven-wrapper.properties.hbs` | Script-only wrapper properties. Byte copy of JSL template; renders `toolchainMavenRepoUrl`, `toolchainMavenVersion`. |
| `models/model/mvnw.cmd.hbs` | Windows Maven wrapper. Byte copy of JSL template. CRLF; stored byte for byte (`*.cmd.hbs -text`). |
| `models/model/mvnw.hbs` | POSIX Maven wrapper. Byte copy of JSL template. LF. |
| `models/model/pnpmw.cmd.hbs` | Windows pnpm wrapper. Byte copy of JSL template. CRLF. |
| `models/model/pnpmw.hbs` | POSIX pnpm wrapper. Byte copy of JSL template; node/pnpm/frontend-plugin pins from `toolchain*` helpers. LF. |
| `models/model/sdkmanrc.hbs` | `.sdkmanrc`: `java=` and `mvnd=` only, never `maven=`. Replaces the former static `sdkmanrc` copy. |

Shared templates must stay byte-identical to the JSL template (`ToolchainContractTest`): change them there first, then copy.
