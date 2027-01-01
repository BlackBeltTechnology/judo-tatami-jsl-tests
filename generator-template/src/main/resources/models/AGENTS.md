# AGENTS.md — `generator-template/src/main/resources/models`

Parent POM template for the model modules. Subdirectory `model/` holds the per-model project templates.

| File | Purpose |
| --- | --- |
| `pom.xml.hbs` | Parent POM of the model modules, packaging `pom`. Profile `model-modules` is active when `modelModules` is true and lists one module per model. Profile `application-modules` is active when `applicationModules` is true and lists `<name>/application`. |
