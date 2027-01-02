# AGENTS.md — `generator-template/src/main/resources/github/workflows`

Handlebars templates of the GitHub Actions workflows of the generated project. Both files are rendered by the generator, not used as they are. `compatibility-java21.yml` of the repository is not generated: it loops over `models/*/`.

| File | Purpose |
| --- | --- |
| `build.yml.hbs` | GitHub Actions `Build project` workflow, JDK 25 in all jobs. Runs on push to `develop` and on pull requests; jobs skip `dependabot[bot]`. Per model, `{{# each model.models }}` emits job `build_model_<name>` that deploys with `-Psign-artifacts,release-judong`. Job `dist` builds karaf, creates tags, and creates a release when the ref is `develop` or the PR head branch starts with `develop`. |
| `playwright-e2e.yml.hbs` | GitHub Actions `Playwright E2E Tests` workflow, `workflow_dispatch` only, JDK 25. For each model with `playwrightTest`, runs `pnpm run test` per test actor. Hard-codes `APP_URL`. Step `setup Node 18` pins `node-version: 24.13.1`. Its `ossrh` server reads `JUDONG_NEXUS_*` secrets; build.yml gives `ossrh` the `SONATYPE_*` secrets. |
