## Tasks for judo-tatami-jsl-tests

Part of feature: **project-local-toolchain**

## 6. judo-tatami-jsl-tests (rank 11)

No test sources exist outside the reference model. The static check (6.1.1) is new infra. Product-itest exemplar: the module's existing reactor build of `models/ActionGroupTest`.

### 6.1 Tests first
- [x] 6.1.1 Add unit test: reference root satisfies the toolchain contract — no in-module exemplar (new static check modelled on the ESM template's `PipelineLayoutTest.java`); Triple: regenerated `models/ActionGroupTest/` root / static check / wrappers, `.gitattributes` and line endings, `judo.sh` `JUDO_MVN` selection, `.sdkmanrc` without `maven`, `gitignore` with `.nodejs` and no toolchain file; duplicated defaults equal the JSL template defaults (test-plan #TP-70). Verify it fails on the current generator-template.
- [x] 6.1.2 Add unit test: generator-template line endings — copy harness glue from 6.1.1; Triple: repo sources / `git ls-files --eol` + `.gitattributes` / `.cmd.hbs` `i/crlf`, scripts `i/lf` (test-plan #TP-17)
- [x] 6.1.3 Add product-itest check: reference model still builds — copy harness glue from the module's reactor build of `models/ActionGroupTest`; Triple: model regenerated with the feature template versions / build / green (test-plan #TP-72)

### 6.2 Implementation (D10)
- [x] 6.2.1 Bump `judo-jsl-fullstack-karaf-project-template-version` (and ui template versions) to the feature builds.
- [x] 6.2.2 `generator-template/src/main/resources/models/model/`: same root contract as 5.2.2 (JSL `judo.sh` changes, sdkmanrc `java=21.0.7-zulu`/`mvnd=1.0.2`, `.nodejs` ignored). Register the new templates (registry change, separate task). Verify TP-70.
- [x] 6.2.3 Repo `.gitattributes` + renormalisation. Verify TP-17.
- [x] 6.2.4 Regenerate and commit the reference model. Verify TP-70 and TP-72.
- [x] 6.2.5 Module OpenSpec change: `generator-template` delta. Update directory `AGENTS.md` rows. Verify `openspec validate --strict` in the module.

### 6.3 mvnd default (change `mvnd-default`, JNG-6469)
- [x] 6.3.1 `ToolchainContractTest`: `judo.sh` selection (`validate_judo_mvn` first, lazy `resolve_maven`, mvnd default, `mvnw` fallback/switch, daemon stop whenever mvnd, helpers on `mvnw`) and `regenerate-project.sh` checks; verified failing before the change.
- [x] 6.3.2 `models/model/judo.sh.hbs` mirrors the ESM template; `regenerate-project.sh` defaults to mvnd (`JUDO_MVN=mvnw` switch, one-notice fallback, `sdk env` guarded, `JUDO_SDKMAN=0`); module `.sdkmanrc` pins `mvnd`; README.md/AGENTS.md aligned.
- [x] 6.3.3 Regenerate and commit the reference model (only `judo.sh` changes).
