# Technical System Context: chef/chef

**Repository URL:** https://github.com/chef/chef
**Primary Language:** Ruby
**Description:** Chef Infra, a powerful automation platform that transforms infrastructure into code automating how infrastructure is configured, deployed and managed across any environment, at any scale

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .bldr.toml
- .buildkite-platform.json
- .buildkite/
  - hooks/
  - validate-adhoc.rb
  - validate.adhoc.pipeline.sh
  - verify.pipeline.sh
- .dockerignore
- .editorconfig
- .expeditor/
  - build-docker-images.sh
  - build.docker.yml
  - build.habitat.aarch64.pipeline.yml
  - build.habitat.yml
  - config.yml
  - docker-build.pipeline.yml
  - docker-manifest-create.sh
  - gem_release.pipeline.yml
  - hab-export-pipeline.yml
  - habitat-test.pipeline.yml
  - macos_universal_package.pipeline.yml
  - promote-docker-images.sh
  - promote.habitat.aarch64.pipeline.yml
  - scripts/
  - update_bundler_dep.sh
  - update_dep.sh
  - update_dockerfile.sh
  - update_version.sh
  - verify.adhoc.pipeline.yml
  - verify.pipeline.yml
  - verify.release.pipeline.yml
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - copilot-instructions.md
  - dependabot.yml
  - labeler.yml
  - lock.yml
  - workflows/
- .gitignore
- .linelint.yml
- .mailmap
- .rubocop.yml
- .sugarjar.yaml
- .vscode/
  - extensions.json
  - mcp.json
  - settings.json
- .yardopts
- CHANGELOG.md
- CHEF_MVPS.md
- CLA_ARCHIVE.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- COPYRIGHT.md
- Dockerfile
- Gemfile
- Gemfile.lock
- LICENSE
- NOTICE
- README.md
- RELEASE_NOTES.md
- Rakefile
- VERSION
- chef-bin/
  - Gemfile
  - LICENSE
  - Rakefile
  - bin/
  - chef-bin.gemspec
  - lib/
- chef-config/
  - Gemfile
  - LICENSE
  - Rakefile
  - chef-config.gemspec
  - lib/
  - spec/
- chef-universal-mingw-ucrt.gemspec
- chef-utils/
  - .rspec
  - Gemfile
  - LICENSE
  - README.md
  - Rakefile
  - chef-utils.gemspec
  - lib/
  - spec/
- chef.gemspec
- cspell.json
- dangerfile.js
- distro/
  - templates/
- dobi.yaml
- docs/
  - dev/
- ext/
  - win32-eventlog/
- habitat/
  - aarch64-linux/
  - binstub_patch.bat
  - binstub_patch.rb
  - config/
  - default.toml
  - tests/
  - x86_64-linux/
  - x86_64-windows/
- kitchen-tests/
  - .chef/
  - Gemfile
  - Policyfile.rb
  - README.md
  - cookbooks/
  - data_bags/
  - files/
  - kitchen.azure.yml
  - kitchen.dokken.yml
  - kitchen.exec.macos.yml
  - kitchen.exec.windows.yml
  - kitchen.linux.ci.yml
  - kitchen.yml
  - test/
- lib/
  - chef.rb
  - chef/
- post-bundle-install.rb
- scripts/
  - cleanup_lint_roller.rb
- sonar-project.properties
- spec/
  - data/
  - functional/
  - integration/
  - rcov.opts
  - spec_helper.rb
  - stress/
  - support/
  - tiny_server.rb
  - unit/
- tasks/
  - bin/
  - dependencies.rb
  - docs.rb
  - rspec.rb
  - spellcheck.rb
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Chef Projects

We're glad you want to contribute to a Chef project! This document will help answer common questions you may have during your first contribution.

## Submitting Issues

Not every contribution comes in the form of code. Submitting, confirming, and triaging issues is an important task for any project. At Chef we use GitHub to track all project issues.

If you are familiar with Chef and know the component that is causing you a problem, you can file an issue in the corresponding GitHub project. All of our Open Source Software can be found in our [Chef GitHub organization](https://github.com/chef/). All projects include GitHub issue templates to help gather information needed for a thorough review.

We ask you not to submit security concerns via GitHub. For details on submitting potential security issues please see <https://www.chef.io/security/>

In addition to GitHub issues, we also utilize a feedback site that helps our product team track and rank feature requests. If you have a feature request, this is an excellent place to start <https://www.chef.io/feedback/>

## Contribution Process

We have a 3 step process for contributions:

1. Commit changes to a git branch, making sure to sign-off those changes for the [Developer Certificate of Origin](#developer-certification-of-origin-dco).
2. Create a GitHub Pull Request for your change, following the instructions in the pull request template.
3. Perform a [Code Review](#code-review-process) with the project maintainers on the pull request.

### Branching

When creating pull requests, you will need to push your branch to your own fork of the repo.

For internal teams:
* Prefix your initials such as `tp/branch-name` to help delineate at a glance who created the branch.
* Please include a ticket number for JIRA (e.g., `tp/infc-399-branch-short-desc`) if possible to help JIRA link back to the branch and subsequent PR.

### Pull Request Requirements

Chef Projects are built to last. We strive to ensure high quality throughout the experience. In order to ensure this, we require that all pull requests to Chef projects meet these specifications:

1. **Tests:** To ensure high quality code and protect against future regressions, we require all the code in Chef Projects to have at least unit test coverage. We use [RSpec](http://rspec.info/) for unit testing.
2. **Green CI Tests:** We use [Buildkite](https://buildkite.com/chef-oss) to test all pull requests. We require these test runs to succeed on every pull request before being merged.
3. **Rebase** `git rebase {target-branch}` prior to merging. :no_entry: Avoid pulling in the target branch, as mixing and matching with `rebase` can easily make a mess of the commit history :sob:... You will likely need to `git push -f {remote-branch}` after rebasing.

### Code Review Process

Code review takes place in GitHub pull requests. See [this article](https://help.github.com/articles/about-pull-requests/) if you're not familiar with GitHub Pull Requests.

Once you open a pull request, project maintainers will review your code and respond to your pull request with any feedback they might have. The process at this point is as follows:

1. Two or more members of the owners, approvers, or reviewers groups must approve your PR. See the [Chef Infra OSS Project](https://github.com/chef/chef-oss-practices/blob/main/projects/chef-infra.md) for a list of all members.
2. Your change will be merged into the project's `main` branch
3. Our Expeditor bot will automatically increment the version and update the project's changelog with your contribution. For projects that ship as a package, Expeditor will kick off a build which will publish the package to the project's `current` channel.

If you would like to learn about when your code will be available in a release of Chef, read more about [Chef Release Cycles](#release-cycles).

### Developer Certification of Origin (DCO)

Licensing is very important to open source projects. It helps ensure the software continues to be available under the terms that the author desired.

Chef uses [the Apache 2.0 license](https://github.com/chef/chef/blob/main/LICENSE) to strike a balance between open contribution and allowing you to use the software however you would like to.

The license tells you what rights you have that are provided by the copyright holder. It is important that the contributor fully understands what rights they are licensing and agrees to them. Sometimes the copyright holder isn't the contributor, such as when the contributor is doing work on behalf of a company.

To make a good faith effort to ensure these criteria are met, Chef requires the Developer Certificate of Origin (DCO) process to be followed.

The DCO is an attestation attached to every contribution made by every developer. In the commit message of the contribution, the developer simply adds a Signed-off-by statement and thereby agrees to the DCO, which you can find below or at <http://developercertificate.org/>.

```
Developer's Certificate of Origin 1.1

By making a contribution to this project, I certify that:

(a) The contribution was created in whole or in part by me and I
    have the right to submit it under the open source license
    indicated in the file; or

(b) The contribution is based upon previous work that, to the
    best of my knowledge, is covered under an appropriate open
    source license and I have the right under that license to
    submit that work with modifications, whether created in whole
    or in part by me, under the same open source license (unless
    I am permitted to submit under a different license), as
    Indicated in the file; or

(c) The contribution was provided directly to me by some other
    person who certified (a), (b) or (c) and I have not modified
    it.

(d) I understand and agree that this project and the contribution
    are public and that a record of the contribution (including
    all personal information I submit with it, including my
    sign-off) is maintained indefinitely and may be redistributed
    consistent with this project or the open source license(s)
    involved.
```

For more information on the change see the Chef Blog post [Introducing Developer Certificate of Origin](https://blog.chef.io/2016/09/19/introducing-developer-certificate-of-origin/)

#### DCO Sign-Off Methods

The DCO requires a sign-off message in the following format appear on each commit in the pull request:

```
Signed-off-by: Julia Child <julia.child@progress.com>
```

The DCO text can either be manually added to your commit body, or you can add either **-s** or **--signoff** to your usual git commit commands. If you are using the GitHub UI to make a change you can add the sign-off message directly to the commit message when creating the pull request. If you forget to add the sign-off you can also amend a previous commit with the sign-off by running **git commit --amend -s**. If you've pushed your changes to GitHub already you'll need to force push your branch after this with **git push -f**.

### Chef Obvious Fix Policy

Small contributions, such as fixing spelling errors, where the content is small enough to not be considered intellectual property, can be submitted without signing the contribution for the DCO.

As a rule of thumb, changes are obvious fixes if they do not introduce any new functionality or creative thinking. Assuming the change does not affect functionality, some common obvious fix examples include the following:

- Spelling / grammar fixes
- Typo correction, white space and formatting changes
- Comment clean up
- Bug fixes that change default return values or error codes stored in constants
- Adding logging messages or debugging output
- Changes to 'metadata' files like Gemfile, .gitignore, build scripts, etc.
- Moving source files from one directory or package to another

**Whenever you invoke the "obvious fix" rule, please say so in your commit message:**

```
------------------------------------------------------------------------
commit 370adb3f82d55d912b0cf9c1d1e99b132a8ed3b5
Author: Julia Child <juliachild@chef.io>
Date:   Wed Sep 18 11:44:40 2015 -0700

  Fix typo in the README.

  Obvious fix.

------------------------------------------------------------------------
```

### Gems

When making a PR, if you need to add or remove gems, it should be done using the `--conservative` flag:
```shell
gem install [gem_name] --conservative
gem update [gem_name] --conservative
```

If your PR includes such an update to `Gemfile.lock`, please include the output of your `gem update` or `gem install` command in the PR.

### Gem Maintenance

At a minimum, once a quarter the maintainers will run a full `bundle update` to update all gems within the limits defined by the `Gemfile`.
(This should be done preferably **after** minor release for testability)

At least once a year, we will also do a review of the limits in the `Gemfile`.

### Merging
1. Use `[Squash and Merge]` and edit down the commit history to a clear description of what the changes were with the "TL;DR" bits in the first 60 characters of the commit message. Update the PR title if necessary.
2. Add the changes to the [Pending Release Notes](https://github.com/chef/chef/wiki) for the appropriate release version.

## Release Cycles

Our primary shipping vehicle is operating system specific packages that includes all the requirements of Chef. The packages are built with our [Habitat](https://github.com/habitat-sh/habitat) packing project.

We also release our software as gems to [Rubygems](https://rubygems.org/) but we strongly recommend using Chef packages since they are the only combination of native libraries & gems required by Chef that we test thoroughly.

Our version numbering roughly follows [Semantic Versioning](http://semver.org/) standard. Our standard version numbers look like X.Y.Z which mean:

- X is a major release, which may not be fully compatible with prior major releases
- Y is a minor release, which adds both new features and bug fixes
- Z is a patch release, which adds just bug fixes

After shipping a release of Chef we bump the `Minor` version by one to start development of the next minor release. All merges to `main` trigger an increment of the `Patch` version, and a build through our internal testing pipeline. We do a `Minor` release approximately every month, which consist of shipping one of the already auto-incremented and tested `Patch` versions. For example after shipping 12.10.24, we incremented Chef to 12.11.0\. From there 18 commits where merged bringing the version to 12.11.18, which we shipped as an omnibus package. Starting with Chef 19, Chef Infra Client is distributed as a Habitat package.

Announcements of releases are made to the [chef mailing list](https://discourse.chef.io/c/chef-release) when they are available and are mirrored to the #announcements channel on the [Chef Community Slack](https://community-slack.chef.io/).

## Chef Community

Chef is made possible by a strong community of developers and system administrators. If you have any questions or if you would like to get involved in the Chef community you can check out:

- [Chef Mailing List](https://discourse.chef.io/)
- [Chef Community Slack](https://community-slack.chef.io/)

Also here are some additional pointers to some awesome Chef content:

- [Chef Docs](https://docs.chef.io/)
- [Learn Chef](https://learn.chef.io/)
- [Chef Software Inc. Website](https://www.chef.io/)
- [Chef Project Website](https://www.chef.sh/)

```

### Source: `README.md`
```markdown
# Chef Infra

[![Build Status](https://badge.buildkite.com/c82093430ceec7d27af05febb9dcafe3aa331fff9d74c0ab9d.svg?branch=main)](https://buildkite.com/chef-oss/chef-chef-main-verify)
[![lint](https://github.com/chef/chef/actions/workflows/lint.yml/badge.svg)](https://github.com/chef/chef/actions/workflows/lint.yml)
[![kitchen](https://github.com/chef/chef/actions/workflows/kitchen.yml/badge.svg)](https://github.com/chef/chef/actions/workflows/kitchen.yml)
[![unit_specs](https://github.com/chef/chef/actions/workflows/unit_specs.yml/badge.svg)](https://github.com/chef/chef/actions/workflows/unit_specs.yml)
[![func_spec](https://github.com/chef/chef/actions/workflows/func_spec.yml/badge.svg)](https://github.com/chef/chef/actions/workflows/func_spec.yml)
[![Gem Version](https://badge.fury.io/rb/chef.svg)](https://badge.fury.io/rb/chef)
[![](https://img.shields.io/badge/Release%20Policy-Cadence%20Release-brightgreen.svg)](https://github.com/chef/chef/blob/main/docs/dev/design_documents/client_release_cadence.md)
[![Dependabot Updates](https://github.com/chef/chef/actions/workflows/dependabot/dependabot-updates/badge.svg)](https://github.com/chef/chef/actions/workflows/dependabot/dependabot-updates)

**Umbrella Project**: [Chef Infra](https://github.com/chef/chef-oss-practices/blob/main/projects/chef-infra.md)

**Project State**: [Active](https://github.com/chef/chef-oss-practices/blob/main/repo-management/repo-states.md#active)

**Issues [Response Time Maximum](https://github.com/chef/chef-oss-practices/blob/main/repo-management/repo-states.md)**: 14 days

**Pull Request [Response Time Maximum](https://github.com/chef/chef-oss-practices/blob/main/repo-management/repo-states.md)**: 14 days

## Getting Started

Chef Infra is a configuration management tool designed to bring automation to your entire infrastructure.

### Want to try Chef Infra?

For Chef Infra usage, please refer to [Learn Chef](https://learn.chef.io/), our self-paced, entirely free learning platform. Learn Chef also includes module-based training for Chef Infra, as well as Chef Automate, Chef Habitat, and Chef InSpec.

Other useful resources for Chef Infra users:

- Documentation: <https://docs.chef.io/>
- Source: <https://github.com/chef/chef/tree/main>
- Tickets/Issues: <https://github.com/chef/chef/issues>
- Slack: [Chef Community Slack](https://community-slack.chef.io/)
- Mailing list/Forum: <https://discourse.chef.io>

## Reporting Issues

Issues can be reported by using [GitHub Issues](https://github.com/chef/chef/issues).

Note that this repository is primarily for reporting issues in the chef-client itself.  For reporting issues against other Chef projects, please look up the appropriate repository. If you're unsure where to submit an issue, please ask in the #chef-dev channel in [Chef Community Slack](https://community-slack.chef.io/).

## How We Build & Release Chef

For information on how a contribution goes from PR to released package, see [How Chef Infra Is Built](docs/dev/design_documents/how_chef_is_tested_and_built.md)

To learn more about our monthly feature releases and yearly major releases, see [Chef Infra Release and Support Schedule](./docs/dev/policy/release_and_support_schedule.md).

## Getting Involved

We'd love to have your help developing Chef Infra. See our [Contributing Document](./CONTRIBUTING.md) for more information on getting started.

### Community PR Reviews
Want to raise, review, and help merge a PR with the community and the engineering staff? Please see: [Community Pr Review](./docs/dev/how_to/community_pr_review_checklist.md)

## License

```
Licensed under the Apache License, Version 2.0 (the "License");
you may not use this file except in compliance with the License.
You may obtain a copy of the License at

    http://www.apache.org/licenses/LICENSE-2.0

Unless required by applicable law or agreed to in writing, software
distributed under the License is distributed on an "AS IS" BASIS,
WITHOUT WARRANTIES OR CONDITIONS OF ANY KIND, either express or implied.
See the License for the specific language governing permissions and
limitations under the License.
```

# Copyright
See [COPYRIGHT.md](./COPYRIGHT.md).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
