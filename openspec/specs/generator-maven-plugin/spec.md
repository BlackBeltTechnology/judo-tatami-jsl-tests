# generator-maven-plugin Specification

## Purpose

The generator Maven plugin provides two Maven goals (`generate` and `checksum`) that integrate the TatamiTestModelGenerator into the Maven build lifecycle — handling artifact resolution, classloader setup, helper class discovery, and template URI layering.

## Architecture

The module contains three classes in `hu.blackbelt.judo.tatami.jsl.tests.generator.maven.plugin`:

- **AbstractTatamiTestsProjectMojo** — Abstract base Mojo with shared Maven parameter injection (`MavenProject`, `RepositorySystem`, `RepositorySystemSession`, `RemoteRepository` list, `PluginDescriptor`). Provides utility methods for artifact resolution (Eclipse Aether), archive extraction (TAR/ZIP/BZIP2), and classloader management.
- **TatamiTestsProjectGenerateMojo** — Concrete Mojo (`@Mojo(name="generate")`, phase `GENERATE_RESOURCES`). Resolves template URIs, loads helper classes, scans for `@TemplateHelper`/`@ContextAccessor` annotations, creates `ModelGeneratorContext`, and calls `TatamiTestModelGenerator.generateToDirectory()`.
- **TatamiTestsProjectCalculateChecksumMojo** — Concrete Mojo (`@Mojo(name="checksum")`, phase `GENERATE_RESOURCES`). Calls `TatamiTestModelGenerator.recalculateChecksumForDirectory()`.
- **ArchiveTuplet** (inner class) — Holds an `ArchiveEntry` and `ArchiveInputStream` pair for archive iteration.

## Requirements

### Requirement: Maven Artifact Resolution

The plugin SHALL resolve template and model artifacts using Maven coordinates via Eclipse Aether.

#### Scenario: Resolve mvn: URI
- **GIVEN** a URI in the format `mvn:groupId:artifactId:version`
- **WHEN** `getArtifact(url)` is called
- **THEN** the artifact JAR is resolved from configured repositories and returned as a `File`

#### Scenario: Resolve mvn: URI with archive path
- **GIVEN** a URI in the format `mvn:groupId:artifactId:version!path/in/archive`
- **WHEN** `getFileFromArchive()` or `extractArchive()` is called
- **THEN** the specified path within the archive is extracted to a temporary directory

#### Scenario: Resolve file path URI
- **GIVEN** a plain file path (not starting with `mvn:`)
- **WHEN** `getArtifact(url)` is called
- **THEN** the path is returned as a `File` directly

### Requirement: Classloader Setup

The plugin SHALL configure a URLClassLoader containing both project and plugin dependencies for helper class loading.

#### Scenario: Set context classloader
- **GIVEN** a Maven project with compile dependencies and a plugin with its own dependencies
- **WHEN** `setContextClassLoader()` is called
- **THEN** the thread's context classloader is a `URLClassLoader` containing all dependency JARs from both the project and the plugin

### Requirement: Helper Class Discovery

The plugin SHALL discover and load helper classes via explicit configuration and classpath scanning.

#### Scenario: Load explicitly configured helpers
- **GIVEN** a `helpers` list containing fully qualified class names
- **WHEN** `performExecutionOnJslParameters()` executes
- **THEN** all listed classes are loaded and added to the generator context

#### Scenario: Scan for annotated helpers
- **GIVEN** `scanDependencies=true` and `scanPackages` containing package names
- **WHEN** `performExecutionOnJslParameters()` executes
- **THEN** `TemplateHelperFinder` discovers classes annotated with `@TemplateHelper` in the specified packages

### Requirement: Context Accessor Resolution

The plugin SHALL resolve at most one `@ContextAccessor` class for template context binding.

#### Scenario: Explicit context accessor
- **GIVEN** a `contextAccessor` configuration value with a fully qualified class name
- **WHEN** the Mojo executes
- **THEN** the specified class is loaded and set as the context accessor

#### Scenario: Scanned context accessor
- **GIVEN** `scanDependencies=true` and exactly one `@ContextAccessor` class on the classpath
- **WHEN** the Mojo executes
- **THEN** the discovered class is set as the context accessor

### Requirement: Template URI Layering

The plugin SHALL resolve multiple template URIs and combine them into a layered `ModelGeneratorContext`.

#### Scenario: Multiple template URIs
- **GIVEN** a `uris` list with 3 entries (artifact URI, override directory, local resources)
- **WHEN** `performExecutionOnJslParameters()` resolves them
- **THEN** a `ModelGeneratorContext` is created with all resolved directories in order (last URI has highest override priority)

### Requirement: Archive Format Support

The plugin SHALL support extracting files from TAR.GZ, ZIP, and BZIP2 archives.

#### Scenario: Extract from TAR.GZ
- **GIVEN** a `.tar.gz` artifact containing template files
- **WHEN** `extractArchive()` or `iterateArchive()` is called
- **THEN** files are extracted correctly from the TAR.GZ format

### Requirement: Test Models Loading

The plugin SHALL load the `test-models.yaml` file specified in the `testModels` parameter.

#### Scenario: Load test models from file path
- **GIVEN** a `testModels` parameter pointing to a YAML file
- **WHEN** `addTestModels()` is called
- **THEN** the YAML is deserialized into `TestModels` and set on the generator parameter builder
