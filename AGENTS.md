# JUDO Tatami JSL Tests — Project Documentation

## Project Overview


**Repository:** BlackBeltTechnology/judo-tatami-jsl-tests
**License:** Eclipse Public License 2.0 (EPL-2.0)
**Java Version:** 21 (Zulu, managed via SDKMAN)
**Build System:** Maven 3.9.2 with Maven Daemon (mvnd 1.0-m6-m40)

1. **Code generation platform** that produces full-stack test applications from YAML model descriptors and JSL (JUDO Scripting Language) model files.
2. **Multi-stage template engine** using Handlebars templates with SpringEL expressions, supporting layered overrides and actor-based generation.
3. **Maven plugin** (`generate` and `checksum` goals) that orchestrates the generation pipeline — resolving artifacts, loading helpers, and driving the template engine.
4. **Generated output** includes complete Maven projects (POMs, backend, React frontend), GitHub Actions workflows, Karaf/OSGi features, and Docker packaging.
5. **E2E testing** via Playwright for generated frontends, configurable per-model in `test-models.yaml`.

## Code Instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

## Directory Structure

```
judo-tatami-jsl-tests/
├── generator-engine/          # Core generation logic (TatamiTestModelGenerator)
├── generator-maven-plugin/    # Maven plugin wrapping the generator (Mojo classes)
├── generator-template/        # Handlebars templates, YAML configs, helper classes
├── models/                    # Test model definitions (JSL + generated applications)
│   └── ActionGroupTest/       # Example model with JSL source and application
├── karaf-features/            # Karaf feature aggregation (generated)
├── karaf-offline/             # Offline Karaf distribution (generated)
├── docker/                    # Docker image construction (generated)
├── e2e/                       # E2E test orchestration
├── .github/workflows/         # CI/CD workflows (partially generated)
├── test-models.yaml           # Central model registry
├── regenerate-project.sh      # Regeneration script (builds generator + regenerates)
└── pom.xml                    # Root aggregator POM (profile-based module activation)
```

## Core Modules

### Generator Layer

| Module | Type | Purpose |
|--------|------|---------|
| `generator-engine/` | Library | `TatamiTestModelGenerator` — reads `TestModels` from YAML, evaluates SpEL expressions, renders Handlebars templates, writes files asynchronously |
| `generator-maven-plugin/` | Maven Plugin | `TatamiTestsProjectGenerateMojo` (goal: `generate`) and `TatamiTestsProjectCalculateChecksumMojo` (goal: `checksum`) — resolves artifacts via Eclipse Aether, loads helpers via classpath scanning |
| `generator-template/` | Resources | Contains `tatami-tests.yaml` (72 template entries), `.hbs` Handlebars templates, and helper classes (`ModelHelper`, `StoredVariableHelper`) |

### Generated / Runtime Layer

| Module | Type | Purpose |
|--------|------|---------|
| `models/` | Multi-module | Each sub-directory is a self-contained model project with JSL source (`src/main/model/*.jsl`) and generated application (backend + React frontend) |
| `karaf-features/` | Karaf Feature | Aggregates OSGi bundles from all models into Karaf feature descriptors |
| `karaf-offline/` | Karaf Assembly | Builds offline Karaf distribution for network-isolated deployments |
| `docker/` | Docker | Produces Docker images from the Karaf assembly |
| `e2e/` | Test | Playwright-based E2E test execution for models with `playwrightTest: true` |

## Technology Stack

### Core Technologies
- **Java 21** — compilation target, module opens configured in `.mvn/jvm.config`
- **Handlebars 4.4.0** (via jknack) — template engine for `.hbs` files
- **Spring Expression Language 5.0.0** — expressions in YAML descriptors (`factoryExpression`, `pathExpression`)
- **Jackson 2.17.2** (YAML) — deserialization of `test-models.yaml` and template configs
- **Lombok 1.18.34** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j` throughout
- **Apache Karaf 4.4.7** — OSGi runtime and feature assembly
- **Keycloak 23.0** — authentication for test deployments

### Build & Quality
- **Maven 3.9.2** with wrapper (`mvnw`)
- **Maven Daemon (mvnd)** for parallel builds
- **flatten-maven-plugin 1.5.0** — CI-friendly POM resolution using `${revision}`
- **maven-bundle-plugin 5.1.9** — OSGi bundle generation
- **checksum-maven-plugin 1.10** — artifact integrity verification
- **Playwright** (TypeScript) — E2E browser testing
- **JUDO Generator Commons** — `@TemplateHelper`, `@ContextAccessor` annotations, classpath scanning

### Key JUDO Dependencies
- `judo-meta-jsl` — JSL metamodel
- `judo-tatami-jsl` — JSL-to-PSM transformation
- `judo-platform` — runtime platform
- `judo-ui-react-template` — React frontend generation
- `judo-ui-e2e-template` — E2E test scaffolding
- `judo-generator-commons` — generator framework (helpers, value resolvers)
- `epsilon-runtime` — model-to-text transformation engine

## Build Commands

```bash
# Full regeneration (recommended for first-time setup)
./regenerate-project.sh

# Build generator modules only
mvn -DgeneratorCompile=true clean install

# Regenerate model POMs, karaf features, and GitHub Actions workflows
mvn -DmodulesGeneration=true install

# Build model projects (JSL compilation + application generation)
mvn -Dmodels=true install

# Run E2E tests
mvn -De2e=true install

# Build Karaf/Docker distributions
mvn -Ddist=true install

# Skip tests during any build
mvn install -DskipTests
```

### Maven Profiles

| Profile | Activation | Modules Included |
|---------|-----------|-----------------|
| `generator-modules` | `-DgeneratorCompile=true` | generator-engine, generator-maven-plugin, generator-template |
| `model-modules` | `-DmodulesGeneration=true` | Runs generator plugin to regenerate project structure |
| `models` | `-Dmodels=true` | models/ |
| `e2e` | `-De2e=true` | e2e/ |
| `dist` | `-Ddist=true` | karaf-features, karaf-offline, docker |
| `generate-checksum` | Default (unless `-Dignore_checksum=true`) | Produces artifact checksums (CSV + XML) |
| `sign-artifacts` | Manual | GPG signing via sign-maven-plugin |
| `release-judong` | Manual | Deploy to Judong Nexus |
| `release-central` | Manual | Deploy to Maven Central (Sonatype OSSRH) |
| `release-dummy` | Manual | Deploy to `/tmp/` (testing) |
| `generate-github-asciidoc-diagrams` | Manual | Generate diagrams from AsciiDoc sources |
| `update-source-code-license` | Manual | Update EPL-2.0 license headers |

## Key Configuration Files

| File | Purpose |
|------|---------|
| `test-models.yaml` | Central registry of test models, actors, and Playwright test flags |
| `pom.xml` | Root aggregator with all JUDO dependency versions and profile definitions |
| `.sdkmanrc` | SDK versions: Java 21.0.4-zulu, Maven 3.9.2, mvnd 1.0-m6-m40 |
| `.mvn/jvm.config` | JVM settings: 1-2GB heap, module opens for Java 21 |
| `.mvn/extensions.xml` | Maven wagon extensions (file + WebDAV protocols) |
| `regenerate-project.sh` | Builds generator, runs generation, copies output to repo root |
| `generator-template/src/main/resources/tatami-tests.yaml` | Template descriptor (72 entries defining all generated files) |

## Development Environment

**Required:**
- Java 21 JDK (install via `sdk env` if using SDKMAN)
- Maven 3.9.2+
- Maven Daemon (mvnd) for parallel builds
- Node.js 18+ and pnpm 8+ (for frontend and E2E tests)

**Recommended:**
- SDKMAN for automatic SDK management (`.sdkmanrc` in repo root)
- Docker for local deployment testing

## Git Workflow

- **Main Branch:** `develop`
- **Release Branch:** `master` (contains latest released sources)
- **Versioning:** `${revision}` property = `1.0.0-SNAPSHOT` (flatten-maven-plugin resolves for CI)
- **Branching Model:** GitFlow — feature/, release/, bugfix/, support/, hotfix/ branches
- **Commit Rule:** Every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI Runner:** Custom `judong` self-hosted runner
- **Artifacts:** Deployed to Judong Nexus (snapshots) or Sonatype OSSRH (releases)

## Important Notes

1. **Generated files are marked** with XML/HTML comments containing factory expression, path expression, and template name — do not edit these manually.
2. **Profile-based build** — modules are NOT listed in the root POM's `<modules>` section. They are activated exclusively via Maven profiles (`-DgeneratorCompile=true`, `-Dmodels=true`, etc.).
3. **Template overrides** work in reverse order: the last URI in the `uris` list has highest priority. Use `.generator-ignore` (glob format) to prevent regeneration of manually edited files.
4. **Actor-based generation** means each actor (e.g., "God", "Admin") gets its own frontend, API endpoints, and E2E test scaffold.
5. **ThreadLocal context** — `StoredVariableHelper` uses ThreadLocal for passing context to templates, since generation runs in multiple threads via `CompletableFuture`.
6. **Package namespace:** `hu.blackbelt.judo.tatami.jsl.itests.*` for all modules.
7. **Lombok is used heavily** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j`, `@AllArgsConstructor`, `@NoArgsConstructor` on model and parameter classes.

## Related Documentation

- [README.md](README.md) — Project overview, build commands, architecture diagrams
- [generator-maven-plugin/README.md](generator-maven-plugin/README.md) — Plugin configuration, template descriptor format, override mechanism
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD workflow orchestration, branching strategy, version numbering
