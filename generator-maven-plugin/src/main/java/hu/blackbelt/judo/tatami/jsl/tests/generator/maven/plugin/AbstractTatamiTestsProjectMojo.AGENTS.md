# `AbstractTatamiTestsProjectMojo.java`

Abstract base of both goals in `tatami-jsl-tests-generator-maven-plugin`. Owns
classloader surgery, `mvn:` URL resolution, and archive extraction; delegates the
actual generator invocation to its subclass.

## Mojo parameters

| Parameter | Property | Default | Note |
|---|---|---|---|
| `project` | `${project}` | — | readonly, required |
| `repoSystem` | `@Component` | — | aether `RepositorySystem` |
| `repoSession` | `${repositorySystemSession}` | — | readonly, required; its `getConfigProperties()` is fed to templates by the generate goal |
| `repositories` | `${project.remoteProjectRepositories}` | — | readonly, required |
| `pluginDescriptor` | `${plugin}` | — | private; source of plugin-realm URLs |
| `testModels` | `testModels` | — | **mandatory in practice** — blank/absent raises `MojoExecutionException("Please add testModels configuration")` |
| `destination` | `destination` | `${project.basedir}/target/tatami-jsl-tests-project` | used for BOTH `targetDirectoryResolver` and `actorTypeTargetDirectoryResolver`, so every actor writes into the same root |
| `actors` | `actors` | — | declared `List<String>`, **never read** by this class; setting it has no effect today |

## Exports

- `abstract performExecutionOnJslParameters(TatamiTestsModelGeneratorParameterBuilder)` —
  the single subclass hook. Called after the builder already carries `testModels`
  and both directory resolvers.
- `execute()` — final template method: sets the context classloader, loads test
  models, wires resolvers, calls the hook. `URISyntaxException` / `IOException` /
  anything else are rewrapped as `MojoExecutionException`.
- `addTestModels(builder)` — resolves `testModels` via `getArtifact` and parses
  with `TestModels.loadYamlURL`.
- `getArtifact(String url)` — `mvn:groupId:artifactId:…` (prefix stripped by fixed
  offset 4) or a plain filesystem path. A `!` in the URL splits off an in-archive
  entry path extracted through `getFileFromArchive`.
- `getResolvedTemplateDirectory(String url)` — same URL grammar but returns a
  directory: `.jar`/`.zip` artifacts are exploded via `extractArchive`, anything
  else is returned as-is. Leading `/` on the sub-path is stripped.
- `iterateArchive(File, Function<ArchiveTuplet, Boolean>)` — format dispatch is by
  **filename suffix only**: `.tgz`/`.tar.gz` → gzip+tar, `.zip`/`.jar` → zip,
  `.bz2`/`.tar.bzip2` → bzip2+tar. Any other suffix throws
  `IOException("Could not open: …")` regardless of real content. Returning `true`
  from the callback stops iteration early.
- `getFileFromArchive(File, String path)` — exact-name entry match, written to a
  `File.createTempFile("artifacthandler", …)`.
- `extractArchive(File, String path)` — prefix match, exploded into a fresh
  `Files.createTempDir()`.
- `getArtifactResult(String url)` — aether resolution; unresolvable coordinates
  become `MojoExecutionException`.
- inner `@AllArgsConstructor class ArchiveTuplet { ArchiveEntry; ArchiveInputStream; }`.

## Contracts a caller can violate

- `setContextClassLoader()` **replaces** the thread context classloader with a
  `URLClassLoader` over project compile classpath + plugin artifacts + plugin
  realm URLs, and never restores it. Subclasses and helper classes are loaded
  from that loader; anything cached across mojo executions in the same JVM sees
  the swapped loader.
- A missing `testModels` artifact file only logs a warning; `TestModels.loadYamlURL`
  then returns `null` and the generator NPEs later — the failure surfaces far from
  its cause.
- `getFileFromArchive` / `extractArchive` leak their temp files and temp dirs; they
  are never deleted.
- Streams in `iterateArchive` are closed in `finally` with exceptions swallowed.
- Both `getArtifact` and `getResolvedTemplateDirectory` build the
  `MojoExecutionException` message from `fileFromArchive`, which is still `null` on
  the decompression path — that error path throws `NullPointerException` instead of
  the intended message.
