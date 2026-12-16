## ADDED Requirements

### Requirement: Reference project root SHALL carry the project-local toolchain

The template descriptor `tatami-tests.yaml` SHALL define entries that generate, in the root of every reference project (`models/<Model>/`), the script-only Maven wrapper (`mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`), the pnpm wrapper (`pnpmw`, `pnpmw.cmd`), a `.gitattributes` and a `.sdkmanrc` pinning only `java` and `mvnd`. The wrapper templates SHALL be byte-identical to those of the JSL fullstack Karaf project template.

#### Scenario: Reference project carries the wrappers
- **WHEN** the reference projects are regenerated
- **THEN** `models/ActionGroupTest/` contains `mvnw`, `mvnw.cmd`, `.mvn/wrapper/maven-wrapper.properties`, `pnpmw`, `pnpmw.cmd`, `.gitattributes` and `.sdkmanrc`
- **AND** `mvnw`, `pnpmw` and `judo.sh` are executable
- **AND** `.mvn/wrapper/maven-wrapper.jar` is absent

#### Scenario: sdkman pins no Maven
- **WHEN** the reference project's `.sdkmanrc` is read
- **THEN** it holds exactly a `java=` and a `mvnd=` line

### Requirement: Reference project `.gitignore` SHALL ignore `.nodejs` and no toolchain file

The generated `.gitignore` of a reference project SHALL contain `.nodejs` (the Node/pnpm that `pnpmw` provisions) and SHALL NOT ignore any toolchain file, so the wrappers are committed.

#### Scenario: Toolchain files are committed, `.nodejs` is not
- **WHEN** git evaluates the ignore rules for the reference project
- **THEN** none of the toolchain files is ignored
- **AND** the project's `.gitignore` contains `.nodejs`

### Requirement: Toolchain defaults SHALL equal the JSL template defaults

`ModelHelper` SHALL provide the toolchain defaults (`toolchainMavenVersion`, `toolchainMavenRepoUrl`, `toolchainNodeVersion`, `toolchainPnpmVersion`, `toolchainFrontendPluginVersion`, `toolchainSdkmanJava`, `toolchainSdkmanMvnd`) that the wrapper templates render. They are duplicated from the JSL fullstack Karaf project template and SHALL be verified equal to its defaults by a unit test on every build of the generator-template.

#### Scenario: Defaults drift is caught
- **WHEN** a default of the JSL template (for example the Node version) differs from the one in `ModelHelper`
- **THEN** the generator-template build fails

#### Scenario: Regenerated root pins the defaults
- **WHEN** the reference project root is regenerated
- **THEN** `pnpmw` pins the default Node, pnpm and frontend-maven-plugin versions, `maven-wrapper.properties` points at the default Maven version in the default repository, and `.sdkmanrc` pins the default JDK and mvnd

### Requirement: Reference `judo.sh` SHALL select Maven through JUDO_MVN with the mvnd default and the project wrapper as switch and fallback

The `judo.sh` template of the reference project SHALL run build invocations through `mvnd` when `JUDO_MVN` is unset or empty and `mvnd` is available after the sdkman step, else through the project's `mvnw` with one stderr notice. `JUDO_MVN` SHALL be able to select `mvnw` or `mvnd`; any other value SHALL be rejected before anything else runs. `regenerate-project.sh` SHALL select Maven the same way. Neither SHALL contain `install_maven_wrapper` or a bare `mvn`/`mvnd` command.

#### Scenario: Default, fallback and switch Maven selection
- **WHEN** the generated `judo.sh` is scanned
- **THEN** `validate_judo_mvn` precedes the usage text, argument parsing and `setup_sdkman`, and `resolve_maven` is called only lazily before Maven invocations
- **AND** `mvnd` is the default, `mvnw` of the project root is the fallback (one notice) and the `JUDO_MVN=mvnw` switch
- **AND** daemon stop/purge runs whenever the selected Maven is mvnd, and version evaluation stays on `mvnw`
- **AND** `JUDO_SDKMAN=0` skips sdkman, and `regenerate-project.sh` does not abort silently when `sdk env` fails

#### Scenario: Invoked executions exist
- **WHEN** the generated `judo.sh` is scanned for `goal@execution-id` invocations that do not target the generated application pom
- **THEN** every execution id is declared in the reference project's root `pom.xml`
- **AND** `judo.sh` has no gitignore refresh step (the reference `.gitignore` is static)

#### Scenario: Validation order
- **WHEN** the generated `judo.sh` is scanned
- **THEN** `resolve_maven` is called before `parse_command_args`, and `parse_command_args` before `setup_sdkman`

### Requirement: Template sources SHALL keep their line endings

The repository `.gitattributes` SHALL store the `*.cmd.hbs` templates byte for byte (CRLF in the index) and the shell script templates (`mvnw.hbs`, `pnpmw.hbs`, `judo.sh.hbs`, `*.sh.hbs`) as LF, and SHALL keep the generated reference-root files stable (`*.cmd` CRLF; `mvnw`, `pnpmw`, `*.sh` LF) whatever `core.autocrlf` is set to. The generated reference roots SHALL hold CRLF in `mvnw.cmd` and `pnpmw.cmd` and no CR in the scripts.

#### Scenario: Template line endings in the index
- **WHEN** `git ls-files --eol` is run on the generator-template sources
- **THEN** `mvnw.cmd.hbs` and `pnpmw.cmd.hbs` are `i/crlf`
- **AND** `mvnw.hbs`, `pnpmw.hbs`, `judo.sh.hbs` and `maven-wrapper.properties.hbs` are `i/lf`

#### Scenario: Generated line endings
- **WHEN** the reference root is regenerated
- **THEN** every line of `mvnw.cmd` and `pnpmw.cmd` ends with CRLF
- **AND** `mvnw`, `pnpmw`, `judo.sh`, `.sdkmanrc` and `.gitattributes` contain no CR
