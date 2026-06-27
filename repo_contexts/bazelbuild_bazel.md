# Technical System Context: bazelbuild/bazel

**Repository URL:** https://github.com/bazelbuild/bazel
**Primary Language:** Java
**Description:** a fast, scalable, multi-language and extensible build system

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .bazelci/
  - build_bazel_binaries.yml
  - postsubmit.yml
  - presubmit.yml
- .bazelrc
- .bazelversion
- .devcontainer/
  - devcontainer.json
- .gemini/
  - config.yaml
  - styleguide.md
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - config/
  - dependabot.yml
  - labeler.yml
  - pull_request_template.md
  - scripts/
  - workflows/
- .gitignore
- AGENTS.md
- AUTHORS
- BUILD
- CHANGELOG.md
- CODEOWNERS
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- CONTRIBUTORS
- LICENSE
- MODULE.bazel
- MODULE.bazel.lock
- README.md
- SECURITY.md
- bazel_downloader.cfg
- combine_distfiles.py
- combine_distfiles_to_tar.sh
- compile.sh
- distdir.bzl
- docs/
  - BUILD.bazel
  - about/
  - advanced/
  - basics/
  - brand/
  - build/
  - community/
  - concepts/
  - configure/
  - contribute/
  - docs/
  - extending/
  - external/
  - help.mdx
  - images/
  - install/
  - logo/
  - migrate/
  - query/
  - reference/
  - release/
  - remote/
  - rules/
  - run/
  - start/
  - tutorials/
  - versions/
- examples/
  - BUILD
  - Readme.md
  - cpp/
  - gen/
  - go/
  - java-native/
  - java-starlark/
  - py/
  - py_native/
  - runfile.txt
  - shell/
  - windows/
- extensions.bzl
- maven_install.json
- oneversion_allowlist.csv
- oneversion_allowlist_for_tests.csv
- pyproject.toml
- repositories.bzl
- requirements.txt
- scripts/
  - BUILD
  - bash_completion_test.sh
  - bazel-complete-header.bash
  - bazel-complete-template.bash
  - bazel-dev.sh
  - bazel-lockfile-merge.jq
  - bazel_lockfile_merge_test.sh
  - bootstrap/
  - ci/
  - docs/
  - fish/
  - generate_bash_completion.sh
  - generate_fish_completion.py
  - ij.bazelproject
  - kokoro/
  - packages/
  - release/
  - testenv.sh
  - url-for-sheriff.sh
  - zsh_completion/
- site/
  - BUILD
  - command-line-reference-prefix.html
  - command-line-reference-suffix.html
  - en/
- src/
  - BUILD
  - BUILD.tools
  - CheckSunJnuEncoding.java
  - MODULE.tools
  - combine_derived_java_srcs.sh
  - conditions/
  - create_embedded_tools.py
  - create_embedded_tools_lib.py
  - create_java_tools_release.sh
  - embedded_tools.bzl
  - java_opt_binary.bzl
  - java_tools/
  - jdeps_modules.golden
  - main/
  - md5_darwin_freebsd.sh
  - md5_default.sh
  - md5_openbsd.sh
  - merge_zip_files.sh
  - minimize_jdk.sh
  - package-bazel.sh
  - read_manifest.cc
  - release_archive.bzl
  - rule_size_test.bzl
  - test/
  - tools/
  - upload_all_java_tools.sh
  - upload_java_tools.sh
  - write_manifest.cc
  - zip_builtins.sh
  - zip_files.sh
- third_party/
  - BUILD
  - allocation_instrumenter/
  - apple_support.patch
  - asm/
  - chicory/
  - def_parser/
  - googleapis.patch
  - googleapis/
  - grpc-java-12207.patch
  - grpc-java-12222.patch
  - grpc-java-addloads.patch
  - grpc-java.patch
  - grpc-java/
  - grpc/
  - ijar/
  - jarjar/
  - java/
  - pprof/
  - protobuf.patch
  - protobuf/
  - protoc-gen-validate.patch
  - py/
  - remoteapis/
  - rules_graalvm_bazel9_fixes.patch
  - rules_graalvm_fix.patch
  - rules_graalvm_load_fix.patch
  - rules_graalvm_unicode.patch
  - rules_jvm_external_6.5.patch
  - zstd-jni.patch
- tools/
  - BUILD
  - BUILD.tools
  - allowlists/
  - android/
  - aquery_differ/
  - bash/
  - build_defs.bzl
  - build_defs/
  - build_rules/
  - buildstamp/
  - compliance/
  - coverage/
  - cpp/
  - ctexplain/
  - def_parser/
  - defaults/
  - distributions/
  - fastutil.proguard
  - genrule/
  - intellij/
  - java/
  - jdk/
  - launcher/
  - objc/
  - osx/
  - proto/
  - python/
  - sh/
  - test/
  - upload_bazel_mirror.sh
  - whitelists/
  - zip/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `requirements.txt`
```txt
bazel-runfiles==0.24.0
# The following deps are only here because we need markdownify for the docs pipeline.
beautifulsoup4==4.14.3
certifi==2026.1.4
charset-normalizer==3.4.4
idna==3.11
markdownify==1.2.2
requests==2.33.0
six==1.17.0
soupsieve==2.8.3
typing_extensions==4.15.0
urllib3==2.6.3


```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Bazel

## Contributor License Agreement

Contributions to this project must be accompanied by a Contributor License
Agreement. You (or your employer) retain the copyright to your contribution,
this simply gives us permission to use and redistribute your contributions as
part of the project. Head over to <https://cla.developers.google.com/> to see
your current agreements on file or to sign a new one.

You generally only need to submit a CLA once, so if you've already submitted one
(even if it was for a different project), you probably don't need to do it
again.

## Patch Acceptance Process

Read how to [build Bazel from source](https://bazel.build/install/compile-source),
[contribute to Bazel](https://bazel.build/contributing.html),
the [acceptance process for your pull request](https://bazel.build/basics/patching.html),
and the lifecycle of a Bazel [issue](https://www.bazel.build/maintaining/maintainers-guide.html#lifecycle-issue)
and [pull request](https://www.bazel.build/maintaining/maintainers-guide.html#lifecycle-pull-request).

```

### Source: `README.md`
```markdown
# [Bazel](https://bazel.build)

*{Fast, Correct} - Choose two*

Build and test software of any size, quickly and reliably.

* **Speed up your builds and tests**:
  Bazel rebuilds only what is necessary.
  With advanced local and distributed caching, optimized dependency analysis and
  parallel execution, you get fast and incremental builds.

* **One tool, multiple languages**: Build and test Java, C++, Android, iOS, Go,
  and a wide variety of other language platforms. Bazel runs on Windows, macOS,
  and Linux.

* **Scalable**: Bazel helps you scale your organization, codebase, and
  continuous integration solution. It handles codebases of any size, in multiple
  repositories or a huge monorepo.

* **Extensible to your needs**: Easily add support for new languages and
  platforms with Bazel's familiar extension language. Share and re-use language
  rules written by the growing Bazel community.

## Getting Started

  * [Install Bazel](https://bazel.build/install)
  * [Get started with Bazel](https://bazel.build/start)
  * Follow our tutorials:
    - [Build C++](https://bazel.build/tutorials/cpp)
    - [Build Java](https://bazel.build/tutorials/java)
    - [Android](https://bazel.build/tutorials/android-app)
    - [iOS](https://github.com/bazelbuild/rules_apple/blob/master/doc/tutorials/ios-app.md)

## Documentation

  * [Bazel command line](https://bazel.build/docs/user-manual)
  * [Rule reference](https://bazel.build/reference/be/overview)
  * [Use the query command](https://bazel.build/reference/query)
  * [Extend Bazel](https://bazel.build/rules/concepts)
  * [Write tests](https://bazel.build/reference/test-encyclopedia)
  * [Roadmap](https://bazel.build/community/roadmaps)
  * [Who is using Bazel?](https://bazel.build/community/users)

## Reporting a Vulnerability

To report a security issue, please email security@bazel.build with a description
of the issue, the steps you took to create the issue, affected versions, and, if
known, mitigations for the issue. Our vulnerability management team will respond
within 3 working days of your email. If the issue is confirmed as a
vulnerability, we will open a Security Advisory. This project follows a 90 day
disclosure timeline.

## Contributing to Bazel

See [CONTRIBUTING.md](CONTRIBUTING.md)

[![Build status](https://badge.buildkite.com/1fd282f8ad98c3fb10758a821e5313576356709dd7d11e9618.svg?status=master)](https://buildkite.com/bazel/bazel-bazel)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
