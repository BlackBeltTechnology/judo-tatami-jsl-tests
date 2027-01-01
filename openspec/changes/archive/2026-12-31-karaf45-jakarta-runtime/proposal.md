## Why

This change is part of the multi-module feature: **karaf45-jakarta-runtime**

### Master Feature Context
> Batch position 3 of 4. `karaf45-jakarta-spike` has the verdict `GO`; the scope comes from its findings.

## Why

Karaf 4.4 does not run on JDK 25, so the Karaf runtime of JUDO is limited to Java 21. Karaf 4.5 supports both. It runs on Java 21, which lets JUDO move the container first and the JDK later.

Karaf 4.5 uses Jakarta EE. Inside one container a bundle that uses `javax.ws.rs` or `javax.servlet` cannot work with services of the `jakarta` packages. Libraries, runtime, generators and application code therefore have to move together.

## What Changes

- **BREAKING**: Karaf 4.4.7 and 4.4.8 become 4.5.1, still on Java 21.
- **BREAKING**: REST, servlet and JAXB move from `javax.*` to `jakarta.*` in runtime, generators and templates. All other `javax` packages stay, because Karaf 4.5 and the libraries still work with them.
- CXF moves to 4.2.5, Jetty to 12, Jackson to 2.23.1. CXF 4 has no Karaf support any more, so JUDO maintains its own feature file and five classes.
- **BREAKING**: a new major version. Karaf 4.4 and the `javax` line get no more fixes after the switch.
- A migration guide for custom operations, interceptors and hand-written REST code.

## Capabilities

### New Capabilities
- `jakarta-karaf-runtime`: running JUDO applications on Karaf 4.5 with Jakarta APIs.

### Modified Capabilities
None at master level.

## Impact

- **19 modules** need real changes. Most work: `judo-platform`, `judo-runtime-core`, `cxf-jaxrs-application-manager`.
- **20 modules** only need the conversion script, for their integration tests.
- **Applications**: regenerate, and convert custom code that uses `javax` APIs.
- `judo-documentation` gets the migration guide; two of its pages show `javax.ws.rs` code.
- **`standalone-guice-runtime`** uses the same `judo-runtime-core` and moves to Jakarta too. Its application jars are rebuilt, or converted with Eclipse Transformer. Decided on 2026-12-30.
- **Out of scope**: JDK 25, removing Karaf, Spring Boot 4, the lightweight Karaf services (`karaf-web`, `karaf-light`).


### Module-Specific Context (judo-tatami-jsl-tests)
# judo-tatami-jsl-tests — module agent doctrine

## Module purpose

`judo-tatami-jsl-tests` is the **JSL-front-end proof of the Tatami chain**: it
takes a model written in the JSL textual DSL (`models/<Name>/src/main/model/*.jsl`
— entities, typed value declarations, `widget` bindings, enums, actors), runs
the `judo-tatami-jsl` transformation chain over it (JSL → PSM → ASM / RDBMS /
expression / OpenAPI / SDK on the server side, JSL → UI model → React frontend
on the client side), assembles the result into a Karaf feature and Docker
image, boots it against Keycloak, and drives the running frontend with
Playwright. What is under test is the whole chain from textual model to running
application, not any single class.

The current fixture is `ActionGroupTest` with one test actor
(`ActionGroupTest::God`, `playwrightTest: true`) — a deliberately small model
that exercises action grouping on the generated UI end to end. A failure here
means either the JSL parser/metamodel, one of the downstream transformations,
or one of the generators emitted something the previous revision did not; the
narrow fixture is what makes that fault localisable.

**Difference from `judo-tatami-tests`:** identical intent, different model front
end. `judo-tatami-tests` drives the *same* downstream transformations from
graphically authored ESM models (`.model` + Sirius `.aird`) across ~28 fixtures;
this repo drives them from JSL text. JSL also carries UI intent directly
(`widget` declarations in the model source), so this reactor is the one that
proves the JSL→UI path, where `judo-tatami-tests` proves the ESM→UI (`esm2ui`)
path. A break in exactly one of the two localises the fault to that front end;
a break in both points at the shared core.

The repo is, secondarily, **a generator of itself**: `test-models.yaml` plus the
Handlebars template bundle expand into the model POMs, GitHub workflows, Karaf
feature descriptors and shell scripts committed here. Generated files carry an
XML/HTML marker comment naming their factory expression, path expression and
template — hand-editing one is a defect; edit the registry or the template and
run `./regenerate-project.sh`.

**Repository:** BlackBeltTechnology/judo-tatami-jsl-tests ·
**License:** EPL-2.0 · **Java:** 21 (Zulu, via SDKMAN) ·
**Build:** Maven wrapper (`./mvnw`, Maven 3.9.4; `regenerate-project.sh` and the reference `judo.sh` default to `mvnd`, `JUDO_MVN=mvnw` selects the wrapper), `${revision}` = `1.0.0-SNAPSHOT` ·
**Package namespace:** `hu.blackbelt.judo.tatami.jsl.itests.*`.

## Reactor map

The root `pom.xml` declares **no unconditional `<modules>`** — every reactor
entry is activated exclusively by a profile property, so a plain `./mvnw install`
builds the parent alone.

<modules>
  <!-- profile: generator-modules  (-DgeneratorCompile=true) -->
  <module>generator-engine</module>
  <module>generator-maven-plugin</module>
  <module>generator-template</module>
  <!-- profile: models  (-Dmodels=true) -->
  <module>models</module>
  <!-- profile: e2e  (-De2e=true) -->
  <module>e2e</module>
  <!-- profile: dist  (-Ddist=true) -->
  <module>karaf-features</module>
  <module>karaf-offline</module>
  <module>docker</module>
</modules>

| Module | Profile | What it contributes |
|---|---|---|
| `generator-engine` | `generator-modules` | Decides what files this repository contains. `TatamiTestModelGenerator` reads `TestModels`/`Model`/`Actor` from the YAML registry, evaluates the SpEL `factoryExpression`/`pathExpression` of each template entry, renders Handlebars, and writes output asynchronously through `CompletableFuture`; `TatamiTestsModelGeneratorParameter` carries the run configuration. |
| `generator-maven-plugin` | `generator-modules` | Makes the engine runnable from a build. `TatamiTestsProjectGenerateMojo` (goal `generate`) and `TatamiTestsProjectCalculateChecksumMojo` (goal `checksum`) extend `AbstractTatamiTestsProjectMojo`; the plugin resolves template artifacts through Eclipse Aether and discovers `@TemplateHelper`/`@ContextAccessor` contributions by classpath scan. The checksum goal is what detects a generated file drifting from its template. |
| `generator-template` | `generator-modules` | The template bundle: `tatami-tests.yaml` indexes the template entries defining every generated file, alongside `.hbs` sources for model POMs, `judo.sh`/`judo.properties`/`judo-karaf.env`, Karaf `feature.xml`, and the `build.yml`/`playwright-e2e.yml` CI workflows. `ModelHelper` supplies the name transformations templates call; `StoredVariableHelper` carries per-thread context across the parallel generation run. |
| `models` | `models` | Aggregator over the JSL fixture projects (currently `ActionGroupTest`). Each holds the JSL source under `src/main/model/`, its `judo.properties`/`judo.sh`/`judo-karaf.env` runtime configuration, a `generator-overrides/` slot, and the generated `application/` tree (backend, React frontend per actor, Karaf features). This is where the transformation chain is actually executed. |
| `e2e` | `e2e` | Playwright end-to-end execution for models flagged `playwrightTest: true`, per actor flagged `testActor: true`. Built only under `-De2e=true`; the tree is materialised by the generation/CI flow rather than tracked at rest. |
| `karaf-features` | `dist` | Aggregates the OSGi bundles produced across the models into Karaf feature descriptors — the single install unit for a container. |
| `karaf-offline` | `dist` | Offline Karaf assembly with features pre-provisioned and runtime config (`org.ops4j.pax.logging.cfg`, `users.properties`) baked in, so a test run is reproducible without network resolution. |
| `docker` | `dist` | Packages that Karaf assembly as a container image — the artifact CI and manual test environments boot. |

## Build Commands

```bash
# Full regeneration (recommended for first-time setup)
./regenerate-project.sh

# Build generator modules only
./mvnw -DgeneratorCompile=true clean install

# Regenerate model POMs, karaf features, and GitHub Actions workflows
./mvnw -DmodulesGeneration=true install

# Build model projects (JSL compilation + application generation)
./mvnw -Dmodels=true install

# Run E2E tests
./mvnw -De2e=true install

# Build Karaf/Docker distributions
./mvnw -Ddist=true install

# Skip tests during any build
./mvnw install -DskipTests
```

All builds run through the Maven wrapper (`./mvnw`); `regenerate-project.sh`
defaults to `mvnd` (falls back to `./mvnw` with one notice when mvnd is not available; `JUDO_MVN=mvnw` selects the wrapper,
`JUDO_MVN=mvnd` requires mvnd, anything else is rejected; `JUDO_SDKMAN=0` skips `sdk env`; changes project-local-toolchain, mvnd-default). `models/<Name>/prepare-test.sh`
prepares a single model project for a test run.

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

## Technology stack

### Core technologies
- **Java 21** — compilation target, module opens configured in `.mvn/jvm.config`
- **Handlebars 4.4.0** (via jknack) — template engine for `.hbs` files
- **Spring Expression Language 5.0.0** — expressions in YAML descriptors (`factoryExpression`, `pathExpression`)
- **Jackson 2.17.2** (YAML) — deserialization of `test-models.yaml` and template configs
- **Lombok 1.18.48** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j` throughout
- **Apache Karaf 4.4.7** — OSGi runtime and feature assembly
- **Keycloak 23.0** — authentication for test deployments

### Build & quality
- **Maven 3.9.4** via the wrapper (`./mvnw`)
- **Maven Daemon (mvnd)** default of `regenerate-project.sh` and the reference `judo.sh` (pinned in `.sdkmanrc`); `JUDO_MVN=mvnw` switches to `./mvnw`, which is also the fallback when mvnd is missing
- **flatten-maven-plugin 1.5.0** — CI-friendly POM resolution using `${revision}`
- **maven-bundle-plugin 5.1.9** — OSGi bundle generation
- **checksum-maven-plugin 1.10** — artifact integrity verification
- **Playwright** (TypeScript) — E2E browser testing
- **JUDO Generator Commons** — `@TemplateHelper`, `@ContextAccessor` annotations, classpath scanning

### Key JUDO dependencies
- `judo-meta-jsl` — JSL metamodel
- `judo-tatami-jsl` — JSL-to-PSM transformation
- `judo-platform` — runtime platform
- `judo-ui-react-template` — React frontend generation
- `judo-ui-e2e-template` — E2E test scaffolding
- `judo-generator-commons` — generator framework (helpers, value resolvers)
- `epsilon-runtime` — model-to-text transformation engine

## Architecture pointers

- `test-models.yaml` is the central registry: every model, its actors, and the
  `testActor` / `playwrightTest` flags that decide which E2E jobs are generated.
- The root `pom.xml` is the aggregator: `${revision}` versioning, every pinned
  JUDO dependency version, and all profiles above. It carries no unconditional
  `<modules>`.
- `generator-template/src/main/resources/tatami-tests.yaml` is the template
  descriptor enumerating every generated file.
- Toolchain pinning: `.sdkmanrc` pins the JDK (21.0.4-zulu; the reference
  projects pin their own 21.0.7-zulu) and mvnd (1.0.2), never a Maven (that is `./mvnw`); JVM settings (1–2 GB heap, Java 21 module opens) in
  `.mvn/jvm.config`; wagon extensions (file + WebDAV) in `.mvn/extensions.xml`.
- `regenerate-project.sh` builds the generator, runs generation, and copies the
  output back over the repo root.
- CI workflows under `.github/workflows/` are partially generated from the
  templates in `generator-template/src/main/resources/github/workflows/`.
- [README.md](README.md) — overview, build commands, pipeline diagrams.
- [generator-maven-plugin/README.md](generator-maven-plugin/README.md) — plugin configuration, template descriptor format, override mechanism.
- [.github/CIFLOW.md](.github/CIFLOW.md) — CI/CD orchestration, branching strategy, version numbering.

## Development environment

**Required:**
- Java 21 JDK (install via `sdk env` if using SDKMAN)
- No global Maven: use `./mvnw` by hand; scripts (`regenerate-project.sh`, `judo.sh`) use mvnd by default (`JUDO_MVN=mvnw` switches)
- Node.js 18+ and pnpm 8+ (for frontend and E2E tests)

**Recommended:**
- SDKMAN for automatic SDK management (`.sdkmanrc` in repo root)
- Docker for local deployment testing

## Git workflow

- **Main branch:** `develop` · **Release branch:** `master` (latest released sources)
- **Versioning:** `${revision}` = `1.0.0-SNAPSHOT`, resolved by flatten-maven-plugin for CI
- **Branching model:** GitFlow — `feature/`, `release/`, `bugfix/`, `support/`, `hotfix/`
- **Commit rule:** every commit must reference a JIRA ticket (`JNG-xxx`)
- **CI runner:** custom `judong` self-hosted runner
- **Artifacts:** deployed to Judong Nexus (snapshots) or Sonatype OSSRH (releases)

## Scope guard — invariants an edit must not break

1. **Generated files are marked** with XML/HTML comments containing factory
   expression, path expression, and template name — do not edit these manually.
2. **Profile-based build** — modules are NOT listed in the root POM's
   `<modules>` section. They are activated exclusively via Maven profiles
   (`-DgeneratorCompile=true`, `-Dmodels=true`, etc.). A "build passed" claim
   without the relevant `-D` switch says nothing.
3. **Template overrides work in reverse order** — the last URI in the `uris`
   list has highest priority. Use `.generator-ignore` (glob format) to prevent
   regeneration of manually edited files.
4. **Actor-based generation** — each actor (e.g. `God`, `Admin`) gets its own
   frontend, API endpoints, and E2E test scaffold. Adding an actor multiplies
   generated output.
5. **ThreadLocal context** — `StoredVariableHelper` passes template context via
   ThreadLocal because generation runs on multiple threads through
   `CompletableFuture`. Storing context anywhere else races.
6. **Package namespace is fixed:** `hu.blackbelt.judo.tatami.jsl.itests.*` for
   all modules.
7. **Lombok is used heavily** — `@Builder`, `@Getter`, `@Setter`, `@Slf4j`,
   `@AllArgsConstructor`, `@NoArgsConstructor` on model and parameter classes.
8. **Keep parity with `judo-tatami-tests`** — the two reactors exist to
   distinguish a JSL front-end fault from an ESM front-end fault. Silencing a
   failure in one instead of fixing it destroys that signal.

## Code instructions

1. First think through the problem, read the codebase for relevant files.
2. Before you make any major changes, check in with me and I will verify the plan.
3. Please every step of the way just give me a high level explanation of what changes you made.
4. Make every task and code change you do as simple as possible. We want to avoid making any massive or complex changes. Every change should impact as little code as possible. Everything is about simplicity.
5. Maintain a documentation file that describes how the architecture of the app works inside and out.
6. Never speculate about code you have not opened. If the user references a specific file, you MUST read the file before answering. Make sure to investigate and read relevant files BEFORE answering questions about the codebase. Never make any claims about code before investigating unless you are certain of the correct answer - give grounded and hallucination-free answers.
7. For implementation use TDD (Test-Driven Development): write or update tests first to define the expected behaviour, verify they fail, then write the minimal implementation to make them pass.
8. Use DRY (Don't Repeat Yourself): extract reusable logic into separate classes, utilities, or components. If the same pattern appears in multiple places, refactor it into a shared helper.

<!-- dox-doctrine -->
## Documentation Update Protocol (WRITE discipline)

Per-directory `AGENTS.md` files form a tree. Each directory `AGENTS.md` is the
per-file record for the files in that directory. This module-root `AGENTS.md`
holds doctrine + architecture pointers only — never a per-file index.

**Keep the root lean.** This file loads into every agent turn — every byte costs
tokens on every turn. A verbose root file buries the rules the model must follow
(signal dilution) and measurably degrades adherence; a lean file keeps doctrine
salient. Default assumption: your update does NOT belong in the root — route it
by the table below.

**Route every doc update by kind:**

| Kind of update | Goes in |
|---|---|
| New file in a directory, or its per-file detail / change history | Nearest directory `AGENTS.md`. Add a `` | `<basename>` | <purpose> | `` row, path-alphabetical. |
| Data flow, protocol, architecture rationale | `docs/architecture.md` or a `docs/<topic>.md` |
| End-user / developer setup | `README.md` |
| Cross-cutting rule every agent needs every turn (rare) | this module-root `AGENTS.md` |

**Read before editing (chain walk).** Before editing a file, read the nearest
`AGENTS.md` chain root→leaf so you know the file's recorded purpose, contracts,
and change history. Do not edit blind.

**Update after editing (closeout pass).** After changing a file, update its row
in the nearest directory `AGENTS.md`: find the file's row, update its purpose in
place; if absent, add it in path-alphabetical order. New directory → scaffold
its `AGENTS.md`. One row per file. The purpose carries a one-line summary, key
exported symbols, contracts/invariants, and `See change: <id>` history.

**Row style (caveman).** Short declarative fragments. Drop articles. Subject →
verb → object, present tense. One fact per row. Prefer concrete tokens (paths,
symbols, env vars) over prose. Keep identifiers verbatim.

**Size rule — split an over-large directory `AGENTS.md` file-based.** pi
auto-injects a directory `AGENTS.md` on every turn when cwd sits at/below it, so
an over-large directory `AGENTS.md` is not supported. Split it file-based: a row
exceeding the length threshold promotes to a per-file `<File>.AGENTS.md`
sidecar carrying that file's full detail (including every `See change:`). The
sidecar is pull-only — its name is not `AGENTS.md`, so pi never auto-injects it
— yet it stays search-indexed (`agents` doc_type). The directory `AGENTS.md`
keeps a one-line summary plus a `→ see `<File>.AGENTS.md`` pointer. Rows within
the threshold stay verbatim (lossless).

## Finding docs (READ discipline)

`kb_*` tools are faster and cheaper than raw search — they return a one-line
purpose + key exports per file, not raw bytes. **This fires on the ACTION, not
the intent** — before you `grep`/`rg` for a symbol, `cat`/read a file to learn
what it does, or chase an import, the kb call goes first. It fires **even
mid-task when you already know the file**; knowing the file does not exempt you.
When your reflex is the left column, run the right column instead:

| You're about to… | Do this FIRST instead |
|---|---|
| `grep -rn "SymbolName" src/` — find where a fn / type / const lives | `kb_search --doc-type agents "SymbolName"` — tree indexes key exports per file |
| `grep -rn "feature\|topic" src/` — how does X work / where's X handled | `kb_search "feature topic"` |
| `cat` / read a file just to learn its purpose before editing | `kb agents <path>` — one-line purpose + exports + change history |
| chase imports / callers across files | `kb_neighbors <path\|heading>` |
| read one doc section in full | `kb_get <path> <section>` |

**Fall-through (explicit):** if the kb call returns nothing relevant, `rg` /
source read is allowed — then add the missing directory `AGENTS.md` row per the
WRITE discipline. kb does NOT replace grep; it goes first.


## What Changes

Changes specific to `judo-tatami-jsl-tests` as part of the karaf45-jakarta-runtime feature.
See design.md and tasks.md for implementation details.
