# `docker/src/main/resources` — placeholder resource root of `tatami-jsl-tests-docker`

| File | Purpose |
|---|---|
| `gitkeep` | Single-byte (newline only) placeholder. Carries no configuration. Keeps `src/main/resources` present in git so `tatami-jsl-tests-docker` keeps a declared resource root while its real image payload arrives at `prepare-package` — `maven-dependency-plugin` unpacks `tatami-jsl-tests-karaf-offline` (zip) into `target/assembly` and copies the JMX exporter agent, then JIB builds from that. Name has no leading dot, so it is a tracked ordinary file, not a `.gitkeep` convention file: renaming it to `.gitkeep` changes nothing for maven but re-adding content here would ship into the image layer. |
