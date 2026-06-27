# Technical System Context: apache/airflow

**Repository URL:** https://github.com/apache/airflow
**Primary Language:** Python
**Description:** Apache Airflow - A platform to programmatically author, schedule, and monitor workflows

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .asf.yaml
- .bash_completion
- .cherry_picker.toml
- .claude/
  - skills/
- .codespellignorelines
- .devcontainer/
  - devcontainer.json
  - mysql/
  - postgres/
- .dockerignore
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - SECURITY.md
  - actions/
  - boring-cyborg.yml
  - dependabot.yml
  - instructions/
  - mergeable.yml
  - skills/
  - workflows/
  - zizmor.yml
- .gitignore
- .gitpod.yml
- .hadolint.yaml
- .mailmap
- .markdownlint.yml
- .pre-commit-config.yaml
- .rat-excludes
- .readthedocs.yml
- AGENTS.md
- BREEZE.rst
- CLAUDE.md
- CODE_OF_CONDUCT.md
- COMMITTERS.rst
- CONTRIBUTING.rst
- Dockerfile
- Dockerfile.ci
- GOVERNANCE.md
- INSTALL
- INSTALLING.md
- INTHEWILD.md
- ISSUE_TRIAGE_PROCESS.rst
- LICENSE
- NOTICE
- PROVIDERS.rst
- README.md
- RELEASE_NOTES.rst
- airflow-core/
  - .gitignore
  - .pre-commit-config.yaml
  - 3rd-party-licenses/
  - LICENSE
  - NOTICE
  - README.md
  - docs/
  - hatch_build.py
  - newsfragments/
  - pyproject.toml
  - src/
  - tests/
- airflow-ctl-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - pyproject.toml
  - tests/
- airflow-ctl/
  - .gitignore
  - .pre-commit-config.yaml
  - LICENSE
  - NOTICE
  - README.md
  - RELEASE_NOTES.rst
  - docs/
  - pyproject.toml
  - src/
  - tests/
- airflow-e2e-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - docker/
  - pyproject.toml
  - scripts/
  - tests/
- chart/
  - .gitignore
  - .helmignore
  - .pre-commit-config.yaml
  - Chart.lock
  - Chart.yaml
  - INSTALL
  - LICENSE
  - NOTICE
  - README.md
  - RELEASE_NOTES.rst
  - charts/
  - dockerfiles/
  - docs/
  - files/
  - newsfragments/
  - pyproject.toml
  - reproducible_build.yaml
  - templates/
  - values.schema.json
  - values.yaml
  - values_schema.schema.json
- clients/
  - README.md
  - python/
- codecov.yml
- constraints/
  - README.md
- contributing-docs/
  - 01_roles_in_airflow_project.rst
  - 02_how_to_communicate.rst
  - 03_contributors_quick_start.rst
  - 03a_contributors_quick_start_beginners.rst
  - 04_how_to_contribute.rst
  - 05_pull_requests.rst
  - 06_development_environments.rst
  - 07_local_virtualenv.rst
  - 08_static_code_checks.rst
  - 09_testing.rst
  - 10_working_with_git.rst
  - 11_documentation_building.rst
  - 12_provider_distributions.rst
  - 13_airflow_dependencies_and_extras.rst
  - 14_metadata_database_updates.rst
  - 15_node_environment_setup.rst
  - 16_adding_api_endpoints.rst
  - 17_architecture_diagrams.rst
  - 18_contribution_workflow.rst
  - 19_execution_api_versioning.rst
  - 20_debugging_airflow_components.rst
  - 21_keycloak_client_settings.rst
  - 23_provider_hook_migration_to_yaml.rst
  - 24_proposing_best_practices_and_air_rules.rst
  - 25_maintainer_pr_triage.md
  - README.rst
  - images/
  - mprocs/
  - quick-start-ide/
  - testing/
- dev/
  - .gitignore
  - .pre-commit-config.yaml
  - AGENTS.md
  - AIRFLOW_ERROR_GUIDE.md
  - CHERRY_PICK_SUMMARY.txt.jinja2
  - ISSUE_TEMPLATE.md.jinja2
  - MANUALLY_BUILDING_IMAGES.md
  - MANUALLY_GENERATING_IMAGE_CACHE_AND_CONSTRAINTS.md
  - PROJECT_GUIDELINES.md
  - README.md
  - README_AIRFLOW3_DEV.md
  - README_HELM_CHART2_DEV.md
  - README_RELEASE_AIRFLOW.md
  - README_RELEASE_AIRFLOWCTL.md
  - README_RELEASE_HELM_CHART.md
  - README_RELEASE_MYPY.md
  - README_RELEASE_PROVIDERS.md
  - README_RELEASE_PYTHON_CLIENT.md
  - WHAT_GOES_INTO_THE_NEXT_RELEASE.md
  - airflow-github
  - airflow-license
  - airflow_perf/
  - assign_cherry_picked_prs_with_milestone.py
  - backport/
  - breeze/
  - chart/
  - get_devel_deps.sh
  - ide_setup/
  - images/
  - mypy/
  - prepare_bulk_issues.py
  - provider_db_inventory.py
  - prune_old_dirs.py
  - pyproject.toml
  - react-plugin-tools/
  - refresh_images.sh
  - registry/
  - remove_artifacts.sh
  - retag_docker_images.py
  - send_email.py
  - sign.sh
  - stats/
  - sync_fork.sh
  - system_tests/
  - templates/
  - update_github_branch_config.py
  - validate_version_added_fields_in_config.py
  - verify_release_calendar.py
- devel-common/
  - .gitignore
  - pyproject.toml
  - sphinx_design/
  - src/
  - tests/
- doap_airflow.rdf
- docker-context-files/
  - .README.md
- docker-stack-docs/
  - .gitignore
  - README.md
  - build-arg-ref.rst
  - build.rst
  - changelog.rst
  - conf.py
  - docker-examples/
  - docker-images-recipes/
  - entrypoint.rst
  - img/
  - index.rst
  - pyproject.toml
  - recipes.rst
- docker-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - pyproject.toml
  - tests/
- docs/
  - README.md
  - apache-airflow/
  - images/
  - spelling_wordlist.txt
  - start_doc_server.sh
- empty/
  - .gitignore
- generated/
  - .gitignore
  - PYPI_README.md
  - README.md
  - dep_tree.txt
  - dependency_depth.json
  - devel_deps.txt
  - provider_metadata.json
- go-sdk/
  - .mockery.yml
  - .pre-commit-config.yaml
  - Justfile
  - LICENSE
  - NOTICE
  - README.md
  - bin/
  - bundle/
  - cmd/
  - edge/
  - example/
  - go.mod
  - go.sum
  - internal/
  - pkg/
  - sdk/
- helm-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - pyproject.toml
  - tests/
- kubernetes-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - pyproject.toml
  - tests/
- manifests/
  - .gitignore
- performance/
  - .gitignore
  - README.md
  - pyproject.toml
  - src/
  - tests/
- prod_image_installed_providers.txt
- providers-summary-docs/
  - .gitignore
  - conf.py
  - core-extensions/
  - howto/
  - index.rst
  - installing-from-pypi.rst
  - installing-from-sources.rst
  - operators-and-hooks-ref/
  - packages-ref.rst
  - pyproject.toml
  - redirects.txt
  - uv.lock
- providers/
  - .gitignore
  - .last_release_date.txt
  - .pre-commit-config.yaml
  - ACCEPTING_PROVIDERS.rst
  - AGENTS.md
  - MANAGING_PROVIDERS_LIFECYCLE.rst
  - PROVIDER_GOVERNANCE.rst
  - PROVIDER_RELEASES.rst
  - SUSPENDING_AND_REMOVING_PROVIDERS.rst
  - THIRD_PARTY_PROVIDERS.rst
  - airbyte/
  - akeyless/
  - alibaba/
  - amazon/
  - apache/
  - apprise/
  - arangodb/
  - asana/
  - atlassian/
  - celery/
  - cloudant/
  - cncf/
  - cohere/
  - common/
  - databricks/
  - datadog/
  - dbt/
  - dingding/
  - discord/
  - docker/
  - edge3/
  - elasticsearch/
  - exasol/
  - fab/
  - facebook/
  - ftp/
  - git/
  - github/
  - google/
  - grpc/
  - hashicorp/
  - http/
  - imap/
  - influxdb/
  - informatica/
  - jdbc/
  - jenkins/
  - keycloak/
  - microsoft/
  - mongo/
  - mysql/
  - neo4j/
  - odbc/
  - openai/
  - openfaas/
  - openlineage/
  - opensearch/
  - opsgenie/
  - oracle/
  - pagerduty/
  - papermill/
  - pgvector/
  - pinecone/
  - postgres/
  - presto/
  - qdrant/
  - redis/
  - salesforce/
  - samba/
  - segment/
  - sendgrid/
  - sftp/
  - singularity/
  - slack/
  - smtp/
  - snowflake/
  - sqlite/
  - ssh/
  - standard/
  - tableau/
  - telegram/
  - teradata/
  - trino/
  - vertica/
  - vespa/
  - weaviate/
  - yandex/
  - ydb/
  - zendesk/
- pyproject.toml
- registry/
  - .eleventy.js
  - .gitignore
  - AGENTS.md
  - CLAUDE.md
  - README.md
  - package.json
  - pagefind.yml
  - pnpm-lock.yaml
  - pnpm-workspace.yaml
  - public/
  - scripts/
  - src/
- reproducible_build.yaml
- scripts/
  - .gitignore
  - .pre-commit-config.yaml
  - ci/
  - cov/
  - docker/
  - in_container/
  - pyproject.toml
  - systemd/
  - tests/
  - tools/
- shared/
  - README.md
  - configuration/
  - dagnode/
  - listeners/
  - logging/
  - module_loading/
  - observability/
  - plugins_manager/
  - providers_discovery/
  - secrets_backend/
  - secrets_masker/
  - serialization/
  - state/
  - template_rendering/
  - timezones/
- task-sdk-integration-tests/
  - .gitignore
  - .pre-commit-config.yaml
  - dags/
  - docker-compose-local.yaml
  - docker-compose.yaml
  - logs/
  - pyproject.toml
  - tests/
- task-sdk/
  - .gitignore
  - .pre-commit-config.yaml
  - LICENSE
  - NOTICE
  - README.md
  - dev/
  - docs/
  - pyproject.toml
  - src/
  - tests/
- uv.lock
- yamllint-config.yml
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
# Licensed to the Apache Software Foundation (ASF) under one
# or more contributor license agreements.  See the NOTICE file
# distributed with this work for additional information
# regarding copyright ownership.  The ASF licenses this file
# to you under the Apache License, Version 2.0 (the
# "License"); you may not use this file except in compliance
# with the License.  You may obtain a copy of the License at
#
#   http://www.apache.org/licenses/LICENSE-2.0
#
# Unless required by applicable law or agreed to in writing,
# software distributed under the License is distributed on an
# "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
# KIND, either express or implied.  See the License for the
# specific language governing permissions and limitations
# under the License.

[build-system]
requires = [
    "hatchling==1.29.0",
    "packaging==26.1",
    "pathspec==1.1.0",
    "pluggy==1.6.0",
    "tomli==2.4.1; python_version < '3.11'",
    "trove-classifiers==2026.1.14.14",
]
build-backend = "hatchling.build"

[project]
name = "apache-airflow"
description = "Programmatically author, schedule and monitor data pipelines"
readme = { file = "generated/PYPI_README.md", content-type = "text/markdown" }
license = "Apache-2.0"
license-files = ["LICENSE", "NOTICE"]
requires-python = ">=3.10,!=3.15"
authors = [
    { name = "Apache Software Foundation", email = "dev@airflow.apache.org" },
]
maintainers = [
    { name = "Apache Software Foundation", email="dev@airflow.apache.org" },
]
keywords = [ "airflow", "orchestration", "workflow", "dag", "pipelines", "automation", "data" ]
classifiers = [
    "Development Status :: 5 - Production/Stable",
    "Environment :: Console",
    "Environment :: Web Environment",
    "Framework :: Apache Airflow",
    "Intended Audience :: Developers",
    "Intended Audience :: System Administrators",
    "Programming Language :: Python :: 3.10",
    "Programming Language :: Python :: 3.11",
    "Programming Language :: Python :: 3.12",
    "Programming Language :: Python :: 3.13",
    "Programming Language :: Python :: 3.14",
    "Topic :: System :: Monitoring",
]

# Version is defined in src/airflow/__init__.py and it is automatically synchronized by prek
version = "3.3.0"

dependencies = [
    "apache-airflow-task-sdk<1.4.0,>=1.3.0",
    "apache-airflow-core==3.3.0",
]

packages = []

[project.scripts]
# Definition allowing direct execution via `uvx apache-airflow ...`
apache-airflow = "airflow.__main__:main"

[project.optional-dependencies]
# Automatically generated airflow optional dependencies (update_airflow_pyproject_toml.py)
"all-core" = [
    "apache-airflow-core[all]"
]
"async" = [
    "apache-airflow-core[async]"
]
"graphviz" = [
    "apache-airflow-core[graphviz]"
]
"gunicorn" = [
    "apache-airflow-core[gunicorn]"
]
"kerberos" = [
    "apache-airflow-core[kerberos]"
]
"memray" = [
    "apache-airflow-core[memray]"
]
"otel" = [
    "apache-airflow-core[otel]"
]
"statsd" = [
    "apache-airflow-core[statsd]"
]
"all-task-sdk" = [
    "apache-airflow-task-sdk[all]"
]
"airbyte" = [
    "apache-airflow-providers-airbyte>=5.0.0"
]
"akeyless" = [
    "apache-airflow-providers-akeyless>=0.1.0"
]
"alibaba" = [
    "apache-airflow-providers-alibaba>=3.0.0"
]
"amazon" = [
    "apache-airflow-providers-amazon>=9.0.0"
]
"apache.cassandra" = [
    "apache-airflow-providers-apache-cassandra>=3.7.0; python_version !=\"3.14\""
]
"apache.drill" = [
    "apache-airflow-providers-apache-drill>=2.8.1"
]
"apache.druid" = [
    "apache-airflow-providers-apache-druid>=3.12.0"
]
"apache.flink" = [
    "apache-airflow-providers-apache-flink>=1.6.0"
]
"apache.hdfs" = [
    "apache-airflow-providers-apache-hdfs>=4.6.0"
]
"apache.hive" = [
    "apache-airflow-providers-apache-hive>=8.2.1"
]
"apache.iceberg" = [
    "apache-airflow-providers-apache-iceberg>=1.2.0"
]
"apache.impala" = [
    "apache-airflow-providers-apache-impala>=1.5.2"
]
"apache.kafka" = [
    "apache-airflow-providers-apache-kafka>=1.6.1"
]
"apache.kylin" = [
    "apache-airflow-providers-apache-kylin>=3.8.0"
]
"apache.livy" = [
    "apache-airflow-providers-apache-livy>=3.9.2"
]
"apache.pig" = [
    "apache-airflow-providers-apache-pig>=4.6.0"
]
"apache.pinot" = [
    "apache-airflow-providers-apache-pinot>=4.5.1"
]
"apache.spark" = [
    "apache-airflow-providers-apache-spark>=4.11.1"
]
"apache.tinkerpop" = [
    "apache-airflow-providers-apache-tinkerpop>=1.0.0"
]
"apprise" = [
    "apache-airflow-providers-apprise>=1.4.1"
]
"arangodb" = [
    "apache-airflow-providers-arangodb>=2.7.0"
]
"asana" = [
    "apache-airflow-providers-asana>=2.7.0"
]
"atlassian.jira" = [
    "apache-airflow-providers-atlassian-jira>=2.7.1"
]
"celery" = [
    "apache-airflow-providers-celery>=3.8.3"
]
"cloudant" = [
    "apache-airflow-providers-cloudant>=4.0.1"
]
"cncf.kubernetes" = [
    "apache-airflow-providers-cncf-kubernetes>=9.0.0"
]
"cohere" = [
    "apache-airflow-providers-cohere>=1.4.0"
]
"common.ai" = [
    "apache-airflow-providers-common-ai>=0.1.0"
]
"common.compat" = [
    "apache-airflow-providers-common-compat>=1.2.1"
]
"common.io" = [
    "apache-airflow-providers-common-io>=1.4.2"
]
"common.messaging" = [
    "apache-airflow-providers-common-messaging>=2.0.0" # Set from MIN_VERSION_OVERRIDE in update_airflow_pyproject_toml.py
]
"common.sql" = [
    "apache-airflow-providers-common-sql>=1.18.0"
]
"databricks" = [
    "apache-airflow-providers-databricks>=6.11.0"
]
"datadog" = [
    "apache-airflow-providers-datadog>=3.8.0"
]
"dbt.cloud" = [
    "apache-airflow-providers-dbt-cloud>=3.11.0"
]
"dingding" = [
    "apache-airflow-providers-dingding>=3.7.0"
]
"discord" = [
    "apache-airflow-providers-discord>=3.9.0"
]
"docker" = [
    "apache-airflow-providers-docker>=3.14.1"
]
"edge3" = [
    "apache-airflow-providers-edge3>=1.0.0"
]
"elasticsearch" = [
    "apache-airflow-providers-elasticsearch>=6.5.0" # Set from MIN_VERSION_OVERRIDE in update_airflow_pyproject_toml.py
]
"exasol" = [
    "apache-airflow-providers-exa
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
<!--
 Licensed to the Apache Software Foundation (ASF) under one
 or more contributor license agreements.  See the NOTICE file
 distributed with this work for additional information
 regarding copyright ownership.  The ASF licenses this file
 to you under the Apache License, Version 2.0 (the
 "License"); you may not use this file except in compliance
 with the License.  You may obtain a copy of the License at

   http://www.apache.org/licenses/LICENSE-2.0

 Unless required by applicable law or agreed to in writing,
 software distributed under the License is distributed on an
 "AS IS" BASIS, WITHOUT WARRANTIES OR CONDITIONS OF ANY
 KIND, either express or implied.  See the License for the
 specific language governing permissions and limitations
 under the License.
-->

<!-- START Apache Airflow, please keep comment here to allow auto update of PyPI readme.md -->
# Apache Airflow

| Category   | Badges                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                                               |
|------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------|
| License    | [![License](https://img.shields.io/:license-Apache%202-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0.txt)                                                                                                                                                                                                                                                                                                                                                                                                                   |
| PyPI       | [![PyPI version](https://badge.fury.io/py/apache-airflow.svg)](https://badge.fury.io/py/apache-airflow) [![PyPI - Python Version](https://img.shields.io/pypi/pyversions/apache-airflow.svg)](https://pypi.org/project/apache-airflow/) [![PyPI - Downloads](https://img.shields.io/pypi/dm/apache-airflow)](https://pypi.org/project/apache-airflow/)                                                                                                                                                                               |
| Containers | [![Docker Pulls](https://img.shields.io/docker/pulls/apache/airflow.svg)](https://hub.docker.com/r/apache/airflow) [![Docker Stars](https://img.shields.io/docker/stars/apache/airflow.svg)](https://hub.docker.com/r/apache/airflow) [![Artifact HUB](https://img.shields.io/endpoint?url=https://artifacthub.io/badge/repository/apache-airflow)](https://artifacthub.io/packages/search?repo=apache-airflow)                                                                                                                      |
| Community  | [![Contributors](https://img.shields.io/github/contributors/apache/airflow)](https://github.com/apache/airflow/graphs/contributors) [![Slack Status](https://img.shields.io/badge/slack-join_chat-white.svg?logo=slack&style=social)](https://s.apache.org/airflow-slack) ![Commit Activity](https://img.shields.io/github/commit-activity/m/apache/airflow) [![LFX Health Score](https://insights.linuxfoundation.org/api/badge/health-score?project=apache-airflow)](https://insights.linuxfoundation.org/project/apache-airflow)  |
| Dev tools  | [![prek](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/j178/prek/master/docs/assets/badge-v0.json)](https://github.com/j178/prek)                                                                                                                                                                                                                                                                                                                                                                            |

| Version | Build Status                                                                                                                                                    |
|---------|-----------------------------------------------------------------------------------------------------------------------------------------------------------------|
| Main    | [![GitHub Build main](https://github.com/apache/airflow/actions/workflows/ci-amd-arm.yml/badge.svg)](https://github.com/apache/airflow/actions)                 |
| 3.x     | [![GitHub Build 3.2](https://github.com/apache/airflow/actions/workflows/ci-amd-arm.yml/badge.svg?branch=v3-2-test)](https://github.com/apache/airflow/actions) |
| 2.x     | [![GitHub Build 2.11](https://github.com/apache/airflow/actions/workflows/ci.yml/badge.svg?branch=v2-11-test)](https://github.com/apache/airflow/actions)       |



<picture width="500">
  <img
    src="https://github.com/apache/airflow/blob/19ebcac2395ef9a6b6ded3a2faa29dc960c1e635/docs/apache-airflow/img/logos/wordmark_1.png?raw=true"
    alt="Apache Airflow logo"
  />
</picture>

[Apache Airflow](https://airflow.apache.org/docs/apache-airflow/stable/) (or simply Airflow) is a platform to programmatically author, schedule, and monitor workflows.

When workflows are defined as code, they become more maintainable, versionable, testable, and collaborative.

Use Airflow to author workflows (Dags) that orchestrate tasks. The Airflow scheduler executes your tasks on an array of workers while following the specified dependencies. Rich command line utilities make performing complex surgeries on Dags a snap. The rich user interface makes it easy to visualize pipelines running in production, monitor progress, and troubleshoot issues when needed.

<!-- END Apache Airflow, please keep comment here to allow auto update of PyPI readme.md -->
<!-- START doctoc generated TOC please keep comment here to allow auto update -->
<!-- DON'T EDIT THIS SECTION, INSTEAD RE-RUN doctoc TO UPDATE -->
**Table of contents**

- [Project Focus](#project-focus)
- [Principles](#principles)
- [Requirements](#requirements)
- [Getting started](#getting-started)
- [Installing from PyPI](#installing-from-pypi)
- [Installation](#installation)
- [Official source code](#official-source-code)
- [Convenience packages](#convenience-packages)
- [User Interface](#user-interface)
- [Semantic versioning](#semantic-versioning)
- [Version Life Cycle](#version-life-cycle)
- [Support for Python and Kubernetes versions](#support-for-python-and-kubernetes-versions)
- [Base OS support for reference Airflow images](#base-os-support-for-reference-airflow-images)
- [Approach to dependencies of Airflow](#approach-to-dependencies-of-airflow)
- [Contributing](#contributing)
- [Voting Policy](#voting-policy)
- [Who uses Apache Airflow?](#who-uses-apache-airflow)
- [Who maintains Apache Airflow?](#who-maintains-apache-airflow)
- [What goes into the next release?](#what-goes-into-the-next-release)
- [Can I use the Apache Airflow logo in my presentation?](#can-i-use-the-apache-airflow-logo-in-my-presentation)
- [Links](#links)
- [Sponsors](#sponsors)

<!-- END doctoc generated TOC please keep comment here to allow auto update -->

## Project Focus

Airflow works best with workflows that are mostly static and slowly changing. When the Dag structure is similar from one run to the next, it clarifies the unit of work and continuity. Other similar projects include [Luigi](https://github.com/spotify/luigi), [Oozie](https://oozie.apache.org/) and [Azkaban](https://azkaban.github.io/).

Airflow is commonly used to process data, but has the opinion that tasks should ideally be idempotent (i.e., results of the task will be the same, and will not create duplicated data in a destination system), and should not pass large quantities of data from one task to the next (though tasks can pass metadata using Airflow's [XCom feature](https://airflow.apache.org/docs/apache-airflow/stable/concepts/xcoms.html)). For high-volume, data-intensive tasks, a best practice is to delegate to external services specializing in that type of work.

Airflow is not a streaming solution, but it is often used to process real-time data, pulling data off streams in batches.

## Principles

- **Dynamic**: Pipelines are defined in code, enabling dynamic dag generation and parameterization.
- **Extensible**: The Airflow framework includes a wide range of built-in operators and can be extended to fit your needs.
- **Flexible**: Airflow leverages the [**Jinja**](https://jinja.palletsprojects.com) templating engine, allowing rich customizations.

<!-- START Requirements, please keep comment here to allow auto update of PyPI readme.md -->
## Requirements

Apache Airflow is tested with:

|            | Main version (dev)                 | Stable version (3.2.0)              | Stable version (2.11.2)      |
|------------|------------------------------------|-------------------------------------|------------------------------|
| Python     | 3.10, 3.11, 3.12, 3.13, 3.14       | 3.10, 3.11, 3.12, 3.13, 3.14        | 3.10, 3.11, 3.12             |
| Platform   | AMD64/ARM64                        | AMD64/ARM64                         | AMD64/ARM64(\*)              |
| Kubernetes | 1.30, 1.31, 1.32, 1.33, 1.34, 1.35 | 1.30, 1.31, 1.32, 1.33, 1.34, 1.35  | 1.26, 1.27, 1.28, 1.29, 1.30 |
| PostgreSQL | 14, 15, 16, 17, 18                 | 14, 15, 16, 17, 18                  | 12, 13, 14, 15, 16           |
| MySQL      | 8.0, 8.4, Innovation               | 8.0, 8.4, Innovation                | 8.0, Innovation              |
| SQLite     | 3.15.0+                            | 3.15.0+                             | 3.15.0+                      |

\* Experimental

**Note**: MariaDB is not tested/recommended.

**Note**: SQLite is used in Airflow tests. Do not use it in production. We recommend
using the latest stable version of SQLite for local development.

**Note**: Airflow currently can be run on POSIX-compliant Operating Systems. For development, it is regularly
tested on fairly modern Linux Distros and recent versions of macOS.
On Windows you can run it via WSL2 (Windows Subsystem for Linux 2) or via Linux Containers.
The work to add Windows support is tracked via [#10388](https://github.com/apache/airflow/issues/10388), but
it is not a high priority. You should only use Linux-based distros as "Production" execution environment
as this is the only environment that is supported. The only distro that is used in our CI tests and that
is used in the [Community managed DockerHub image](https://hub.docker.com/p/apache/airflow) is
`Debian Bookworm`.

<!-- END Requirements, please keep comment here to allow auto update of PyPI readme.md -->
<!-- START Getting started, please keep comment here to allow auto update of PyPI readme.md -->
## Getting started

Visit the official Airflow website documentation (latest **stable** release) for help with
[installing Airflow](https://airflow.apache.org/docs/apache-airflow/stable/installation/),
[getting started](https://airflow.apache.org/docs/apache-airflow/stable/start.html), or walking
through a more complete [tutorial](https://airflow.apache.org/docs/apache-airflow/stable/tutorial/).

> Note: If you're looking for documentation for the main branch (latest development branch): you can find it on [s.apache.org/airflow-docs](https://s.apache.org/airflow-docs/).

For more information on Airflow Improvement Proposals (AIPs), visit
the [Airflow Wiki](https://cwiki.apache.org/confluence/display/AIRFLOW/Airflow+Improvement+Proposals).

Documentation for dependent projects like provider distributions, Docker image, Helm Chart, you'll find it in [the documentation index](https://airflow.apache.org/docs/).

<!-- END Getting started, please keep comment here to allow auto update of PyPI readme.md -->
<!-- START Installing from PyPI, please keep comment here to allow auto update of PyPI readme.md -->

## Installing from PyPI

We publish Apache Airflow as `apache-airflow` package in PyPI. Installing it however might be sometimes tricky
because Airflow is a bit of both a library and application. Libraries usually keep their dependencies open, and
applications usually pin them, but we should do neither and both simultaneously. We decided to keep
our dependencies as open as possible (in `pyproject.toml`) so users can install different versions of libraries
if needed. This means that `pip install apache-airflow` will not work from time to time or will
produce unusable Airflow installation.

To have repeatable installation, however, we keep a set of "known-to-be-working" constraint
files in the orphan `constraints-main` and `constraints-2-0` branches. We keep those "known-to-be-working"
constraints files separately per major/minor Python version.
You can use them as constraint files when installing Airflow from PyPI. Note that you have to specify
correct Airflow tag/version/branch and Python versions in the URL.

1. Installing just Airflow:

> Note: Only `pip` installation is currently officially supported.

While it is possible to install Airflow with tools like [Poetry](https://python-poetry.org) or
[pip-tools](https://pypi.org/project/pip-tools), they do not share the same workflow as
`pip` - especially when it comes to constraint vs. requirements management.
Installing via `Poetry` or `pip-tools` is not currently supported.

If you wish to install Airflow using those tools, you should use the constraint files and convert
them to the appropriate format and workflow that your tool requires.


```bash
pip install 'apache-airflow==3.2.0' \
 --constraint "https://raw.githubusercontent.com/apache/airflow/constraints-3.2.0/constraints-3.10.txt"
```

2. Installing with extras (i.e., postgres, google)

```bash
pip install 'apache-airflow[postgres,google]==3.2.0' \
 --constraint "https://raw.githubusercontent.com/apache/airflow/constraints-3.2.0/constraints-3.10.txt"
```

For information on installing provider distributions, check
[providers](http://airflow.apache.org/docs/apache-airflow-providers/index.html).

<!-- END Installing from PyPI, please keep comment here to allow auto update of PyPI readme.md -->

## Installation

For comprehensive instructions on setting up your local development environment and installing Apache Airflow, please refer to the [INSTALLING.md](INSTALLING.md
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
