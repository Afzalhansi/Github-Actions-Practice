# GitHub Actions Practice

A structured, hands-on learning repository for **GitHub Actions** and CI/CD pipeline design. Each topic is implemented as an isolated, runnable workflow, tested against real trigger scenarios, and documented below.

![01](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/01-hello-world.yml/badge.svg)
![02](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/02-triggers.yml/badge.svg)
![03](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/03-steps-checkout.yml/badge.svg)
![04](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/04-filters.yml/badge.svg)
![05](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/05-contexts.yml/badge.svg)
![06](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/06-conditionals.yml/badge.svg)
![07](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/07-env-vars.yml/badge.svg)
![08](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/08-secrets-vars.yml/badge.svg)
![09](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/09-outputs.yml/badge.svg)
![10](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/10-environments.yml/badge.svg)
![11](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/11-matrix.yml/badge.svg)
![12](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/12-dependencies.yml/badge.svg)
![13](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/13-caching.yml/badge.svg)
![14](https://github.com/Afzalhansi/Github-Actions-Practice/actions/workflows/14-artifacts.yml/badge.svg)

---

## Table of Contents

- [Overview](#overview)
- [Repository Structure](#repository-structure)
- [Workflow Catalog](#workflow-catalog)
- [Learning Roadmap](#learning-roadmap)
- [Getting Started](#getting-started)
- [Conventions](#conventions)
- [Key Takeaways](#key-takeaways)
- [Tech Stack](#tech-stack)
- [Author](#author)

---

## Overview

This repository documents a progressive path through GitHub Actions, from the anatomy of a workflow to production-style pipelines. It is designed around three principles:

- **One concept per workflow.** Each file isolates a single feature so its behaviour is easy to observe in the run logs.
- **Verified by execution.** Every workflow is triggered in multiple ways (push, pull request, manual dispatch, tags) and the results are checked against expected behaviour, including deliberate failures.
- **Applied to real use cases.** The later stages target practical pipelines: test automation (Selenium, Cucumber, TestNG), container builds, cloud deployment, and infrastructure as code.

---

## Repository Structure

```
.
├── .github/
│   └── workflows/
│       ├── 01-hello-world.yml
│       ├── 02-triggers.yml
│       ├── 03-steps-checkout.yml
│       ├── 04-filters.yml
│       ├── 05-contexts.yml
│       ├── 06-conditionals.yml
│       ├── 07-env-vars.yml
│       ├── 08-secrets-vars.yml
│       ├── 09-outputs.yml
│       ├── 10-environments.yml
│       ├── 11-matrix.yml
│       ├── 12-dependencies.yml
│       ├── 13-caching.yml
│       └── 14-artifacts.yml
├── src/                  # sample files used to test path filters
├── docs/                 # sample files used to test path filters
├── pom.xml               # minimal Maven project used by the caching workflow
└── README.md
```

---

## Workflow Catalog

| # | Workflow | Topic | Key concepts | Triggers |
|---|----------|-------|--------------|----------|
| 01 | `01-hello-world.yml` | Workflow anatomy | `name`, `on`, `jobs`, `runs-on`, `steps`; ephemeral runner | push, manual |
| 02 | `02-triggers.yml` | Event triggers | `push`, `pull_request`, `schedule` (cron, UTC), `workflow_dispatch` with typed inputs | push, pull request, schedule, manual |
| 03 | `03-steps-checkout.yml` | Steps and actions | `run` vs `uses`, `actions/checkout`, `actions/setup-java`, `with`, `working-directory` | push, manual |
| 04 | `04-filters.yml` | Workflow filters | `branches`, `tags`, `paths`; glob patterns; filter behaviour on tag pushes | push, pull request |
| 05 | `05-contexts.yml` | Contexts and expressions | `github`, `runner`, `env` contexts; `contains()`, `format()`, `startsWith()`, `toJSON()` | push, tags, manual |
| 06 | `06-conditionals.yml` | Conditional execution | `if:`, `success()`, `failure()`, `always()`; `&&`, `\|\|`, and grouping | push, manual |
| 07 | `07-env-vars.yml` | Environment variables | workflow, job, and step scope; precedence; `$GITHUB_ENV`; default variables; job isolation | push, manual |
| 08 | `08-secrets-vars.yml` | Secrets and variables | `secrets` vs `vars` contexts; log masking; passing secrets through `env:`; `GITHUB_TOKEN` and `permissions`; GitHub CLI authentication | push, manual |
| 09 | `09-outputs.yml` | Step and job outputs | step `id`, `$GITHUB_OUTPUT`, job `outputs:`, `needs` context; passing data between jobs | push, manual |
| 10 | `10-environments.yml` | Environments and approval gates | `environment:`, per-environment secrets and variables, required reviewers, promotion chain dev, staging, prod | push, manual |
| 11 | `11-matrix.yml` | Matrix strategy | `matrix`, `exclude`, `fail-fast`, `runs-on` from matrix values; multi-OS and multi-version jobs | push, manual |
| 12 | `12-dependencies.yml` | Job dependencies | `needs`, fan-out and fan-in, skipped downstream jobs, `needs.<job>.result`, `if: always()` for notification jobs | push, manual |
| 13 | `13-caching.yml` | Caching | `actions/cache`, `key`, `restore-keys`, `hashFiles()`, `cache-hit` output; exact hit vs prefix restore | push, manual |
| 14 | `14-artifacts.yml` | Artifacts | `upload-artifact`, `download-artifact`, unique names with `run_number`, `retention-days`, uploading reports after a failure | push, manual |

The scheduled run in workflow 02 uses `0 5 * * 1-5`, which is 05:00 UTC, or 09:00 in Dubai (UTC+4), Monday to Friday.

---

## Learning Roadmap

**Foundations**
- [x] Workflow anatomy
- [x] Triggers and events
- [x] Steps, actions, and checkout

**Control flow**
- [x] Workflow filters
- [x] Contexts and expressions
- [x] Conditionals
- [x] Environment variables

**Configuration and data**
- [x] Secrets and variables, `GITHUB_TOKEN`
- [x] Step and job outputs
- [x] Environments and approval gates

**Scaling and performance**
- [x] Matrix strategy
- [x] Job dependencies (`needs`)
- [x] Caching
- [x] Artifacts
- [ ] Concurrency, timeouts, `continue-on-error`

**Reuse and infrastructure**
- [ ] Reusable workflows
- [ ] Composite actions
- [ ] Service containers and container jobs
- [ ] Self-hosted runners

**Real-world pipelines**
- [ ] Selenium / Cucumber / TestNG test pipeline with report artifacts
- [ ] Docker image build and push
- [ ] AWS authentication with OIDC
- [ ] Terraform plan and apply pipeline
- [ ] End-to-end CI/CD to AWS

**Security and maintenance**
- [ ] Least-privilege `permissions`
- [ ] Pinning actions to commit SHAs
- [ ] Dependabot for action updates
- [ ] Debugging and re-running with debug logging

---

## Getting Started

### Prerequisites

- A GitHub account with access to this repository
- Git installed locally
- A code editor with YAML support (for example VS Code with the *GitHub Actions* and *YAML* extensions)

### Clone the repository

```bash
git clone https://github.com/Afzalhansi/Github-Actions-Practice.git
cd Github-Actions-Practice
```

### Configure secrets and variables (required for workflows 08 and 10)

In the repository, open **Settings, Secrets and variables, Actions** and create:

| Type | Name | Example value | Used by |
|------|------|---------------|---------|
| Repository secret | `MY_SECRET` | any dummy value | workflow 08 |
| Repository variable | `APP_ENV` | `practice` | workflow 08 |

Secrets and variables are separate stores. A value created in one is not visible through the other's context.

### Configure environments (required for workflow 10)

Open **Settings, Environments** and create `dev`, `staging`, and `prod`. In each one, add:

| Environment | Variable `DEPLOY_TARGET` | Secret `DEPLOY_KEY` | Protection rule |
|-------------|--------------------------|---------------------|-----------------|
| `dev` | `dev-server` | any dummy value | none |
| `staging` | `staging-server` | any dummy value | none |
| `prod` | `prod-server` | any dummy value | required reviewer (save the rule) |

A job that references an environment which does not exist causes GitHub to create it automatically **without any protection rules**, so create and configure them first.

### Run a workflow

1. Open the **Actions** tab of the repository.
2. Select a workflow from the sidebar.
3. Choose **Run workflow** for workflows that support manual dispatch, or push a change that matches the workflow's filters.
4. Open the run and inspect the logs for each step.

Several workflows use a `paths` filter that includes their own file, so editing a workflow and pushing is enough to trigger it.

---

## Conventions

- Workflow files are numbered by topic and named in kebab-case.
- Each workflow has a descriptive `name:` that matches its number, so runs are easy to identify in the Actions tab.
- Third-party actions are pinned to a major version (for example `actions/checkout@v4`) and reviewed when GitHub reports a deprecation warning in the run annotations.
- Values that appear inside shell scripts, including secrets, are passed through `env:` instead of being interpolated directly with `${{ }}`.
- Multi-word shell commands use `run: |` so that colons inside the command cannot break YAML parsing.
- Version numbers in matrices and action inputs are quoted (`'17'`) so YAML does not turn them into numbers.
- Commit messages are short, imperative, and describe the change (for example `Add caching workflow`).

---

## Key Takeaways

- Workflows must live in `.github/workflows/` and be valid YAML. A colon followed by a space inside an unquoted `run:` value breaks parsing, so multi-word commands use `run: |`.
- Every job runs on a fresh runner that starts empty. Use `actions/checkout` to obtain the repository contents.
- A `pull_request` run executes against a temporary merge ref (`refs/pull/<n>/merge`), not the source branch.
- `paths` filters are not evaluated for tag pushes, so a matching tag always triggers a run.
- Cron expressions are evaluated in UTC.
- String comparisons in `if:` conditions must match exactly. A single trailing space inside a quoted value silently prevents a match.
- Expressions in `${{ }}` are resolved by GitHub before the shell executes the script. Shell variables (`$VAR`) are resolved at run time.
- `failure()` and `always()` replace the default `success()` check, which is what makes cleanup, notification, and report-upload steps possible.
- Variables are scoped per job. Data moves between jobs only through explicit outputs, and files move through artifacts.
- Secrets and variables live in separate stores (`secrets.*` and `vars.*`). A missing value resolves to an empty string without an error, so a wrong location fails silently.
- Log masking matches the exact secret string only. A transformed copy of a secret is not masked, so secrets should never be printed.
- Step outputs require a step `id` and are written to `$GITHUB_OUTPUT`. A downstream job reads them through `needs.<job>.outputs.<name>` and must declare `needs`.
- Environments select secrets and variables per job and can pause a job for human approval. Referencing a non-existent environment silently creates one with no rules.
- A matrix creates one job per combination. `fail-fast` defaults to `true` and cancels the remaining combinations on the first failure, so test matrices usually set it to `false`.
- When an upstream job fails, downstream jobs that need it are skipped, not failed. A job with `if: always()` still runs, and `needs.<job>.result` reports `success`, `failure`, `cancelled`, or `skipped`.
- A cache hit on the exact key restores the cache and saves nothing new. A prefix match through `restore-keys` restores an older cache as a starting point, reports `cache-hit` as `false`, and saves a new cache under the new key.
- Artifacts are the way to keep files a run produced. Uploading them with `if: always()` preserves reports from failed runs, and names must be unique within a run.
- Actions are versioned software. Read deprecation warnings in the run annotations and move to the newer major version when one is published.
- When a condition or value misbehaves, a debug step that prints the actual values is the fastest diagnostic.

---

## Tech Stack

- GitHub Actions (YAML workflows, GitHub-hosted Ubuntu and Windows runners)
- GitHub CLI (`gh`) authenticated with the automatic `GITHUB_TOKEN`
- Java 17 (Eclipse Temurin) via `actions/setup-java`
- Maven with TestNG (dependency caching demo)
- Planned: Selenium, Cucumber, Docker, AWS, Terraform

---

## Author

**Abdul Basit Hansi**
QA Automation Engineer, building skills toward DevOps and SRE roles.

[LinkedIn](https://linkedin.com/in/abdulhansi) · [GitHub](https://github.com/Afzalhansi)