## Tasks for judo-tatami-jsl-tests

Part of feature: **karaf45-jakarta-runtime**

# judo-tatami-jsl-tests (rank 11)

Change `karaf45-jakarta-runtime`. Build and test on JDK 21.

The user approved on 2026-12-31 that the agents of this module may read, but not change, all files below the superproject checkout; reading with the shell is covered. Nothing outside the checkout. If you need a decision, write it down here and leave the task unticked instead of waiting for an answer.

- [x] Run `python openspec/changes/karaf45-jakarta-runtime/convert-jakarta.py <module>` from the superproject, in a commit of its own (design D2, D3)
  Done and `--check` is clean. Not committed: the agent prompt leaves commits to the orchestrator. The script changed only `karaf-version` in `pom.xml` and the Karaf version in `AGENTS.md`.
- [x] Set `<revision>` in `pom.xml` from 1.0.0 to 2.0.0, keep a `-SNAPSHOT` suffix if there is one (design D5)
  The marker comments of the generated files contain the version, so they were regenerated.
- [x] The module build passes, with the command from the agent prompt
  This command builds only the parent, because all modules are in profiles. Also built by hand with the same version properties: the generator modules with their tests, `ActionGroupTest`, and `karaf-features` + `karaf-offline` (`-Ddist=true`). `docker` and the Playwright tests were not run.
- [x] Added: `karaf-features` and `karaf-offline` work on Karaf 4.5 (found with `-Ddist=true` and a start of the distribution)
  `pax-cdi-weld` and `spring-legacy` do not exist for 4.5; `javax.xml.bind` is removed from `etc/jre.properties`; the log pattern is now called `log4j2.outpattern`, with the old name nothing was logged. `swagger-annotations` was missing and the REST bundle did not resolve; `judo-tatami-tests` already had it. Started on 4.5.1 without Keycloak: all bundles resolve, no errors in the log.
