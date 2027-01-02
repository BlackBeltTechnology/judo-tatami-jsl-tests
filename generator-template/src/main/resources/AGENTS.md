# AGENTS.md — `generator-template/src/main/resources`

Resources of the generator template: the Handlebars header fragment and the manifest that maps each generated file to its template.

| File | Purpose |
| --- | --- |
| `fragment.header.hbs` | Handlebars header fragment for generated files. Prints factory and path expressions through the triple-stash `cleanup` helper, plus the template name and file. `Base URL` shows only under `isDebugPrint`. The `Debug` line always shows. |
| `tatami-tests.yaml` | Template manifest: a `templates` list of `name`, `pathExpression`, `templateName`, `factoryExpression` and `actorTypeBased`. `permission: rwxrwx---` is set on `mvnw`, `pnpmw` and `judo.sh`. Comments explain the sdkman and toolchain entries. |
