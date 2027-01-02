# CI/CD Flow — Development Version and Branch Handling

This document describes the GitFlow-based branching strategy, version numbering policy, and GitHub Actions workflow orchestration used by the judo-tatami-jsl-tests project.

## Branching Strategy

The project follows [GitFlow](https://www.atlassian.com/git/tutorials/comparing-workflows/gitflow-workflow) with these branch types:

| Branch Pattern | Base | Purpose |
|---------------|------|---------|
| `develop` | — | Main development branch; contains latest sources of the active version |
| `feature/JNG-NNN_summary` | `develop` | New features for the next release |
| `release/X.Y-betaN` or `X_Y_betaN` | `develop` | Stabilization branches for upcoming releases |
| `bugfix/JNG-NNN_summary` | release branch | Bug fixes applied during release testing (before merge to master) |
| `support/JNG-NNN_summary` | release branch | Minor enhancements for a previous release |
| `hotfix/JNG-NNN_summary` | `master` | Emergency fixes applied to both master and release branches |
| `master` | — | Latest released sources |

```mermaid
gitGraph
    commit id: "initial"
    branch develop
    commit id: "dev-1"
    branch feature/JNG-1
    commit id: "feat-1a"
    commit id: "feat-1b"
    checkout develop
    merge feature/JNG-1 id: "merge-feat-1"
    branch feature/JNG-2
    commit id: "feat-2a"
    checkout develop
    merge feature/JNG-2 id: "merge-feat-2"
    branch release/1.0-beta1
    commit id: "rc-1"
    branch bugfix/JNG-3
    commit id: "fix-3"
    checkout release/1.0-beta1
    merge bugfix/JNG-3 id: "merge-fix-3"
    checkout develop
    merge release/1.0-beta1 id: "merge-release"
    checkout master
    merge release/1.0-beta1 id: "release-1.0"
```

## Version Numbering

Versions follow semantic versioning with these rules:

| Event | Version Change |
|-------|---------------|
| Start a `feature/` branch | No version change |
| Start a `release/` branch from `develop` | Increment 2nd number on `develop` |
| Start a `bugfix/` branch | No version change (fixes go to release branch before master merge) |
| Start a `support/` branch | Increment 3rd number |
| Start a `hotfix/` branch | Increment 3rd number |

On `develop` and `increment/*` branches, snapshot versions include metadata: `major.minor.qualifier.date_commitId_branchName`. On `master` and `release/*` branches, versions use plain `major.minor.qualifier`.

## GitHub Actions Workflows

The CI/CD system uses interconnected workflows that trigger each other through tags and branch events.

### Workflow Orchestration

```mermaid
flowchart TD
    subgraph Triggers
        Push["Push to develop"]
        PR["PR to develop/master/\nincrement/*/release/*"]
        Manual["Manual dispatch"]
        MasterPush["Push to master"]
        TagMerge["Tag: merge-pr/*"]
        TagRelease["Tag: create-release/*"]
    end

    subgraph Workflows
        Build["build.yml\n(Build & Deploy)"]
        Release["release.yml\n(Create Release PRs)"]
        MergePR["merge-pr-tagged.yml\n(Merge/Squash PR)"]
        CreateRelease["create-release-on-master.yml\n(GitHub Release)"]
        CreateReleaseTagged["create-release-tagged.yml\n(Tagged Release Notes)"]
        PlaywrightE2E["playwright-e2e.yml\n(E2E Tests)"]
        Deploy["deploy-to-tatami-tests.yml\n(Deploy to Test Server)"]
        BumpVersion["bump-version.yml\n(Version Increment)"]
    end

    Push --> Build
    PR --> Build
    Manual --> Release
    Manual --> PlaywrightE2E
    Manual --> Deploy
    Manual --> BumpVersion
    MasterPush --> CreateRelease
    TagMerge --> MergePR
    TagRelease --> CreateReleaseTagged

    Build -->|"on release/* branch"| TagMerge
    Build -->|"on develop"| CreateRelease
    MergePR -->|"major.minor.qual → master"| MasterPush
    MergePR -->|"other → develop"| Push
    Release -->|"PR to master"| PR
    Release -->|"PR to develop"| PR
```

### build.yml — Main Build Pipeline

This is the core workflow, triggered on pushes to `develop` and PRs to `develop`, `master`, `increment/*`, and `release/*`.

```mermaid
flowchart LR
    Start["Trigger:\npush/PR"] --> Version{"Branch\ntype?"}
    Version -->|"master, release/*"| StableVer["Version from pom.xml\n(without -SNAPSHOT)"]
    Version -->|"develop, increment/*"| SnapshotVer["major.minor.qual.\ndate_commitId_branch"]
    StableVer --> BuildDeploy["Build & Deploy\nto Nexus"]
    SnapshotVer --> BuildDeploy
    BuildDeploy --> Tag["Create git tag\nv<version>"]
    Tag --> CheckBranch{"Branch\ntype?"}
    CheckBranch -->|"increment/*, release/*"| MergeTag["Create tag:\nmerge-pr/<version>"]
    MergeTag --> TriggerMerge["Triggers:\nmerge-pr-tagged.yml"]
    CheckBranch -->|"develop"| Changelog["Build changelog"]
    Changelog --> GHRelease["Create GitHub\nprerelease"]
```

### release.yml — Release Process

Manually triggered with an optional version parameter (`auto` uses pom.xml version):

```mermaid
flowchart LR
    Start["Manual trigger\n(version: auto/X.Y.Z)"] --> CheckVer{"Version\n= 'auto'?"}
    CheckVer -->|"Yes"| FromPom["Read version\nfrom pom.xml"]
    CheckVer -->|"No"| UseGiven["Use given\nversion"]
    FromPom --> CalcNext["Next = release\nqualifier + 1"]
    UseGiven --> CalcNext
    CalcNext --> PRMaster["Create PR\nto master\n(release version)"]
    CalcNext --> PRDevelop["Create PR\nto develop\n(next version)"]
    PRMaster --> BuildTriggered1["Triggers build.yml"]
    PRDevelop --> BuildTriggered2["Triggers build.yml"]
```

### merge-pr-tagged.yml — PR Merge Automation

Triggered when a `merge-pr/*` tag is pushed (created by build.yml):

```mermaid
flowchart LR
    Start["Tag push:\nmerge-pr/*"] --> Extract["Extract version\nfrom tag"]
    Extract --> Check{"Version\nformat?"}
    Check -->|"major.minor.qualifier"| MergeMaster["Merge PR\nto master"]
    Check -->|"snapshot format"| SquashDevelop["Squash PR\nto develop"]
    MergeMaster --> TriggerRelease["Triggers:\ncreate-release-on-master.yml"]
    SquashDevelop --> TriggerBuild["Triggers:\nbuild.yml"]
    MergeMaster --> DeleteTag["Delete\nmerge-pr/* tag"]
    SquashDevelop --> DeleteTag
```

### Supporting Workflows

| Workflow | Trigger | Purpose |
|----------|---------|---------|
| `compatibility-java21.yml` | Push to `develop`, PRs (same as `build.yml`) + Manual | Runs `verify` for every model on JDK 21, never deploys |
| `playwright-e2e.yml` | Manual | Runs Playwright E2E tests for models with `playwrightTest: true` |
| `deploy-to-tatami-tests.yml` | Manual | Deploys a specific version to the test server, optionally runs E2E |
| `bump-version.yml` | Manual | Increments project version |
| `clean-up-tatami-tests.yml` | Daily cron (1 AM UTC) + Manual | Cleans up old test resources |
| `delete-old-draft-releases.yml` | Manual | Removes draft releases older than 30 days |
| `sync-labels.yml` | Manual | Syncs GitHub labels from `.github/labels.yml` |
| `import-tatami-tests-log.yml` | Manual | Imports test server logs |
| `jira-description-to-pr.yml` | PR opened/edited | Syncs JIRA ticket description to PR body |

## Development Rules

> **Important:** There is no commit without a ticket number. Every commit and PR must reference a JIRA ticket (`JNG-xxx`).

- All CI jobs run on the custom `judong` self-hosted runner
- JDK 25 (Zulu distribution) is used for all builds, the code is compiled with `--release 21`. Only `compatibility-java21.yml` runs on JDK 21
- Artifacts are signed with GPG and deployed to Judong Nexus or Sonatype OSSRH
- The `OSS_PAT` token is used for protected branch operations
