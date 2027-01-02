# AGENTS.md — `generator-template/src/main/resources/karaf-features/src/main/feature`

Karaf feature descriptor template. The POM in the parent directory filters it into `target/feature` at build time.

| File | Purpose |
| --- | --- |
| `feature.xml.hbs` | Karaf `features` descriptor. Repositories point to judo-platform karaf feature XMLs. Feature `tatami-jsl-tests-prototype` has `install="false"`. Per model, `tatami-jsl-tests-<name>` lists five `application` bundles plus one frontend bundle per actor. Feature `tatami-jsl-tests-all` lists every model feature. |
