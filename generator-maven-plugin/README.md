# JUDO Tatami JSL Tests — Generator Maven Plugin

This Maven plugin drives the code generation engine for the judo-tatami-jsl-tests project. It reads JSL model descriptors and processes Handlebars templates with SpringEL expressions to produce complete project structures (POMs, workflows, Karaf features, build scripts).

## How It Works

The plugin provides two Maven goals:

| Goal | Phase | Purpose |
|------|-------|---------|
| `generate` | `generate-resources` | Generates project files from templates |
| `checksum` | `generate-resources` | Validates checksums of generated files |

```mermaid
classDiagram
    class AbstractTatamiTestsProjectMojo {
        <<abstract>>
        #MavenProject project
        #RepositorySystem repoSystem
        #String testModels
        #File destination
        #List~String~ actors
        +execute()
        #performExecutionOnJslParameters()*
        #addTestModels()
        #setContextClassLoader()
        #getArtifact(String url) File
        #getResolvedTemplateDirectory(String url) File
    }

    class TatamiTestsProjectGenerateMojo {
        +String type
        +List~String~ uris
        +List~String~ helpers
        +HashMap~String,String~ templateParameters
        +String contextAccessor
        +Boolean scanDependencies
        +List~String~ scanPackages
        #performExecutionOnJslParameters()
    }

    class TatamiTestsProjectCalculateChecksumMojo {
        #performExecutionOnJslParameters()
    }

    AbstractTatamiTestsProjectMojo <|-- TatamiTestsProjectGenerateMojo
    AbstractTatamiTestsProjectMojo <|-- TatamiTestsProjectCalculateChecksumMojo
```

### Execution Flow

```mermaid
sequenceDiagram
    participant Maven
    participant Mojo as GenerateMojo
    participant CL as ClassLoader
    participant YAML as test-models.yaml
    participant Aether as Eclipse Aether
    participant Generator as TatamiTestModelGenerator

    Maven->>Mojo: execute()
    Mojo->>CL: setContextClassLoader()
    Note over CL: Builds URLClassLoader with<br/>project + plugin dependencies
    Mojo->>YAML: loadYamlURL(testModels)
    YAML-->>Mojo: TestModels
    Mojo->>Aether: resolve template URIs (mvn: or file:)
    Aether-->>Mojo: resolved directories
    Mojo->>CL: load helper classes
    Mojo->>CL: scan for @TemplateHelper, @ContextAccessor
    Mojo->>Generator: generateToDirectory(params)
    Generator-->>Mojo: files written to destination
```

## Plugin Configuration

```xml
<plugin>
    <groupId>hu.blackbelt.judo.tatami.jsl.itests</groupId>
    <artifactId>hu.blackbelt.judo.tatami.jsl.itests.generator.maven.plugin</artifactId>
    <configuration>
        <testModels>${basedir}/test-models.yaml</testModels>
        <uris>
            <uri>mvn:group:artifact:version</uri>
            <uri>${basedir}/src/main/resources</uri>
        </uris>
        <type>tatami-tests</type>
        <contextAccessor>hu.blackbelt.judo...StoredVariableHelper</contextAccessor>
        <scanPackages>
            hu.blackbelt.judo.generator.commons,
            hu.blackbelt.judo.tatami.jsl.itests.template
        </scanPackages>
        <templateParameters>
            <debugPrint>true</debugPrint>
        </templateParameters>
    </configuration>
</plugin>
```

### Configuration Parameters

| Parameter | Required | Default | Description |
|-----------|----------|---------|-------------|
| `testModels` | Yes | — | Path to `test-models.yaml` file |
| `destination` | No | `${project.basedir}/target/tatami-jsl-tests-project` | Output directory for generated files |
| `uris` | Yes | — | Template URIs (supports `mvn:` artifact coordinates and file paths) |
| `type` | Yes | — | Template type — resolves `<type>.yaml` descriptor from template resources |
| `helpers` | No | — | Fully qualified class names of helper classes |
| `contextAccessor` | No | — | Class implementing context binding for Handlebars/SpEL/parameters |
| `scanDependencies` | No | `true` | Scan classpath for `@TemplateHelper` and `@ContextAccessor` annotated classes |
| `scanPackages` | No | — | Package names to scan for annotated helpers |
| `templateParameters` | No | — | Key-value pairs accessible in SpEL and Handlebars templates |
| `actors` | No | all | Comma-separated actor FQNs to limit generation scope |
| `validateChecksum` | No | `false` | Enable checksum validation of generated files |

### URI Format

Template and model URIs support Maven artifact coordinates:

```
mvn:<groupId>:<artifactId>[:<extension>[:<classifier>]]:<version>[!path/in/archive]
```

Or direct file paths:

```
${basedir}/src/main/resources
```

When multiple URIs are specified, they form a layered loader — templates are resolved in reverse order (last URI wins), allowing overrides.

## Template Descriptor (`<type>.yaml`)

The YAML descriptor controls what gets generated. Each entry defines one output file:

```yaml
- name: models/pom.xml                          # Logical name (used for overrides)
  factoryExpression: "#model"                    # SpEL: what to iterate over
  pathExpression: "'/models/pom.xml'"            # SpEL: output file path
  templateName: models/pom.xml.hbs              # Handlebars template file
  actorTypeBased: false                          # true = run per actor
  templateContext:                               # Additional SpEL variables
    - name: varName
      expression: "#self"
  exclude: false                                 # true = remove in override
  copy: false                                    # true = binary copy, no templating
  permission: rwxrwx---                          # Unix permissions (optional)
```

### Template Context

Inside templates, these variables are available:

| Variable | Type | Description |
|----------|------|-------------|
| `#self` | Object | Current element from `factoryExpression` result |
| `#model` | `TestModels` | The complete model registry |
| `#actors` | `Set<Actor>` | All actors across all models |
| `#actor` / `#actorType` | `Actor` | Current actor (only when `actorTypeBased: true`) |
| `#template` | `GeneratorTemplate` | Current template definition |
| Template parameters | `String` | All key-value pairs from `templateParameters` |

## Template Overrides

Templates can be customized without modifying the base template package:

1. **Replace**: Define a YAML entry with the same `name` — all fields are overwritten.
2. **Decorate**: Create a file named `<original>.override.hbs` — the original can be included via Handlebars fragment syntax (`{{> original}}`).
3. **Exclude**: Set `exclude: true` on an entry with the matching `name`.

Override precedence is reverse order: the last defined override is strongest.

### Example

Given a base template:

```yaml
templates:
  - name: testOverride
    pathExpression: "#actorType.name + '/actorToOverride'"
    templateName: test1/actorToOverride.hbs
    actorTypeBased: true

  - name: testReplace
    pathExpression: "#actorType.name + '/actorToReplace'"
    templateName: test1/actorToReplace.hbs
    actorTypeBased: true

  - name: testDelete
    pathExpression: "#actorType.name + '/actorToDelete'"
    templateName: test1/actorToDelete.hbs
    actorTypeBased: true
```

And an override:

```yaml
templates:
  - name: testReplace
    pathExpression: "#actorType.name + '/actorReplaced'"
    templateName: test1/actorReplaced.hbs
    actorTypeBased: true

  - name: testDelete
    exclude: true
```

With `test1/actorToOverride.override.hbs` present, the effective output is:
- `/actorName/actorToOverride` — rendered with the `.override.hbs` decorator
- `/actorName/actorReplaced` — rendered with the replaced template
- `testDelete` — excluded entirely

## Ignoring Files During Generation

To prevent the generator from overwriting manually edited files, create a `.generator-ignore` file using glob syntax (same as `.gitignore`):

```
playwright/helpers/ApiHelper.ts
playwright/helpers/TableHelper.ts
```

## Helper Classes

Helper classes extend template capabilities. They must either:
- Be listed in the `helpers` configuration, or
- Be annotated with `@TemplateHelper` (discovered via `scanDependencies`)

Helpers that implement `com.github.jknack.handlebars.ValueResolver` are automatically registered as Handlebars value resolvers. Helper methods are available in both SpEL expressions and Handlebars templates.

### Context Accessor

A class annotated with `@ContextAccessor` can bind to multiple context types:

```java
// Handlebars context (called just before templating)
public static void bindContext(com.github.jknack.handlebars.Context context)

// SpringEL context (called before any templating — usable in YAML and templates)
public static void bindContext(StandardEvaluationContext context)

// External parameters (called before any templating)
public static void bindContext(Map<String, Object> parameters)
```

> **Tip:** Store context in `ThreadLocal` since templating runs in multiple threads.
