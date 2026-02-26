# generator-engine Specification

## Purpose

The generator engine is the core code generation library that reads `TestModels` from YAML descriptors, evaluates SpringEL expressions for file paths and factory iterations, renders Handlebars templates, and writes generated files to disk — supporting both model-level and per-actor generation.

## Architecture

The module contains the following key classes in `hu.blackbelt.judo.tatami.jsl.itests.generator.engine`:

- **TatamiTestModelGenerator** — Static utility class with methods for generation and checksum validation. Maps `TatamiTestsModelGeneratorParameter` to `GeneratorParameter<Actor>` and delegates to the generator-commons framework.
- **TatamiTestsModelGeneratorParameter** — Lombok `@Builder` parameter object holding: `TestModels`, `ModelGeneratorContext`, actor predicate, target directory resolvers, logger, extra context variables, and validateChecksum flag.
- **TestModels** — Root model class deserialized from `test-models.yaml` via Jackson YAMLFactory. Contains a list of `Model` instances.
- **Model** — Represents a single test model with `name`, `actors` list, `playwrightTest` flag, and `skipGitIgnore` flag.
- **Actor** — Represents an actor within a model with `name` and `testActor` flag.

## Requirements

### Requirement: YAML Model Loading

TestModels SHALL be deserializable from a YAML URL using Jackson YAMLFactory with support for empty arrays as null.

#### Scenario: Load valid test-models.yaml
- **GIVEN** a YAML file containing a `models` list with model entries and actor sub-entries
- **WHEN** `TestModels.loadYamlURL(url)` is called
- **THEN** a `TestModels` instance is returned with correctly populated `Model` and `Actor` objects

#### Scenario: Load YAML with missing file
- **GIVEN** a URL pointing to a non-existent file
- **WHEN** `TestModels.loadYamlURL(url)` is called
- **THEN** a `RuntimeException` wrapping `FileNotFoundException` is thrown

### Requirement: Parameter Mapping

TatamiTestModelGenerator SHALL map `TatamiTestsModelGeneratorParameter` to a `GeneratorParameter<Actor>` that the generator-commons framework can execute.

#### Scenario: Map parameters with context variables
- **GIVEN** a `TatamiTestsModelGeneratorParameter` with `testModels`, `generatorContext`, target resolvers, and extra context variables
- **WHEN** `mapTestModelParameters()` is called
- **THEN** the resulting `GeneratorParameter<Actor>` contains context entries for `SELF`, `ACTORS`, `ACTOR`, `MODEL`, `TEMPLATE`, and `ADD_DEBUG_TO_TEMPLATE`

### Requirement: Actor Extraction

The engine SHALL extract all actors from all models in the TestModels instance and provide them as a flat set for template context.

#### Scenario: Multiple models with multiple actors
- **GIVEN** TestModels containing 3 models with 2 actors each
- **WHEN** generation is executed
- **THEN** the `#actors` context variable contains all 6 actors

### Requirement: Directory Generation

`generateToDirectory()` SHALL write all generated files to the directory resolved by `targetDirectoryResolver` and `actorTypeTargetDirectoryResolver`.

#### Scenario: Generate to target directory
- **GIVEN** a valid `TatamiTestsModelGeneratorParameter` with templates and models
- **WHEN** `generateToDirectory(params)` is called
- **THEN** files are written to the resolved target directory according to template `pathExpression` values

### Requirement: Checksum Validation

`recalculateChecksumForDirectory()` SHALL validate or regenerate file checksums for all generated files.

#### Scenario: Validate checksums after generation
- **GIVEN** a previously generated directory
- **WHEN** `recalculateChecksumForDirectory(params)` is called with `validateChecksum=true`
- **THEN** all generated files are verified against their stored checksums

### Requirement: Actor Filtering

The engine SHALL support filtering actors via the `actorTypePredicate` in `TatamiTestsModelGeneratorParameter`.

#### Scenario: Generate for specific actors only
- **GIVEN** a parameter with `actorTypePredicate` that accepts only actors where `testActor=true`
- **WHEN** generation is executed
- **THEN** only actor-type-based templates for matching actors produce output files

### Requirement: Fallback Logger

When no logger is provided, the engine SHALL use the SLF4J logger from the `TestModels` class as fallback.

#### Scenario: No logger provided
- **GIVEN** a `TatamiTestsModelGeneratorParameter` with `log=null`
- **WHEN** `execute(params)` is called
- **THEN** logging output goes to the SLF4J logger of `TestModels`
