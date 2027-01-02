# AGENTS.md — `generator-template/src/main/resources/models/model`

Per-model project template: root files of one generated model project (environment, properties, git and ignore rules, Maven and pnpm wrappers, `judo.sh`).

| File | Purpose |
| --- | --- |
| `generator-parameter.properties.hbs` | Generator parameters as `key=value`: `sqlDialects`, `javaCompiler=ecj`, `frontendType=react`, `generate*Module` switches, Docker image tags. Sets `generateE2eModule=false`. Has no `nodeVersion` or `pnpmVersion` key, though the `pnpmw` comments say they come from here. |
| `gitattributes.hbs` | Git line-ending rules of the generated project: `*.cmd` gets `eol=crlf`; `mvnw`, `pnpmw` and `*.sh` get `eol=lf`. Header comment says the rules are for the project-local toolchain. |
| `gitignore.hbs` | Ignore rules of the generated project: ignores `target`, `.nodejs`, `application/**/*` and `launcher/*`. With `self.playwrightTest` set, re-includes `application/e2e` and the `playwright/tests` of each test actor. |
| `judo-karaf.env.hbs` | Environment file of the karaf runtime. Hard-codes `JUDO_PLATFORM_IDENTIFIER_SIGNER_SECRET` as a literal value that every generated project receives. Sets `JUDO_PLATFORM_KEYCLOAK_DEFAULT_PASSWORD_POLICY=SAME_EMAIL` and `JUDO_PLATFORM_FILESTORE=rdbms`. |
| `judo.properties.hbs` | Per-project defaults as `key=value`, derived from `self.name`: `app_name`, `schema_name`, `keycloak_name`, `path_name`. Sets `projectPostfix=-application`, `dbtype=hsqldb`, `runtime=karaf`, and default ports `karaf_port`, `postgres_port`, `keycloak_port`. |
| `judo.sh.hbs` | Project runner `judo.sh`. `print-help` prints usage; `parse_command_args` reads options; `resolve_maven` picks mvnd or `./mvnw`. Actions run in fixed order from stop to start. Bugs: the `start -o` help example has a stray `'`; `echo` in `start` prints a literal `\n`. |
| `mvnw.cmd.hbs` | Apache Maven Wrapper 3.3.2 Windows script: batch part, then a PowerShell block (`<# : batch portion`). Vendored upstream text; only the first lines were read. Header documents `MVNW_REPOURL`. |
| `mvnw.hbs` | Apache Maven Wrapper 3.3.2 POSIX start script (`#!/bin/sh`). Vendored upstream text; only the header was read, the body was not reviewed. |
| `pnpmw.cmd.hbs` | Windows `pnpmw.cmd`: runs pinned pnpm from `.nodejs\node` after `:check`. Missing or other versions are installed by `:install` through `mvnw.cmd`. Versions come from the `PNPMW_*_VERSION` variables at the top. No global node or pnpm is used. |
| `pnpmw.hbs` | POSIX `pnpmw`: runs pinned pnpm on pinned Node from `.nodejs/`. If `installed_node_version` or `installed_pnpm_version` differs, `install_toolchain` runs `./mvnw` to install them. Ends with `exec`. Its comment names `nodeVersion` / `pnpmVersion` in `generator-parameter.properties`, which defines neither. |
| `pom.xml.hbs` | Maven POM of one generated model, packaging `pom`, artifact `{{ lowerCase self.name }}`. `maven-compiler-plugin` sets `<release>21`, not the property `maven.compiler.release` (breaks javadoc). Profile `generate-application` runs `judo-jsl-generator-maven-plugin` with `templateParameters`. Bug: the `<modelDirectory>` line ends with a stray `>`. `<generateE2eModule>` takes `${generateE2EModule}` (`true` in the repo root pom), not the `generateE2eModule=false` of `generator-parameter.properties.hbs`. |
| `sdkmanrc.hbs` | SDKMAN pins of the generated project: `java` and `mvnd` values from `toolchainSdkmanJava` and `toolchainSdkmanMvnd`. `judo.sh` applies `.sdkmanrc` through sdkman. |
