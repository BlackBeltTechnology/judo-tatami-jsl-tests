# AGENTS.md — `generator-template/src/main/resources/karaf-features`

Maven POM template of the generated karaf feature module, packaging `feature`.

| File | Purpose |
| --- | --- |
| `pom.xml.hbs` | Maven POM of the karaf feature module, packaging `feature`. Filters `src/main/feature` and runs `karaf-maven-plugin` with `features-generate-descriptor`. Profile `verify-feature` is active unless `skipFeatureVerification` is set. Per model, a `<{{ model.name }}-version>` property is `${project.version}`. Uses `${karaf-version}` and `${judo-platform-version}`, defined in the root pom, not here. |
