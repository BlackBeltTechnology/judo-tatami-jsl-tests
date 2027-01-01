# AGENTS.md — `generator-template/src/main/resources/models/model/mvn/wrapper`

Maven wrapper settings template, rendered into `.mvn/wrapper/` of each generated model project.

| File | Purpose |
| --- | --- |
| `maven-wrapper.properties.hbs` | Maven wrapper settings: `wrapperVersion=3.3.2`, `distributionType=only-script`, and `distributionUrl` built from `toolchainMavenRepoUrl` and `toolchainMavenVersion`. Header is Apache license text; only `distributionUrl` uses template placeholders, `wrapperVersion` and `distributionType` are literal. |
