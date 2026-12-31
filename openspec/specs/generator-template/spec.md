# generator-template Specification

## Purpose

The generator template module provides all Handlebars templates, the YAML template descriptor (`tatami-tests.yaml`), and helper classes that define what files are generated and how template context variables are resolved.

## Architecture

The module contains two helper classes and a comprehensive template resource tree:

- **ModelHelper** (`@TemplateHelper`, extends `StaticMethodValueResolver`) — Provides static utility methods for name transformations (path format, URL format, environment variable format) and model filtering, accessible in both Handlebars and SpringEL contexts.
- **StoredVariableHelper** (`@TemplateHelper`, `@ContextAccessor`, extends `StaticMethodValueResolver`) — Uses ThreadLocal storage to pass context between the Maven plugin and template evaluation threads. Provides module generation flags and parameter accessors.
- **tatami-tests.yaml** — Template descriptor with 72 entries defining all generated files (POMs, scripts, workflows, features, properties).
- **Handlebars templates** (`.hbs` files) — Located in `src/main/resources/` under `models/`, `github/`, `karaf-features/` subdirectories.

## Requirements

### Requirement: Name Transformation

ModelHelper SHALL provide deterministic name transformation methods for converting model/actor names into path, URL, and environment variable formats.

#### Scenario: Path name transformation
- **GIVEN** a fully qualified name like `"ActionGroupTest::God"`
- **WHEN** `pathName(name)` is called
- **THEN** the result is lowercase with separators replaced by `__` (e.g., `"actiongrouptest__god"`)

#### Scenario: URL name transformation
- **GIVEN** a fully qualified name like `"ActionGroupTest::God"`
- **WHEN** `urlName(name)` is called
- **THEN** separators are replaced by `/`

#### Scenario: Environment variable name transformation
- **GIVEN** a fully qualified name like `"ActionGroupTest::God"`
- **WHEN** `envName(name)` is called
- **THEN** the result is uppercase with separators replaced by `_`

### Requirement: ThreadLocal Context Binding

StoredVariableHelper SHALL store and retrieve template parameters via ThreadLocal to support concurrent template rendering.

#### Scenario: Bind and retrieve context
- **GIVEN** a `Map<String, Object>` containing template parameters
- **WHEN** `bindContext(map)` is called on one thread
- **THEN** `getApiPrefixLocal()`, `isDebugPrint()`, and `shouldGenerate*Module()` return values from that thread's context

#### Scenario: Thread isolation
- **GIVEN** two threads with different context maps bound
- **WHEN** each thread calls accessor methods
- **THEN** each thread sees only its own bound context values

### Requirement: Module Generation Flags

StoredVariableHelper SHALL provide boolean accessors for all module generation flags configured via template parameters.

#### Scenario: Check module generation flags
- **GIVEN** a context with `generateFrontendModule=true` and `generateDockerModule=false`
- **WHEN** `shouldGenerateFrontendModule()` and `shouldGenerateDockerModule()` are called
- **THEN** they return `true` and `false` respectively

The supported module flags are: `generateModelModule`, `generateSdkModule`, `generateApplicationModule`, `generateRestModule`, `generateInternalModule`, `generateFrontendModule`, `generateE2EModule`, `generateDockerModule`, `generateInterceptorModule`, `generateSchemaModule`, `generateKarafModule`, `generateLauncherModule`.

### Requirement: Git Ignore Filtering

ModelHelper SHALL filter models to exclude those with `skipGitIgnore=true` from `.gitignore` generation.

#### Scenario: Filter models for gitignore
- **GIVEN** a list of models where one has `skipGitIgnore=true`
- **WHEN** `generateGitIgnore(models)` is called
- **THEN** the returned list excludes models with `skipGitIgnore=true`

### Requirement: Template Descriptor Completeness

The `tatami-tests.yaml` descriptor SHALL define template entries for all required generated files.

#### Scenario: Models POM generation
- **WHEN** the template descriptor is loaded
- **THEN** it contains entries for `models/pom.xml`, `models/model/pom.xml`, and model-level scripts (`judo.sh`, `judo.properties`)

#### Scenario: Workflow generation
- **WHEN** the template descriptor is loaded
- **THEN** it contains entries for `github/workflows/build.yml` and `github/workflows/playwright-e2e.yml`

#### Scenario: Karaf feature generation
- **WHEN** the template descriptor is loaded
- **THEN** it contains entries for `karaf-features/pom.xml` and `karaf-features/src/main/feature/feature.xml`

### Requirement: Template Override Support

Templates in this module SHALL support the override mechanism defined by the generator-commons framework.

#### Scenario: Override via same-name entry
- **GIVEN** a base template entry named `"models/pom.xml"` and an override YAML with the same name
- **WHEN** generation runs with both template URIs
- **THEN** the override entry's fields replace the base entry's fields

#### Scenario: Decorator override
- **GIVEN** a base template `test1/actorToOverride.hbs` and an override file `test1/actorToOverride.override.hbs`
- **WHEN** generation runs
- **THEN** the override template decorates the original, and the original can be included via Handlebars fragment syntax

### Requirement: Aggregated Karaf modules SHALL run on Karaf 4.5
The generated `karaf-features` module and the `karaf-offline` module SHALL only use features that exist for Karaf 4.5, and SHALL contain every bundle the generated applications need, so that the offline distribution of all test models resolves and starts.

#### Scenario: Features of Karaf 4.4 are not used
- **WHEN** `karaf-features/src/main/feature/feature.xml` is generated
- **THEN** it does not contain the feature `pax-cdi-weld`
- **AND** Spring comes from the `features-spring-legacy` repository of `judo-platform-karaf-features`, not from the `spring-legacy` repository of Karaf

#### Scenario: REST bundles resolve
- **WHEN** the REST bundle of a test model is generated with OpenAPI annotations
- **THEN** the aggregated prototype feature contains the `swagger-annotations` bundle

#### Scenario: Old JAXB is not offered by the system bundle
- **WHEN** the offline distribution is built with `-Ddist=true`
- **THEN** its `etc/jre.properties` does not list the `javax.xml.bind` packages

#### Scenario: Offline distribution writes its log
- **WHEN** the offline distribution is started
- **THEN** Log4j accepts `etc/org.ops4j.pax.logging.cfg` and `data/log/karaf.log` contains the messages of the bundles
