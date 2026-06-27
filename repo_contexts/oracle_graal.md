# Technical System Context: oracle/graal

**Repository URL:** https://github.com/oracle/graal
**Primary Language:** Java
**Description:** GraalVM compiles applications into native executables that start instantly, scale fast, and use fewer compute resources 🚀

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - assets/
  - dependabot.yml
  - pull_request_template.md
  - workflows/
- .gitignore
- .mx_vcs_root
- .pre-commit-config.yaml
- AGENTS.md
- CENSUS.md
- CODING_ASSISTANTS.md
- CONTRIBUTING.md
- LICENSE
- README.md
- SECURITY.md
- THIRD_PARTY_LICENSE.txt
- ci-branch-config.jsonnet
- ci.jsonnet
- ci/
  - README.md
  - ci_common/
  - common.jsonnet
  - repo-configuration.libsonnet
- ci_includes/
  - publish-javadoc.jsonnet
- common.json
- compiler/
  - AGENTS.md
  - CHANGELOG.md
  - LICENSE.md
  - OWNERS.toml
  - README.md
  - ci/
  - docs/
  - mx.compiler/
  - src/
- docs/
  - OWNERS.toml
  - Publications.md
  - README.md
  - ci/
  - getting-started/
  - graalvm-as-a-platform/
  - introduction.md
  - oracle-graalvm/
  - reference-manual/
  - security/
  - tools/
- espresso-compiler-stub/
  - mx.espresso-compiler-stub/
  - src/
- espresso-shared/
  - mx.espresso-shared/
  - src/
- espresso/
  - .gitignore
  - CHANGELOG.md
  - LICENSE
  - OWNERS.toml
  - README.md
  - benchmarks/
  - ci/
  - docs/
  - mx.espresso/
  - src/
- graal-common.json
- pyproject.toml
- regex/
  - CHANGELOG.md
  - LICENSE.md
  - README.md
  - ci/
  - docs/
  - mx.regex/
  - src/
- scripts/
  - pre-commit-canonicalizeprojects.sh
  - pre-commit-checkcopyrights.sh
  - pre-commit-checkoverlap.sh
  - pre-commit-checkstyle.sh
  - pre-commit-eclipseformat.sh
  - pre-commit-java-filelist.sh
  - pre-commit-lib.sh
  - pre-commit-pyformat.sh
  - pre-commit-pylint.sh
  - pre-commit-spotbugs.sh
  - pre-commit-verifymultireleaseprojects.sh
  - pre-commit-verifysourceinproject.sh
  - pre-commit-whole-suite.sh
- sdk/
  - .gitignore
  - 3rd_party_license_llvm-toolchain.txt
  - CHANGELOG.md
  - LICENSE.md
  - OWNERS.toml
  - README.md
  - ci/
  - llvm-patches/
  - mx.sdk/
  - src/
- substratevm/
  - AGENTS.md
  - CHANGELOG.md
  - LICENSE
  - OWNERS.toml
  - README.md
  - ci/
  - debug/
  - docs/
  - mx.substratevm/
  - schemas/
  - skills/
  - src/
- sulong/
  - .gitignore
  - CHANGELOG.md
  - Doxyfile
  - LICENSE
  - README.md
  - THIRD_PARTY_LICENSE.txt
  - benchmarks/
  - ci/
  - cmake/
  - docs/
  - include/
  - mx.sulong/
  - projects/
  - tests/
- tools/
  - CHANGELOG.md
  - LICENSE
  - OWNERS.toml
  - README.md
  - VISUALVM_LICENSE
  - ci/
  - docs/
  - mx.tools/
  - src/
- truffle/
  - AGENTS.md
  - CHANGELOG.md
  - CONTRIBUTING.md
  - LICENSE.md
  - OWNERS.toml
  - README.md
  - benchmarks/
  - ci/
  - docs/
  - external_repos/
  - mx.truffle/
  - pyproject.toml
  - src/
- visualizer/
  - C1Visualizer.md
  - C1Visualizer/
  - Filters.md
  - IdealGraphVisualizer/
  - LICENSE
  - Modules.md
  - Readme.md
  - ci/
  - doc/
  - mx.visualizer/
- vm/
  - .gitignore
  - GRAALVM-README.md
  - LICENSE_GRAALVM_CE
  - OWNERS.toml
  - README.md
  - THIRD_PARTY_LICENSE_CE.txt
  - benchmarks/
  - ce-release-artifacts.json
  - ci/
  - mx.vm/
  - tests/
- wasm/
  - AGENTS.md
  - CHANGELOG.md
  - LICENSE
  - OWNERS.toml
  - README.md
  - THIRD_PARTY_LICENSE.txt
  - benchmarks/
  - ci/
  - docs/
  - includes/
  - mx.wasm/
  - scripts/
  - src/
- web-image/
  - .gitignore
  - LICENSE
  - OWNERS.toml
  - README.md
  - ci/
  - docs/
  - mx.web-image/
  - pyproject.toml
  - src/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[tool.black]
line-length = 120
# Require black version 23 for formatting.
# Black's code style can change for major versions (beginning of the calendar
# year), to ensure a consistent code-style, the version is fixed to a major
# version.
required-version = '23'
# Disables the black formatter in this repository
# If individual suites want to enable the formatter, they can create a
# pyproject.toml with their own configuration in their suite folder
force-exclude = '.*'

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# For Contributors

GraalVM welcomes contributors to the core platform and projects that extend that platform.
There have been significant contributions from both industry and academia so far and we thank you for considering to contribute your changes!

## AI-Assisted Contributions

GraalVM accepts AI-assisted contributions. See [CODING_ASSISTANTS.md](CODING_ASSISTANTS.md) for the project policy on coding assistants, including contributor responsibility, optional attribution, and the applicability of the [Oracle Contributor Agreement](https://oca.opensource.oracle.com/) to all contributions, whether AI-assisted or not.

## How to Contribute

- Learn [how to become a GraalVM contributor](https://www.graalvm.org/community/contributors/).
- See [CODING_ASSISTANTS.md](CODING_ASSISTANTS.md) for the policy on AI-assisted contributions.
- See [instructions for building GraalVM from source](vm/README.md).
  - Check individual README.md and CONTRIBUTING.md files in the subprojects to learn how to build and import them into your IDE (for example, [the compiler README.md](compiler/README.md).)
- Use [GitHub Discussions](https://github.com/oracle/graal/discussions) for questions related to working with the sources or extending the GraalVM ecosystem by creating new languages, tools, or embeddings.

## Reporting Bugs, Feature Requests, and Questions

- Open a GitHub issue for reproducible bugs and concrete feature requests.
- Include the affected GraalVM version, platform details, reproduction steps, and a minimal example whenever possible.
- Use [GitHub Discussions](https://github.com/oracle/graal/discussions) or the [GraalVM Slack](https://www.graalvm.org/slack-invitation/) for questions, design discussion, or requests for guidance that are not yet actionable bug reports or feature requests.
- Do not report security vulnerabilities in public issue trackers. Follow the instructions in [SECURITY.md](SECURITY.md).

## Pull Requests

Pull requests should make it easy for reviewers to understand what changed, why it changed, and how it was validated. In particular, contributors are expected to:

- summarize the change and its motivation clearly
- link the relevant issue or other prior discussion when there is one
- describe the testing performed, or explicitly state that no testing was run
- update documentation and tests when the change affects user-visible behavior, supported workflows, or developer expectations
- ensure they have the right to contribute all submitted material, including code, tests, documentation, screenshots, and other supporting content

The [Oracle Contributor Agreement](https://oca.opensource.oracle.com/) applies to all contributions accepted into the project. Use of coding assistants does not change that requirement.

### Contributor Roles

There are different roles for contributors of the project. Find a list of current contributors in [CENSUS.md](CENSUS.md).

* Committer
  * Has signed the [Oracle Contributor Agreement](https://oca.opensource.oracle.com/), which is a prerequisite for contributing to the project
  * At least one pull request authored by the individual has been merged

* Code Owner
  * Source code directories contain an OWNERS.toml metadata file to define one or more Code Owners.
  * If there is no such file, the property of the parent directory is inherited.
  * A change to the source code must be approved by at least one of the Code Owners.
  * Large modifications should be discussed with the Technical Area Lead for architectural design before a pull request is created.

* Technical Area Lead
  * Code Owner with primary responsibility for architecture and design of a specific area
  * Has the ability to veto changes in his area on technical grounds

* Security Lead
  * Organizes the vulnerability group for sharing security patches
  * Reviews pull requests for aspects relevant for security
  * Primary point of contact in case of discussing a potential security vulnerability

* Developer Advocacy Lead
  * Manages interactions within the GraalVM Community
  * Runs the Advisory Board
  * Primary point of contact for enquiries related to the GraalVM community or community support

* Project Lead
  * Defines an overall technical direction
  * Mediates disputes over code ownership
  * Appoints the Security Lead, Developer Advocacy Lead, and Technical Area Leads
  * Appointed by Oracle

### Backports

For versions of GraalVM with ongoing community maintenance and backport support, a Lead Maintainer is chosen among the project contributors. That lead maintainer is responsible for managing the corresponding community backport repository. See [here](https://github.com/oracle/graal/issues/8935) an example of a call for a lead maintainer.

### Advisory Board

Apart from source code contributors to the project, there is also a role for advisory board members that discuss project matters and direction as well as drive awareness and adoption of GraalVM technology. Find a description of the advisory board and its current members [here](https://www.graalvm.org/community/advisory-board/).

### Security

Entities interested in sharing reports of vulnerabilities and collaborate on security fixes should contact the Security Lead.

```

### Source: `README.md`
```markdown
[![GraalVM](.github/assets/logo_320x64.svg)][website]

[![GraalVM downloads][badge-dl]][downloads] [![GraalVM docs][badge-docs]][docs] [![GraalVM on Slack][badge-slack]][slack] [![GraalVM Gate][badge-gate]][gate] [![License][badge-license]](#license) [![GraalVM on LinkedIn][badge-linkedin]][social-linkedin] [![GraalVM on X][badge-x]][social-x] [![GraalVM on Bluesky][badge-bluesky]][social-bluesky] [![GraalVM on Medium][badge-medium]][social-medium] [![GraalVM on YouTube][badge-yt]][social-youtube]

GraalVM compiles applications ahead of time into standalone binaries that start instantly, provide peak performance with no warmup, and use fewer resources.
You can use GraalVM just like any other Java Development Kit in your IDE.

The project website at [https://www.graalvm.org/][website] describes how to [get started][getting-started], how to [stay connected][community], and how to [contribute][contributors].

## Documentation

Please refer to the [GraalVM website for documentation][docs].
You can find most of the documentation sources in the [_docs/_](docs/) directory in the same hierarchy as displayed on the website.
Additional documentation including developer instructions for individual components can be found in corresponding _docs/_ sub-directories.
The documentation for the Truffle framework, for example, is in [_truffle/docs/_](truffle/docs/).
This also applies to languages, tools, and other components maintained in [related repositories](#related-repositories).
Instructions for building GraalVM from source are in [`vm/README.md`](vm/README.md).

## Get Support

* Open a [GitHub issue][issues] for reproducible bugs and concrete feature requests.
* Use [GitHub Discussions](https://github.com/oracle/graal/discussions) or join the [GraalVM Slack][slack] for questions, design discussion, and general community support.
* Read the [contribution guide](CONTRIBUTING.md) before opening a pull request.
* Report security vulnerabilities according to the [Reporting Vulnerabilities guide][reporting-vulnerabilities], not in public issues.

## Repository Structure

This source repository is the main repository for GraalVM and includes the following components:

Directory | Description
------------ | -------------
[`.github/`](.github/) | Configuration files for GitHub issues, workflows, ….
[`ci/`](ci/) | Configuration files for internal CI/CD infrastructure.
[`ci_includes/`](ci_includes/) | Configuration include files for internal CI/CD infrastructure.
[`compiler/`](compiler/) | [Graal compiler][reference-compiler], a modern, versatile compiler written in Java.
[`espresso-compiler-stub/`](espresso-compiler-stub/) | A dummy GraalJVMCICompiler implementation for Espresso.
[`espresso-shared/`](espresso-shared/) | Espresso shared code for runtime class loading.
[`espresso/`](espresso/) | [Espresso][java-on-truffle], a meta-circular Java bytecode interpreter for the GraalVM.
[`regex/`](regex/) | TRegex, a regular expression engine for other GraalVM languages.
[`sdk/`](sdk/) | [GraalVM SDK][graalvm-sdk], long-term supported APIs of GraalVM.
[`substratevm/`](substratevm/) | Framework for ahead-of-time (AOT) compilation with [Native Image][native-image].
[`sulong/`](sulong/) | [Sulong][reference-sulong], an engine for running LLVM bitcode on GraalVM.
[`tools/`](tools/) | Tools for Graal Languages implemented with the instrumentation framework.
[`truffle/`](truffle/) | [Language implementation framework][truffle] for creating languages and tools.
[`visualizer/`](visualizer/) | [Ideal Graph Visualizer (IGV)][igv], a tool for analyzing Graal compiler graphs.
[`vm/`](vm/) | Components for building GraalVM distributions.
[`wasm/`](wasm/) | [GraalWasm][reference-graalwasm], an engine for running WebAssembly programs on GraalVM.
[`web-image/`](web-image/) | [Web Image](web-image/), an experimental WebAssembly backend for Native Image.

## Related Repositories

GraalVM provides additional languages, tools, and other components developed in related repositories. These are:

Name         | Description
------------ | -------------
[GraalJS] | Implementation of JavaScript and Node.js.
[GraalPy] | Implementation of the Python language.
[graalvm-reachability-metadata] | Reachability metadata for open-source libraries.
[Native Build Tools][native-build-tools] | Build tool plugins for GraalVM Native Image.
[setup-graalvm] | GitHub Action for GraalVM.
[SimpleLanguage] | A simple example language built with the Truffle framework.
[SimpleTool] | A simple example tool built with the Truffle framework.

## Examples and Tutorials

Explore practical examples, deep-dive workshops, and language-specific demos for working with GraalVM.

Name         | Description
------------ | -------------
[GraalVM Demos][graalvm-demos] | Example applications highlighting GraalVM key features and best practices.
[GraalVM Workshops and Tutorials][graalvm-workshops] | Workshops and tutorials to help you learn and apply GraalVM tools and capabilities.
[Graal Languages - Demos and Guides][graal-languages-demos] | Demo applications and guides for GraalJS, GraalPy, GraalWasm, and other Graal Languages.

## License

GraalVM Community Edition is open source and distributed under [version 2 of the GNU General Public License with the “Classpath” Exception](LICENSE), which are the same terms as for Java. The licenses of the individual GraalVM components are generally derivative of the license of a particular language (see the table below).

Component(s) | License
------------ | -------------
[Espresso](espresso/LICENSE), [Ideal Graph Visualizer](visualizer/LICENSE), [Web Image](web-image/LICENSE) | GPL 2
[GraalVM Compiler](compiler/LICENSE.md), [SubstrateVM](substratevm/LICENSE), [Tools](tools/LICENSE), [VM](vm/LICENSE_GRAALVM_CE) | GPL 2 with Classpath Exception
[GraalVM SDK](sdk/LICENSE.md), [GraalWasm](wasm/LICENSE), [Truffle Framework](truffle/LICENSE.md), [TRegex](regex/LICENSE.md) | Universal Permissive License
[Sulong](sulong/LICENSE) | 3-clause BSD


[badge-bluesky]: https://img.shields.io/badge/-grey?logo=bluesky&logoColor=f5f5f5
[badge-dl]: https://img.shields.io/badge/download-latest-blue
[badge-docs]: https://img.shields.io/badge/docs-read-active
[badge-gate]: https://img.shields.io/github/actions/workflow/status/oracle/graal/main.yml
[badge-license]: https://img.shields.io/badge/license-GPLv2+CE-active
[badge-linkedin]: https://custom-icon-badges.demolab.com/badge/-555?logo=linkedin-white&logoColor=fff
[badge-medium]: https://img.shields.io/badge/-grey?logo=medium
[badge-slack]: https://img.shields.io/badge/Slack-join-active
[badge-x]: https://img.shields.io/badge/-grey?logo=X
[badge-yt]: https://img.shields.io/badge/-grey?logo=youtube
[community]: https://www.graalvm.org/community/
[contributors]: https://www.graalvm.org/community/contributors/
[docs]: https://www.graalvm.org/latest/docs/
[downloads]: https://www.graalvm.org/downloads/
[gate]: https://github.com/oracle/graal/actions/workflows/main.yml
[getting-started]: https://www.graalvm.org/latest/docs/getting-started/
[graal-languages-demos]: https://github.com/graalvm/graal-languages-demos/
[graaljs]: https://github.com/oracle/graaljs
[graalpy]: https://github.com/oracle/graalpython
[graalvm-demos]: https://github.com/graalvm/graalvm-demos
[graalvm-reachability-metadata]: https://github.com/oracle/graalvm-reachability-metadata
[graalvm-sdk]: https://www.graalvm.org/sdk/javadoc/
[graalvm-workshops]: https://github.com/graalvm/workshops
[igv]: https://www.graalvm.org/latest/tools/igv/
[issues]: https://github.com/oracle/graal/issues
[java-on-truffle]: https://www.graalvm.org/latest/reference-manual/java-on-truffle/
[native-build-tools]: https://github.com/graalvm/native-build-tools
[native-image]: https://www.graalvm.org/native-image/
[reference-compiler]: https://www.graalvm.org/latest/reference-manual/java/compiler/
[reference-graalwasm]: https://www.graalvm.org/latest/reference-manual/wasm/
[reference-sulong]: https://www.graalvm.org/latest/reference-manual/llvm/
[reporting-vulnerabilities]: https://www.oracle.com/corporate/security-practices/assurance/vulnerability/reporting.html
[setup-graalvm]: https://github.com/graalvm/setup-graalvm
[simplelanguage]: https://github.com/graalvm/simplelanguage
[simpletool]: https://github.com/graalvm/simpletool
[slack]: https://www.graalvm.org/slack-invitation/
[social-bluesky]: https://bsky.app/profile/graalvm.org
[social-linkedin]: https://www.linkedin.com/company/graalvm/
[social-medium]: https://medium.com/graalvm
[social-x]: https://x.com/graalvm
[social-youtube]: https://www.youtube.com/graalvm
[truffle]: https://www.graalvm.org/graalvm-as-a-platform/language-implementation-framework/
[website]: https://www.graalvm.org/

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
