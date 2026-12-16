# JUDO JSL Tatami Tests

This project generates and executes small full-stack JUDO applications as a showreel for testing purposes. It takes JSL (JUDO Scripting Language) model definitions and produces complete Maven multi-module projects with backend, React frontend, Karaf/OSGi runtime, and Docker packaging.

## Requirements

- Java 21 JDK (managed via SDKMAN — see `.sdkmanrc`)
- No global Maven: the Maven wrapper `./mvnw` for manual builds. `regenerate-project.sh` and the reference `judo.sh` use the Maven Daemon (mvnd, pinned in `.sdkmanrc`) by default and fall back to `./mvnw` with a notice when mvnd is missing; `JUDO_MVN=mvnw` selects the wrapper
- Node.js 18+ and pnpm 8+ (for frontend/E2E tests)

## Project Architecture

The project follows a multi-stage code generation pipeline: a YAML registry (`test-models.yaml`) and JSL model files are processed by a custom Maven plugin using Handlebars + SpringEL templates to produce complete, buildable Maven projects.

```mermaid
flowchart TD
    YAML["test-models.yaml\n(Model Registry)"] --> Plugin["Generator Maven Plugin\n(TatamiTestsProjectGenerateMojo)"]
    JSL["models/*/src/main/model/*.jsl\n(JSL Model Files)"] -.-> Models
    Templates["generator-template/\n(Handlebars + YAML Config)"] --> Plugin
    Helpers["StoredVariableHelper\nModelHelper"] --> Plugin
    Plugin --> Engine["Generator Engine\n(TatamiTestModelGenerator)"]
    Engine --> Models["Generated Model Projects\n(models/*)"]
    Engine --> Workflows["GitHub Actions Workflows\n(.github/workflows/)"]
    Engine --> Karaf["Karaf Features\n(karaf-features/)"]

    Models --> App["Application Modules\n(backend + React frontend)"]
    App --> Docker["Docker Image"]
    App --> KarafDist["Karaf Distribution"]
```

### Module Structure

```mermaid
graph TD
    subgraph "Generator (profile: generatorCompile)"
        GE["generator-engine\n(TatamiTestModelGenerator)"]
        GT["generator-template\n(Handlebars .hbs + tatami-tests.yaml)"]
        GP["generator-maven-plugin\n(Maven Mojo wrapper)"]
        GT --> GP
        GE --> GP
    end

    subgraph "Generated Modules"
        M["models/\n(JSL model sub-projects)"]
        KF["karaf-features/"]
        KO["karaf-offline/"]
        DK["docker/"]
        E2E["e2e/\n(Playwright tests)"]
    end

    GP -->|"regenerate-project.sh"| M
    GP -->|"regenerate-project.sh"| KF
    M --> KF
    KF --> KO
    KO --> DK
    M --> E2E
```

### Generator Class Hierarchy

```mermaid
classDiagram
    class TatamiTestModelGenerator {
        +execute(TatamiTestsModelGeneratorParameter) void
        +generateToDirectory(TatamiTestsModelGeneratorParameter) void
        +recalculateChecksumForDirectory(TatamiTestsModelGeneratorParameter) void
        -mapTestModelParameters(TatamiTestsModelGeneratorParameter) GeneratorParameter~Actor~
    }

    class TatamiTestsModelGeneratorParameter {
        +TestModels testModels
        +ModelGeneratorContext generatorContext
        +Predicate~Actor~ actorTypePredicate
        +Function~Actor,File~ actorTypeTargetDirectoryResolver
        +Supplier~File~ targetDirectoryResolver
    }

    class TestModels {
        +List~Model~ models
        +loadYamlURL(URL) TestModels$
    }

    class Model {
        +String name
        +List~Actor~ actors
        +Boolean playwrightTest
        +Boolean skipGitIgnore
    }

    class Actor {
        +String name
        +Boolean testActor
    }

    class AbstractTatamiTestsProjectMojo {
        #MavenProject project
        #String testModels
        #File destination
        +execute() void
        #performExecutionOnJslParameters()*
        #addTestModels()
        #setContextClassLoader()
    }

    class TatamiTestsProjectGenerateMojo {
        +String type
        +List~String~ uris
        +List~String~ helpers
        +HashMap~String,String~ templateParameters
        #performExecutionOnJslParameters()
    }

    class TatamiTestsProjectCalculateChecksumMojo {
        #performExecutionOnJslParameters()
    }

    TestModels --> Model
    Model --> Actor
    TatamiTestModelGenerator --> TatamiTestsModelGeneratorParameter
    TatamiTestsModelGeneratorParameter --> TestModels
    AbstractTatamiTestsProjectMojo <|-- TatamiTestsProjectGenerateMojo
    AbstractTatamiTestsProjectMojo <|-- TatamiTestsProjectCalculateChecksumMojo
    TatamiTestsProjectGenerateMojo --> TatamiTestModelGenerator
```

### Generation Sequence

```mermaid
sequenceDiagram
    participant CI as CI / Developer
    participant Mojo as GenerateMojo
    participant Engine as TatamiTestModelGenerator
    participant YAML as test-models.yaml
    participant Templates as tatami-tests.yaml + .hbs
    participant FS as File System

    CI->>Mojo: ./mvnw -DmodulesGeneration=true install
    Mojo->>Mojo: setContextClassLoader()
    Mojo->>YAML: loadYamlURL()
    YAML-->>Mojo: TestModels (models + actors)
    Mojo->>Mojo: resolve template URIs, load helpers
    Mojo->>Engine: generateToDirectory(params)
    Engine->>Templates: load tatami-tests.yaml
    loop For each template entry
        Engine->>Engine: evaluate factoryExpression (SpEL)
        Engine->>Engine: evaluate pathExpression (SpEL)
        alt actorTypeBased = true
            loop For each Actor
                Engine->>Templates: render .hbs with actor context
                Templates-->>Engine: generated content
                Engine->>FS: write file
            end
        else actorTypeBased = false
            Engine->>Templates: render .hbs with model context
            Templates-->>Engine: generated content
            Engine->>FS: write file
        end
    end
    Engine-->>Mojo: generation complete
    Note over CI,FS: regenerate-project.sh copies target/ output into repo root
```

## Build Commands

The build is split into phases, each activated by a Maven property:

```bash
# Full regeneration (builds generator, then regenerates all configs/POMs/workflows)
./regenerate-project.sh

# Individual phases:
./mvnw -DgeneratorCompile=true clean install    # Build the generator engine + plugin + templates
./mvnw -DmodulesGeneration=true install         # Regenerate model POMs, karaf features, workflows
./mvnw -Dmodels=true install                    # Build model projects (JSL compilation)
./mvnw -De2e=true install                       # Run E2E tests
./mvnw -Ddist=true install                      # Build Karaf + Docker distributions
```

### Build Switches

These can be combined with any phase using `-D`:

| Switch | Effect |
|--------|--------|
| `skipTestsDist` | Skip karaf/docker creation |
| `skipApplicationModules` | Skip generated application compilation |
| `skipModelModules` | Skip model project compilation |
| `skipGeneratorCompile` | Skip generator compilation |
| `skipModulesGeneration` | Skip regeneration of POMs/features/workflows |
| `skipFrontend` | Skip frontend (React) compilation |
| `skipBackendModels` | Skip backend model creation |
| `skipSchema` | Skip schema evolution |
| `skipDocker` | Skip Docker image creation |
| `skipKaraf` | Skip Karaf build |
| `skipFrontendModel` | Skip UI model building |
| `skipDist` | Skip web build in frontend project |
| `forceClean` | Force non-incremental frontend build |
| `runServer` | Start dev server at `http://localhost:5555` |

## Running E2E Tests (Playwright)

Tests are located in `models/{ModelName}/application/e2e/{Actor}/playwright/tests/`.

```bash
cd models/ActionGroupTest/application
npm install
npx playwright test
```

## Docker Deployment

```bash
# Load and run a versioned Docker image
export VERSION=1.0.0-SNAPSHOT
curl -u $NEXUS_USER:$NEXUS_PASSWORD \
  https://nexus.judo.technology/repository/maven-judong-snapshots/hu/blackbelt/judo/tatami/itests/tatami-jsl-tests-docker/$VERSION/tatami-jsl-tests-docker-$VERSION.tar \
  -o /tmp/judo-$VERSION.tar

docker load --input /tmp/judo-$VERSION.tar
docker run --restart=always -d --name tatami-jsl-tests \
  -p 8181:8181 \
  -e JUDO_PLATFORM_KEYCLOAK_AUTH_SERVER_URL=https://auth.tatami-jsl-tests.judo.technology/auth \
  -e JUDO_PLATFORM_KEYCLOAK_DEFAULT_PASSWORD_POLICY=SAME_EMAIL \
  hu.blackbelt.judo.tatami.itests
```

> **Note:** Keycloak must be running for authentication. See `start-keycloak.sh` in `.github/workflows/`.

## Adding a New Test Model

1. Add the model entry and its actors to `test-models.yaml`:
   ```yaml
   models:
     - name: MyNewModel
       actors:
         - name: MyNewModel::Admin
           testActor: true
       playwrightTest: true   # optional: enables E2E test generation
   ```
2. Run `./regenerate-project.sh` to generate the project structure.
3. Place your JSL model file in `models/MyNewModel/src/main/model/MyNewModel.jsl`.

### Adding Playwright Tests

1. Set `playwrightTest: true` in `test-models.yaml` for your model.
2. Run `./regenerate-project.sh`.
3. Generate the application in the model folder.
4. Place tests in `application/e2e/{Actor}/playwright/tests/`.
5. To customize generated files, add paths to `.generator-ignore`:
   ```
   playwright/helpers/ApiHelper.ts
   playwright/helpers/TableHelper.ts
   ```

## Template System

The generator uses a layered template system defined in `generator-template/src/main/resources/tatami-tests.yaml`. Each entry specifies:

| Field | Description |
|-------|-------------|
| `name` | Logical identifier (used for overrides) |
| `factoryExpression` | SpEL expression returning objects to iterate over |
| `pathExpression` | SpEL expression computing the output file path |
| `templateName` | Path to the Handlebars `.hbs` template |
| `actorTypeBased` | If `true`, template runs once per actor |
| `templateContext` | Additional SpEL-computed variables for the template |
| `exclude` | Set `true` in an override to remove a base template |
| `copy` | Set `true` to copy binary files without templating |
| `permission` | Unix file permissions (e.g., `rwxrwx---`) |

### Template Context Variables

| Variable | Description |
|----------|-------------|
| `#self` | Current element from `factoryExpression` |
| `#model` | The `TestModels` instance |
| `#actors` | Set of all actors |
| `#actor` | Current actor (when `actorTypeBased: true`) |
| `#template` | Current `GeneratorTemplate` |

### Template Overrides

Place override templates in `generator-overrides/`. Overrides can:
- **Replace**: Define a template entry with the same `name` — all fields are replaced.
- **Decorate**: Suffix the template file with `.override.hbs` — the original can be included via Handlebars fragment syntax.
- **Exclude**: Set `exclude: true` on the override entry to remove the base template.

Files can also be excluded from generation using `.generator-ignore` (glob format, same syntax as `.gitignore`).

## Test Models

### ActionGroupTest
- **URL:** `http://localhost:8181/ActionGroupTest/actiongrouptest__god/`
- **Purpose:** Tests the button widget that groups certain actions ([JNG-2594](https://blackbelt.atlassian.net/browse/JNG-2594))
- **Actor:** God (full access to galaxies, matters, planets, creatures, signs)
