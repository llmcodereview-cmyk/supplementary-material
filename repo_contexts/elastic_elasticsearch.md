# Technical System Context: elastic/elasticsearch

**Repository URL:** https://github.com/elastic/elasticsearch
**Primary Language:** Java
**Description:** Free and Open Source, Distributed, RESTful Search Engine

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .backportrc.json
- .buildkite/
  - .editorconfig
  - .gitignore
  - README.md
  - bun.lockb
  - check-es-serverless.yml
  - hooks/
  - package.json
  - packer_cache.sh
  - pipelines/
  - pull-requests.json
  - scripts/
  - tsconfig.json
  - update-es-serverless.yml
- .ci/
  - README.md
  - bwcVersions
  - dockerOnLinuxExclusions
  - init.gradle
  - java-versions-aarch64.properties
  - java-versions-fips.properties
  - java-versions.properties
  - matrix-runtime-javas-fips.yml
  - matrix-runtime-javas.yml
  - packer_cache.ps1
  - scripts/
  - snapshotBwcVersions
- .dir-locals.el
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - updatecli/
  - workflows/
- .gitignore
- .idea/
  - eclipseCodeFormatter.xml
  - externalDependencies.xml
  - inspectionProfiles/
  - runConfigurations/
  - scopes/
- AGENTS.md
- BUILDING.md
- CHANGELOG.md
- CLAUDE.md
- CONTRIBUTING.md
- LICENSE.txt
- NOTICE.txt
- README.asciidoc
- REST_API_COMPATIBILITY.md
- TESTING.asciidoc
- TRACING.md
- Vagrantfile
- benchmarks/
  - AGENTS.md
  - README.md
  - build.gradle
  - processor/
  - run.sh
  - src/
- branches.json
- build-conventions/
  - build.gradle
  - elastic.importorder
  - formatterConfig.xml
  - settings.gradle
  - src/
- build-tools-internal/
  - .gitignore
  - build.gradle
  - gradle/
  - performance/
  - settings.gradle
  - src/
  - version.properties
- build-tools/
  - build.gradle
  - reaper/
  - settings.gradle
  - src/
- build.gradle
- buildkite_pr_stats_esql.ndjson
- catalog-info.yaml
- client/
  - benchmark/
  - client-benchmark-noop-api-plugin/
  - rest/
  - sniffer/
  - test/
- dev-tools/
  - atomic_push.sh
  - delete_branch_jobs.sh
  - prepare_release_update_documentation.py
  - prometheus-local/
  - publish_zstd_binaries.sh
  - zstd.Dockerfile
- distribution/
  - archives/
  - build.gradle
  - bwc/
  - docker/
  - licenses/
  - packages/
  - src/
  - tools/
- docs/
  - README.md
  - Versions.asciidoc
  - build.gradle
  - changelog/
  - community-clients/
  - docset.yml
  - extend/
  - httpCa.p12
  - internal/
  - java-rest/
  - redirects.yml
  - reference/
  - release-notes/
  - src/
  - transport.p12
- gradle.properties
- gradle/
  - build.versions.toml
  - gradle-daemon-jvm.properties
  - verification-metadata.xml
  - wrapper/
- gradlew
- gradlew.bat
- libs/
  - arrow/
  - build.gradle
  - cli-terminal/
  - cli/
  - core/
  - dissect/
  - entitlement/
  - exponential-histogram/
  - geo/
  - gpu-codec/
  - grok/
  - h3/
  - log4j/
  - logging/
  - logstash-bridge/
  - lz4/
  - native/
  - parquet-rs/
  - plugin-analysis-api/
  - plugin-api/
  - plugin-scanner/
  - server-launcher-common/
  - simdvec/
  - ssl-config/
  - swisshash/
  - tdigest/
  - user-agent-api/
  - web-utils/
  - x-content/
- licenses/
  - AGPL-3.0+SSPL-1.0+ELASTIC-LICENSE-2.0.txt
  - APACHE-LICENSE-2.0.txt
  - ELASTIC-LICENSE-2.0.txt
- modules/
  - aggregations/
  - analysis-common/
  - apm/
  - build.gradle
  - data-streams/
  - dot-prefix-validation/
  - health-shards-availability/
  - ingest-attachment/
  - ingest-common/
  - ingest-geoip/
  - ingest-otel/
  - kibana/
  - lang-expression/
  - lang-mustache/
  - lang-painless/
  - legacy-geo/
  - mapper-extras/
  - parent-join/
  - percolator/
  - rank-eval/
  - reindex-management/
  - reindex/
  - repository-azure/
  - repository-gcs/
  - repository-s3/
  - repository-url/
  - rest-root/
  - runtime-fields-common/
  - streams/
  - systemd/
  - transport-netty4/
  - user-agent/
- muted-tests.yml
- plugins/
  - analysis-icu/
  - analysis-kuromoji/
  - analysis-nori/
  - analysis-phonetic/
  - analysis-smartcn/
  - analysis-stempel/
  - analysis-ukrainian/
  - build.gradle
  - discovery-azure-classic/
  - discovery-ec2/
  - discovery-gce/
  - examples/
  - mapper-annotated-text/
  - mapper-murmur3/
  - mapper-size/
  - repository-hdfs/
  - store-smb/
- qa/
  - build.gradle
  - ccs-common-rest/
  - ccs-rolling-upgrade-remote-cluster/
  - ccs-unavailable-clusters/
  - custom-rest-controller/
  - evil-tests/
  - full-cluster-restart/
  - logging-config/
  - logging-spi/
  - lucene-index-compatibility/
  - mixed-cluster/
  - multi-cluster-search/
  - multi-data-path/
  - no-bootstrap-tests/
  - packaging/
  - remote-clusters/
  - repository-multi-version/
  - restricted-loggers/
  - rolling-upgrade-legacy/
  - rolling-upgrade/
  - serverless-system-properties/
  - smoke-test-http/
  - smoke-test-ingest-disabled/
  - smoke-test-ingest-with-all-dependencies/
  - smoke-test-multinode/
  - smoke-test-plugins/
  - stable-api/
  - system-indices/
  - unconfigured-node-name/
  - vector/
  - verify-version-constants/
- renovate.json
- rest-api-spec/
  - .gitignore
  - README.markdown
  - build.gradle
  - keywords.json
  - src/
- server/
  - build.gradle
  - licenses/
  - src/
- settings.gradle
- test/
  - build.gradle
  - external-modules/
  - fixtures/
  - framework/
  - immutable-collections-patch/
  - logger-usage/
  - metadata-extractor/
  - test-clusters/
  - x-content/
  - yaml-rest-runner/
- updatecli-compose.yaml
- x-pack/
  - NOTICE.txt
  - README.md
  - build.gradle
  - dev-tools/
  - extras/
  - libs/
  - license-tools/
  - plugin/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `build.gradle`
```gradle
/*
 * Copyright Elasticsearch B.V. and/or licensed to Elasticsearch B.V. under one
 * or more contributor license agreements. Licensed under the "Elastic License
 * 2.0", the "GNU Affero General Public License v3.0 only", and the "Server Side
 * Public License v 1"; you may not use this file except in compliance with, at
 * your election, the "Elastic License 2.0", the "GNU Affero General Public
 * License v3.0 only", or the "Server Side Public License, v 1".
 */


import de.thetaphi.forbiddenapis.gradle.ForbiddenApisPlugin
import com.avast.gradle.dockercompose.tasks.ComposePull
import com.fasterxml.jackson.databind.JsonNode
import com.fasterxml.jackson.databind.ObjectMapper

import org.elasticsearch.gradle.DistributionDownloadPlugin
import org.elasticsearch.gradle.Version
import org.elasticsearch.gradle.VersionProperties
import org.elasticsearch.gradle.internal.BaseInternalPluginBuildPlugin
import org.elasticsearch.gradle.internal.ResolveAllDependencies
import org.elasticsearch.gradle.util.GradleUtils
import org.gradle.plugins.ide.eclipse.model.AccessRule
import org.elasticsearch.gradle.internal.testfixtures.DockerComposeThrottle

import groovy.xml.XmlParser;
import groovy.xml.XmlNodePrinter;
import java.nio.file.Files

import static java.nio.file.StandardCopyOption.REPLACE_EXISTING
import static org.elasticsearch.gradle.util.GradleUtils.maybeConfigure

buildscript {
  repositories {
    mavenCentral()
  }
}

plugins {
  id 'lifecycle-base'
  id 'elasticsearch.docker-support'
  id 'elasticsearch.internal-distribution-download'
  id 'elasticsearch.jdk-download'
  id 'elasticsearch.global-build-info'
  id 'elasticsearch.build-complete'
  id 'elasticsearch.build-scan'
  id 'elasticsearch.runtime-jdk-provision'
  id 'elasticsearch.ide'
  id 'elasticsearch.forbidden-dependencies'
  id 'elasticsearch.local-distribution'
  id 'elasticsearch.fips'
  id 'elasticsearch.internal-testclusters'
  id 'elasticsearch.run'
  id 'elasticsearch.run-ccs'
  id 'elasticsearch.repositories'
  id 'elasticsearch.release-tools'
  id 'elasticsearch.versions'
  id 'com.gradleup.nmcp.aggregation'
}

version = VersionProperties.elasticsearch

/**
 * Here we package and aggregation zip file containing all maven artifacts we want to
 * publish to maven central.
 * The aggregation is done by picking all projects that have the elasticsearch.publish plugin applied,
 * indicating the artifact is meant for beeing published to maven central.
 * */
nmcpAggregation {
  // this breaks project isolation but this is broken in elasticsearch build atm anyhow.
  publishAllProjectsProbablyBreakingProjectIsolation()
}

tasks.named('zipAggregation').configure {
  // put this in a place that works well with our DRA infrastructure
  archiveFileName.unset();
  archiveBaseName.set("elasticsearch-maven-aggregation")
  archiveVersion.set(VersionProperties.elasticsearch)
  destinationDirectory.set(layout.buildDirectory.dir("distributions"));

  dependsOn gradle.includedBuild('build-tools').task(':zipElasticPublication')
  from(zipTree("build-tools/build/nmcp/zip/publicationElastic.zip"))
}

/**
 * This is a convenient method for declaring test artifact dependencies provided by the internal
 * test artifact plugin. It replaces basically the longer dependency notation with explicit capability
 * declaration like this:
 *
 * testImplementation(project(xpackModule('repositories-metering-api'))) {
 *    capabilities {
 *         requireCapability("org.elasticsearch.gradle:repositories-metering-api-test-artifacts")
 *    }
 * }
 *
 * */
ext.testArtifact = { p, String name = "test" ->
  def projectDependency = p.dependencies.create(p)
  projectDependency.capabilities {
    requireCapabilities("${p.group}:${projectDependency.name}-${name}-artifacts")
  };
}

class StepExpansion {
  String templatePath
  List<Version> versions
  String variable
}

class ListExpansion {
  List<Version> versions
  String variable
}

// Filters out intermediate patch releases to reduce the load of CI testing
def filterIntermediatePatches = { List<Version> versions ->
  versions.groupBy { "${it.major}.${it.minor}" }.values().collect { it.max() }
}

tasks.register("updateCIBwcVersions") {
  def writeVersions = { File file, List<Version> versions ->
    file.text = ""
    file << "BWC_VERSION:\n"
    versions.each {
      file << "  - \"$it\"\n"
    }
  }

  def writeBuildkitePipeline = { String outputFilePath,
                                 String pipelineTemplatePath,
                                 List<ListExpansion> listExpansions,
                                 List<StepExpansion> stepExpansions = [] ->
    def outputFile = file(outputFilePath)
    def pipelineTemplate = file(pipelineTemplatePath)

    def pipeline = pipelineTemplate.text

    listExpansions.each { expansion ->
      def listString = "[" + expansion.versions.collect { "\"${it}\"" }.join(", ") + "]"
      pipeline = pipeline.replaceAll('\\$' + expansion.variable, listString)
    }

    stepExpansions.each { expansion ->
      def steps = ""
      expansion.versions.each {
        steps += "\n" + file(expansion.templatePath).text.replaceAll('\\$BWC_VERSION', it.toString())
      }
      pipeline = pipeline.replaceAll(' *\\$' + expansion.variable, steps)
    }

    outputFile.text = "# This file is auto-generated. See ${pipelineTemplatePath}\n" + pipeline
  }

  // Writes a Buildkite pipelime from a template, and replaces a variable with an array of versions
  // Useful for writing a list of versions in a matrix configuration
  def expandList = { String outputFilePath, String pipelineTemplatePath, String variable, List<Version> versions ->
    writeBuildkitePipeline(outputFilePath, pipelineTemplatePath, [new ListExpansion(versions: versions, variable: variable)])
  }

  // Writes a Buildkite pipeline from a template, and replaces $BWC_STEPS with a list of steps, one for each version
  // Useful when you need to configure more versions than are allowed in a matrix configuration
  def expandBwcSteps 
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
Contributing to Elasticsearch
=============================

Elasticsearch is a free and open project and we love to receive contributions from our community — you! There are many ways to contribute, from writing tutorials or blog posts, improving the documentation, submitting bug reports and feature requests or writing code which can be incorporated into Elasticsearch itself.

If you want to be rewarded for your contributions, sign up for the [Elastic Contributor Program](https://www.elastic.co/community/contributor). Each time you
make a valid contribution, you’ll earn points that increase your chances of winning prizes and being recognized as a top contributor.

Bug reports
-----------

If you think you have found a bug in Elasticsearch, first make sure that you are testing against the [latest version of Elasticsearch](https://www.elastic.co/downloads/elasticsearch) - your issue may already have been fixed. If not, search our [issues list](https://github.com/elastic/elasticsearch/issues) on GitHub in case a similar issue has already been opened.

It is very helpful if you can prepare a reproduction of the bug. In other words, provide a small test case which we can run to confirm your bug. It makes it easier to find the problem and to fix it. Test cases should be provided as `curl` commands which we can copy and paste into a terminal to run it locally, for example:

```sh
# delete the index
curl -XDELETE localhost:9200/test

# insert a document
curl -XPUT localhost:9200/test/test/1 -d '{
 "title": "test document"
}'

# this should return XXXX but instead returns YYY
curl ....
```

Provide as much information as you can. You may think that the problem lies with your query, when actually it depends on how your data is indexed. The easier it is for us to recreate your problem, the faster it is likely to be fixed.

Feature requests
----------------

If you find yourself wishing for a feature that doesn't exist in Elasticsearch, you are probably not alone. There are bound to be others out there with similar needs. Many of the features that Elasticsearch has today have been added because our users saw the need.
Open an issue on our [issues list](https://github.com/elastic/elasticsearch/issues) on GitHub which describes the feature you would like to see, why you need it, and how it should work.

Contributing code and documentation changes
-------------------------------------------

If you would like to contribute a new feature or a bug fix to Elasticsearch,
please discuss your idea first on the GitHub issue. If there is no GitHub issue
for your idea, please open one. It may be that somebody is already working on
it, or that there are particular complexities that you should know about before
starting the implementation. There are often a number of ways to fix a problem
and it is important to find the right approach before spending time on a PR
that cannot be merged.

We add the `help wanted` label to existing GitHub issues for which community
contributions are particularly welcome, and we use the `good first issue` label
to mark issues that we think will be suitable for new contributors.

We generally do not assign issues to contributors outside of Elastic, but
please check the discussion on the issue to see if anyone else is working on
the same topic. If there are other active contributors in the same area then it
is a good idea to reach out to them so you can work together on the issue. If
there hasn't been any discussion for a while then go ahead and start working on
the issue yourself.

The process for contributing to any of the [Elastic repositories](https://github.com/elastic/) is similar. Details for individual projects can be found below.

### Fork and clone the repository

You will need to fork the main Elasticsearch code or documentation repository and clone it to your local machine. See
[GitHub help page](https://help.github.com/articles/fork-a-repo) for help.

Further instructions for specific projects are given below.

### Tips for code changes
Following these tips prior to raising a pull request will speed up the review
cycle.

* Add appropriate unit tests (details on writing tests can be found in the
  [TESTING](TESTING.asciidoc) file)
* Add integration tests, if applicable
* Make sure the code you add follows the [formatting guidelines](#java-language-formatting-guidelines)
* Lines that are not part of your change should not be edited (e.g. don't format
  unchanged lines, don't reorder existing imports)
* Add the appropriate [license headers](#license-headers) to any new files
* For contributions involving the Elasticsearch build you can find details about the build setup in the
  [BUILDING](BUILDING.md) file

### Submitting your changes

Once your changes and tests are ready to submit for review:

1. Test your changes

    Run the test suite to make sure that nothing is broken. See the
[TESTING](TESTING.asciidoc) file for help running tests.

2. Sign the Contributor License Agreement

    Please make sure you have signed our [Contributor License Agreement](https://www.elastic.co/contributor-agreement/). We are not asking you to assign copyright to us, but to give us the right to distribute your code without restriction. We ask this of all contributors in order to assure our users of the origin and continuing existence of the code. You only need to sign the CLA once.

3. Rebase your changes

    Update your local repository with the most recent code from the main Elasticsearch repository, and rebase your branch on top of the latest main branch. We prefer your initial changes to be squashed into a single commit. Later, if we ask you to make changes, add them as separate commits.  This makes them easier to review.  As a final step before merging we will either ask you to squash all commits yourself or we'll do it for you.

4. Submit a pull request

    Push your local changes to your forked copy of the repository and [submit a pull request](https://help.github.com/articles/using-pull-requests). In the pull request, choose a title which sums up the changes that you have made, and in the body provide more details about what your changes do. Also mention the number of the issue where discussion has taken place, eg "Closes #123".

Then sit back and wait. There will probably be discussion about the pull request and, if any changes are needed, we would love to work with you to get your pull request merged into Elasticsearch. A yaml changelog entry will be automatically created, there is no need for external contributors to manually edit it, unless requested by the reviewer.

Please adhere to the general guideline that you should never force push
to a publicly shared branch. Once you have opened your pull request, you
should consider your branch publicly shared. Instead of force pushing
you can just add incremental commits; this is generally easier on your
reviewers. If you need to pick up changes from main, you can merge
main into your branch. A reviewer might ask you to rebase a
long-running pull request in which case force pushing is okay for that
request. Note that squashing at the end of the review process should
also not be done, that can be done when the pull request is [integrated
via GitHub](https://github.com/blog/2141-squash-your-commits).

Contributing to the Elasticsearch codebase
------------------------------------------

**Repository:** [https://github.com/elastic/elasticsearch](https://github.com/elastic/elasticsearch)

JDK 21 is required to build Elasticsearch. You must have a JDK 21 installation
with the environment variable `JAVA_HOME` referencing the path to Java home for
your JDK 21 installation.

Elasticsearch uses the Gradle wrapper for its build. You can execute Gradle
using the wrapper via the `gradlew` script on Unix systems or `gradlew.bat`
script on Windows in the root of the repository. The examples below show the
usage on Unix.

We support development in [IntelliJ IDEA] versions 2020.1 and onwards.

[Docker](https://docs.docker.com/install/) is required for building some Elasticsearch artifacts and executing certain test suites. You can run Elasticsearch without building all the artifacts with:

    ./gradlew :run

That'll spend a while building Elasticsearch and then it'll start Elasticsearch,
writing its log above Gradle's status message. We log a lot of stuff on startup,
specifically these lines tell you that Elasticsearch is ready:

    [2020-05-29T14:50:35,167][INFO ][o.e.h.AbstractHttpServerTransport] [runTask-0] publish_address {127.0.0.1:9200}, bound_addresses {[::1]:9200}, {127.0.0.1:9200}
    [2020-05-29T14:50:35,169][INFO ][o.e.n.Node               ] [runTask-0] started

But to be honest it's typically easier to wait until the console stops scrolling
and then run `curl` in another window like this:

    curl -u elastic:password localhost:9200

To send requests to this Elasticsearch instance, either use the built-in `elastic`
user and password as above or use the pre-configured `elastic-admin` user:

    curl -u elastic-admin:elastic-password localhost:9200

Security can also be disabled altogether:

    ./gradlew :run -Dtests.es.xpack.security.enabled=false

The definition of this Elasticsearch cluster can be found [here](build-tools-internal/src/main/groovy/elasticsearch.run.gradle).

### Importing the project into IntelliJ IDEA

The minimum IntelliJ IDEA version required to import the Elasticsearch project is 2020.1.
Elasticsearch builds using Java 21. When importing into IntelliJ you will need
to define an appropriate SDK. The convention is that **this SDK should be named
"21"** so that the project import will detect it automatically. For more details
on defining an SDK in IntelliJ please refer to [their documentation](https://www.jetbrains.com/help/idea/sdk.html#define-sdk).
SDK definitions are global, so you can add the JDK from any project, or after
project import. Importing with a missing JDK will still work, IntelliJ will
simply report a problem and will refuse to build until resolved.

You can import the Elasticsearch project into IntelliJ IDEA via:

 - Select **File > Open**
 - In the subsequent dialog navigate to the root `build.gradle` file
 - In the subsequent dialog select **Open as Project**

#### Checkstyle

IntelliJ should automatically configure checkstyle. It does so by running
`configureIdeCheckstyle` on import. That makes `.idea/checkstyle-idea.xml`
configuration file. IntelliJ points checkstyle at that.

Things like `./gradlew clean` or `git clean -xdf` can nuke the file. You can
regenerate it by running `./gradlew -Didea.active=true configureIdeCheckstyle`,
but generally shouldn't have to.

#### Formatting

Elasticsearch code is automatically formatted with [Spotless], backed by the
Eclipse formatter. You can do the same in IntelliJ with the
[Eclipse Code Formatter] so that you can apply the correct formatting directly in
your IDE.  The configuration for the plugin is held in
`.idea/eclipseCodeFormatter.xml` and should be automatically applied, but manual
instructions are below in case you need them.

   1. Open **Preferences > Other Settings > Eclipse Code Formatter**
   2. Click "Use the Eclipse Code Formatter"
   3. Under "Eclipse formatter config", select "Eclipse workspace/project
      folder or config file"
   4. Click "Browse", and navigate to the file `build-conventions/formatterConfig.xml`
   5. **IMPORTANT** - make sure "Optimize Imports" is **NOT** selected.
   6. Click "OK"
   7. Optional: If you like to format code changes on save automatically, open
      **Preferences > Tools > Actions on Save** and check "Reformat Code", making sure to
      configure Java files.

Alternative manual steps for IntelliJ.

   1. Open **File > Settings/Preferences > Code Style > Java**
   2. Gear icon > Import Scheme > Eclipse XML Profile
   3. Navigate to the file `build-conventions/formatterConfig.xml`
   4. Click "OK"

#### Options

When importing to IntelliJ, we offer a few options that can be used to
configure the behaviour of the import:

| Property                                   | Description                                                                                          | Values (* = default) |
|--------------------------------------------|------------------------------------------------------------------------------------------------------|----------------------|
| `org.elasticsearch.idea-configuration-cache` | Should IntelliJ enable the Gradle Configuration cache to speed up builds when generating run configs | *`true`, `false`         |
| `org.elasticsearch.idea-delegate-to-gradle`  | Should IntelliJ use Gradle for all generated run / test configs or prompt each time                  | `true`, *`false`         |

These options can be set anywhere on the Gradle config path including in `~/.gradle/gradle.properties`

### REST endpoint conventions

Elasticsearch typically uses singular nouns rather than plurals in URLs.
For example:

    /_ingest/pipeline
    /_ingest/pipeline/{id}

but not:

    /_ingest/pipelines
    /_ingest/pipelines/{id}

You may find counterexamples, but new endpoints should use the singular
form.

### Java language formatting guidelines

Java files in the Elasticsearch codebase are automatically formatted using
the [Spotless Gradle] plugin. All new projects are automatically formatted,
while existing projects are gradually being opted-in. The formatting check
is run automatically via the `precommit` task, but it can be run explicitly with:

    ./gradlew spotlessJavaCheck

It is usually more useful, and just as fast, to just reformat the project. You
can do this with:

    ./gradlew spotlessApply

These tasks can also be run for specific subprojects, e.g.

    ./gradlew server:spotlessJavaCheck

Please follow these formatting guidelines:

* Java indent is 4 spaces
* Line width is 140 characters
* Lines of code surrounded by `// tag::NAME` and `// end::NAME` comments are included
  in the documentation and should only be 76 characters wide not counting
  leading indentation. Such regions of code are not formatted automatically as
  it is not possible to change the line length rule of the formatter for
  part of a file. Please format such sections sympathetically with the rest
  of the code, while keeping lines to maximum length of 76 characters.
* Wildcard imports (`import foo.bar.baz.*`) are forbidden and will cause
  the build to fail.
* If *absolutely* necessary, you can disable formatting for regions of code
  with the `// tag::noformat` and `// end::noformat` directives, but
  only do this where the benefit clearly outweighs the decrease in formatting
  consistency.
* Note that Javadoc and block comments i.e. `/* ... */` are not formatted,
  but line comments i.e. `// ...` are.
* Negative boolean expressions should use the form `foo == false` instead of
  `!foo` where this improves readability. Conversely, you should not write e.g. `if (foo == true)`, but just `if (foo)`.

#### Editor / IDE support

In
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
