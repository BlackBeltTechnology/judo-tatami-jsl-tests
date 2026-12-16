# `generator-template/src/test/java/hu/blackbelt/judo/tatami/jsl/itests/template` — static toolchain checks

JUnit 5. Read the committed `models/<Model>/` roots and the generator-template sources; no generation run. JSL template jars (`-common`, `-root`, `${judo-jsl-fullstack-karaf-project-template-version}`) are test-scope: constants and wrapper template bytes come from them.

| File | Purpose |
|---|---|
| `TemplateLineEndingsTest.java` | TP-17. `git ls-files --eol`: `*.cmd.hbs` `i/crlf`, script templates `i/lf`; repo `.gitattributes` rules and `check-attr`. Needs tracked files (index state). See change: project-local-toolchain. |
| `ToolchainContractTest.java` | TP-70. Defaults equal JSL template `DEFAULT_*`; wrapper templates byte-identical to the JSL root jar; reference root has wrappers, CRLF `.cmd`/LF scripts, `.sdkmanrc` java+mvnd only, `judo.sh` `JUDO_MVN`/`mvnw` selection and call order, every `goal@execution-id` `judo.sh` invokes (outside `-f ${APP_DIR}`) exists in the root pom, `.gitignore` has `.nodejs` and ignores no toolchain file. Fails if the committed reference root is stale: regenerate first. See change: project-local-toolchain. |
| `ToolchainTestSupport.java` | Shared glue: `repoRoot()` (surefire `basedir` parent), `referenceProjects()`, `git(...)`, `jslDefault(...)` reflection, `jslRootResource(...)`, `allCrlf(...)`. |
