# Technical System Context: angular/angular

**Repository URL:** https://github.com/angular/angular
**Primary Language:** TypeScript
**Description:** Deliver web apps with confidence 🚀

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .agent/
  - rules/
  - skills/
  - workflows/
- .bazelrc
- .bazelversion
- .devcontainer/
  - README.md
  - recommended-Dockerfile
  - recommended-devcontainer.json
- .editorconfig
- .gemini/
  - commands/
  - config.yaml
  - settings.json
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - ISSUE_TEMPLATE.md
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - angular-robot.yml
  - workflows/
- .gitignore
- .gitmessage
- .husky/
  - commit-msg
  - pre-commit
  - prepare-commit-msg
- .mailmap
- .ng-dev/
  - caretaker.mjs
  - commit-message.mjs
  - config.mjs
  - dx-perf-workflows.yml
  - format.mjs
  - gitconfig
  - github.mjs
  - google-sync-config.json
  - pull-request.mjs
  - release.mjs
  - tsconfig.json
- .npmrc
- .nvmrc
- .pnpmfile.cjs
- .prettierignore
- .prettierrc
- .pullapprove.yml
- .vscode/
  - README.md
  - extensions.json
  - launch.json
  - recommended-settings.json
  - tasks.json
- AGENTS.md
- BUILD.bazel
- CHANGELOG.md
- CHANGELOG_ARCHIVE.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- LICENSE
- MODULE.bazel
- MODULE.bazel.lock
- README.md
- REPO.bazel
- SECURITY.md
- adev/
  - BUILD.bazel
  - README.md
  - angular.json
  - firebase.json
  - package.json
  - scripts/
  - shared-docs/
  - src/
  - tailwind.config.js
  - tsconfig.app.json
  - tsconfig.json
  - tsconfig.spec.json
  - tsconfig.worker.json
- context7.json
- contributing-docs/
  - auto-issue-locking.md
  - branches-and-versioning.md
  - building-and-testing-angular.md
  - building-with-bazel.md
  - caretaking.md
  - coding-standards.md
  - commit-message-guidelines.md
  - debugging-tips.md
  - dev_preview_and_experimental.md
  - documentation-authoring.md
  - feature-request-consideration.md
  - images/
  - public-api-surface.md
  - running-benchmarks.md
  - saved-issue-replies.md
  - spam.md
  - triage-and-labelling.md
  - using-fixup-commits.md
- dev-app/
  - BUILD.bazel
  - README.md
  - angular.json
  - package.json
  - public/
  - src/
  - tsconfig.app.json
  - tsconfig.json
  - tsconfig.spec.json
- devtools/
  - .gitignore
  - BUILD.bazel
  - README.md
  - cypress.json
  - cypress/
  - docs/
  - package.json
  - projects/
  - src/
  - tools/
  - tsconfig-test.json
  - tsconfig.json
  - tslint.json
- goldens/
  - BUILD.bazel
  - README.md
  - public-api/
  - vscode-extension/
- gulpfile.js
- integration/
  - .gitignore
  - BUILD.bazel
  - README.md
  - animations/
  - cli-hello-world-ivy-i18n/
  - cli-hello-world-lazy/
  - cli-hello-world/
  - cli-signal-inputs/
  - defer/
  - index.bzl
  - legacy-animations-async/
  - legacy-animations/
  - ng-add-localize/
  - ng-modules-importability/
  - ng_elements/
  - ng_update/
  - no_ts_linker/
  - nodenext_resolution/
  - package.json
  - platform-server-hydration/
  - platform-server-zoneless/
  - platform-server/
  - service-worker-schema/
  - standalone-bootstrap/
  - terser/
  - trusted-types/
  - typings_test_rxjs7/
  - typings_test_ts60/
- modules/
  - BUILD.bazel
  - benchmarks/
  - empty.ts
  - package.json
  - playground/
  - ssr-benchmarks/
  - tsconfig.json
  - types.d.ts
  - utilities/
- package.json
- packages.bzl
- packages/
  - BUILD.bazel
  - README.md
  - animations/
  - benchpress/
  - circular-deps-test.conf.cjs
  - common/
  - compiler-cli/
  - compiler/
  - core/
  - docs/
  - elements/
  - empty.ts
  - examples/
  - forms/
  - goog.d.ts
  - language-service/
  - license-banner.txt
  - localize/
  - misc/
  - package.json
  - platform-browser-dynamic/
  - platform-browser/
  - platform-server/
  - private/
  - router/
  - service-worker/
  - ssr/
  - system.d.ts
  - tsconfig-build.json
  - tsconfig-legacy-saucelabs.json
  - tsconfig-test.json
  - tsconfig.json
  - tsec-exemption.json
  - types.d.ts
  - upgrade/
  - zone.js/
- pnpm-lock.yaml
- pnpm-workspace.yaml
- renovate.json
- scripts/
  - benchmarks/
  - build/
  - ci/
  - compare-main-to-patch.js
  - diff-release-package.mts
  - test/
  - tsconfig.json
- skills/
  - dev-skills/
- third_party/
  - README.md
  - fonts.google.com/
- tools/
  - BUILD.bazel
  - bazel/
  - defaults.bzl
  - gulp-tasks/
  - jsconfig.json
  - manual_api_docs/
  - ng_benchmark.bzl
  - symbol-extractor/
  - testing/
  - tsconfig-test.json
  - tsconfig.json
  - tslint/
  - types.d.ts
- tsconfig-tslint.json
- tslint.json
- vscode-ng-language-service/
  - BUILD.bazel
  - CHANGELOG.md
  - DEVELOPER.md
  - README.md
  - angular.png
  - client/
  - common/
  - docs/
  - integration/
  - package.json
  - schemas/
  - server/
  - syntaxes/
  - tools/
  - tsconfig-test.json
  - tsconfig.json
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "angular-srcs",
  "version": "22.0.0-next.10",
  "private": true,
  "description": "Angular - a web framework for modern web apps",
  "homepage": "https://github.com/angular/angular",
  "bugs": "https://github.com/angular/angular/issues",
  "license": "MIT",
  "packageManager": "pnpm@10.33.2",
  "engines": {
    "npm": "Please use pnpm instead of NPM to install dependencies",
    "yarn": "Please use pnpm instead of Yarn to install dependencies",
    "pnpm": "10.33.2"
  },
  "repository": {
    "type": "git",
    "url": "https://github.com/angular/angular.git"
  },
  "scripts": {
    "prepare": "husky",
    "ng-dev": "ng-dev",
    "build": "node scripts/build/build-packages-dist.mts",
    "test": "bazelisk test",
    "test:ci": "bazelisk test -- //... -//integration/... -//adev/... -//vscode-ng-language-service/... -//devtools/... -//modules/ssr-benchmarks/...",
    "integration-tests:ci": "bazelisk test -- //integration/...",
    "test-tsec": "bazelisk test //... --build_tag_filters=tsec --test_tag_filters=tsec",
    "lint": "pnpm --silent tslint && pnpm --silent ng-dev format changed --check",
    "tslint": "tslint -c tslint.json --project tsconfig-tslint.json",
    "public-api:check": "node goldens/public-api/manage.js test",
    "public-api:update": "node goldens/public-api/manage.js accept",
    "symbol-extractor:check": "node tools/symbol-extractor/run_all_symbols_extractor_tests.js test",
    "symbol-extractor:update": "node tools/symbol-extractor/run_all_symbols_extractor_tests.js accept",
    "ts-circular-deps:check": "pnpm -s ng-dev ts-circular-deps check --config ./packages/circular-deps-test.conf.cjs",
    "check-tooling-setup": "tsc --project scripts/tsconfig.json",
    "devtools:devserver": "ibazel run //devtools/src:devserver",
    "devtools:test:e2e": "cypress run --project ./devtools/cypress",
    "devtools:e2e:open": "cypress open --project ./devtools/cypress",
    "devtools:build:chrome": "bazelisk build --//devtools/projects/shell-browser/src:flag_browser=chrome //devtools/projects/shell-browser/src:prodapp",
    "devtools:build:firefox": "bazelisk build --config snapshot-build-firefox --//devtools/projects/shell-browser/src:flag_browser=firefox //devtools/projects/shell-browser/src:prodapp",
    "devtools:build:chrome:debug": "pnpm run -s devtools:build:chrome --//devtools:debug",
    "devtools:build:chrome:release": "pnpm run -s devtools:build:chrome",
    "devtools:build:firefox:debug": "pnpm run -s devtools:build:firefox --//devtools:debug",
    "devtools:build:firefox:release": "pnpm run -s devtools:build:firefox --jobs 4",
    "devtools:test": "bazelisk test --//devtools/projects/shell-browser/src:flag_browser=chrome -- //devtools/...",
    "devtools:test:unit": "bazelisk test -- //devtools/...",
    "devtools:release": "node devtools/tools/release.mts",
    "adev": "[[ -n $CI ]] && echo 'Cannot run this pnpm script on CI' && exit 1 || ibazel run //adev:build.serve",
    "adev:build": "[[ -n $CI ]] && echo 'Cannot run this pnpm script on CI' && exit 1 || bazel build //adev:build",
    "dev": "pnpm --filter=dev-app dev",
    "dev:prod": "pnpm --filter=dev-app dev:prod",
    "dev:build": "pnpm --filter=dev-app dev:build",
    "benchmarks": "node scripts/benchmarks/index.mts",
    "diff-release-package": "node scripts/diff-release-package.mts",
    "zonejs:release": "pnpm --filter=zone.js release"
  },
  "// 1": "dependencies are used locally and by bazel",
  "dependencies": {
    "@angular-devkit/build-angular": "22.0.0-next.7",
    "@angular-devkit/core": "22.0.0-next.7",
    "@angular-devkit/schematics": "22.0.0-next.7",
    "@angular/animations": "workspace:*",
    "@angular/aria": "22.0.0-next.7",
    "@angular/benchpress": "workspace: *",
    "@angular/build": "22.0.0-next.7",
    "@angular/cdk": "22.0.0-next.7",
    "@angular/cli": "22.0.0-next.7",
    "@angular/common": "workspace:*",
    "@angular/compiler": "workspace:*",
    "@angular/compiler-cli": "workspace:*",
    "@angular/core": "workspace:*",
    "@angular/elements": "workspace:*",
    "@angular/forms": "workspace:*",
    "@angular/language-service": "workspace: *",
    "@angular/localize": "workspace: *",
    "@angular/material": "22.0.0-next.7",
    "@angular/platform-browser": "workspace:*",
    "@angular/platform-browser-dynamic": "workspace:*",
    "@angular/platform-server": "workspace:*",
    "@angular/router": "workspace:*",
    "@angular/service-worker": "workspace:*",
    "@angular/ssr": "22.0.0-next.7",
    "@angular/upgrade": "workspace: *",
    "@babel/cli": "7.28.6",
    "@babel/core": "7.29.0",
    "@babel/generator": "7.29.1",
    "@rollup/plugin-commonjs": "^29.0.0",
    "@rollup/plugin-node-resolve": "^16.0.0",
    "@schematics/angular": "22.0.0-next.7",
    "@types/angular": "^1.6.47",
    "@types/babel__core": "7.20.5",
    "@types/babel__generator": "7.27.0",
    "@types/chrome": "^0.1.0",
    "@types/dom-navigation": "^1.0.5",
    "@types/jasmine": "^6.0.0",
    "@types/jasminewd2": "^2.0.8",
    "@types/node": "^20.14.8",
    "@types/selenium-webdriver": "3.0.7",
    "@types/semver": "^7.3.4",
    "@types/yargs": "^17.0.3",
    "angular-1.5": "npm:angular@1.5",
    "angular-1.6": "npm:angular@1.6",
    "angular-1.7": "npm:angular@1.7",
    "angular-1.8": "npm:angular@1.8",
    "angular-mocks-1.5": "npm:angular-mocks@1.5",
    "angular-mocks-1.6": "npm:angular-mocks@1.6",
    "angular-mocks-1.7": "npm:angular-mocks@1.7",
    "angular-mocks-1.8": "npm:angular-mocks@1.8",
    "chalk": "^5.4.1",
    "diff": "^9.0.0",
    "domino": "https://github.com/angular/domino.git#928dffb9d9431b2cd2a73d7b940d1575f221e072",
    "esbuild": "0.28.0",
    "http-server": "^14.0.0",
    "jasmine": "6.2.0",
    "jasmine-core": "6.2.0",
    "jasmine-reporters": "^2.5.2",
    "karma": "~6.4.0",
    "karma-chrome-launcher": "^3.1.0",
    "karma-firefox-launcher": "^2.1.0",
    "karma-jasmine": "^5.0.0",
    "karma-sourcemap-loader": "^0.4.0",
    "magic-string": "^0.30.8",
    "protractor"
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Angular

We would love for you to contribute to Angular and help make it even better than it is today!
As a contributor, here are the guidelines we would like you to follow:

- [Code of Conduct](#coc)
- [Question or Problem?](#question)
- [Issues and Bugs](#issue)
- [Feature Requests](#feature)
- [Submission Guidelines](#submit)
- [Coding Rules](#rules)
- [Commit Message Guidelines](#commit)
- [Signing the CLA](#cla)

## <a name="coc"></a> Code of Conduct

Help us keep Angular open and inclusive.
Please read and follow our [Code of Conduct][coc].

## <a name="question"></a> Got a Question or Problem?

Do not open issues for general support questions as we want to keep GitHub issues for bug reports and feature requests.
Instead, we recommend using [Stack Overflow](https://stackoverflow.com/questions/tagged/angular) to ask support-related questions. When creating a new question on Stack Overflow, make sure to add the `angular` tag.

Stack Overflow is a much better place to ask questions since:

- there are thousands of people willing to help on Stack Overflow
- questions and answers stay available for public viewing so your question/answer might help someone else
- Stack Overflow's voting system assures that the best answers are prominently visible.

To save your and our time, we will systematically close all issues that are requests for general support and redirect people to Stack Overflow.

If you would like to chat about the question in real-time, you can reach out via [the Angular community Discord server][discord].

## <a name="issue"></a> Found a Bug?

If you find a bug in the source code, you can help us by [submitting an issue](#submit-issue) to our [GitHub Repository][github].
Even better, you can [submit a Pull Request](#submit-pr) with a fix.

## <a name="feature"></a> Missing a Feature?

You can _request_ a new feature by [submitting an issue](#submit-issue) to our GitHub Repository.
If you would like to _implement_ a new feature, please consider the size of the change in order to determine the right steps to proceed:

- For a **Major Feature**, first open an issue and outline your proposal so that it can be discussed.
  This process allows us to better coordinate our efforts, prevent duplication of work, and help you to craft the change so that it is successfully accepted into the project.

  **Note**: Adding a new topic to the documentation, or significantly re-writing a topic, counts as a major feature.

- **Small Features** can be crafted and directly [submitted as a Pull Request](#submit-pr).

## <a name="submit"></a> Submission Guidelines

### <a name="submit-issue"></a> Submitting an Issue

Before you submit an issue, please search the issue tracker. An issue for your problem might already exist and the discussion might inform you of workarounds readily available.

We want to fix all the issues as soon as possible, but before fixing a bug, we need to reproduce and confirm it.
In order to reproduce bugs, we require that you provide a minimal reproduction.
Having a minimal reproducible scenario gives us a wealth of important information without going back and forth to you with additional questions.

A minimal reproduction allows us to quickly confirm a bug (or point out a coding problem) as well as confirm that we are fixing the right problem.

We require a minimal reproduction to save maintainers' time and ultimately be able to fix more bugs.
Often, developers find coding problems themselves while preparing a minimal reproduction.
We understand that sometimes it might be hard to extract essential bits of code from a larger codebase, but we really need to isolate the problem before we can fix it.

Unfortunately, we are not able to investigate / fix bugs without a minimal reproduction, so if we don't hear back from you, we are going to close an issue that doesn't have enough info to be reproduced.

You can file new issues by selecting from our [new issue templates](https://github.com/angular/angular/issues/new/choose) and filling out the issue template.

### <a name="pr-quality"></a> Contribution Quality

We strongly value open source contribution and pull requests from community contributors. Please note that every pull request is reviewed and merged by an actual person on the team, which does take time and effort. That is time and effort that does take away from other valuable work. With that in mind we have a minimum set of expectations that are required of any community contribution pull request that is opened.

1. Search [GitHub](https://github.com/angular/angular/pulls) for an open or closed PR that relates to your submission.
   - You don't want to duplicate existing efforts.
2. Be sure that an issue or pull request clearly describes the problem you're fixing, or documents the design for the feature you'd like to add. Issues require a _minimal_ reproduction.

3. Discussing the design in an issue upfront helps to ensure that we're ready to accept your work. Pull requests are not the right place to do design work.
   - When in doubt, open an issue first before doing any sort of speculative implementation work

4. Ideally the PR should be tied to an issue, but this is not required

5. The change should improve code quality (i.e. addressing a TODO) or should impact / improve a feature

6. Micro optimizations will only be accepted if they are validated by an actual benchmark

7. Do not open pull requests that are addressing feature requests that are not labeled as "help wanted" as they usually need additional design work before we could accept pull requests

8. The change should be well tested

If your pull request does not meet these minimum expectations, we may close your PR. Also, if your PR introduces a breaking change, it's possible the level of churn this breaking change causes may block our ability to move forward with it. We may close your PR in that situation, as well. Otherwise, we're excited to see your contributions and enthusiasm for Angular!

### <a name="submit-pr"></a> Submitting a Pull Request (PR)

Before you submit your Pull Request (PR) consider the following guidelines:

1. Please sign our [Contributor License Agreement (CLA)](#cla) before sending PRs.
   We cannot accept code without a signed CLA.
   Make sure you author all contributed Git commits with email address associated with your CLA signature.

2. [Fork](https://docs.github.com/en/github/getting-started-with-github/fork-a-repo) the [angular/angular](https://github.com/angular/angular/fork) repo.

3. In your forked repository, make your changes in a new git branch:

   ```shell
   git checkout -b my-fix-branch main
   ```

4. Create your patch, **including appropriate test cases**.

5. Follow our [Coding Rules](#rules).

6. Run the full Angular test suite, as described in the [developer documentation][dev-doc], and ensure that all tests pass.

7. Commit your changes using a descriptive commit message that follows our [commit message conventions][commit-message-guidelines].
   Adherence to these conventions is necessary because release notes are automatically generated from these messages.

   ```shell
   git commit --all
   ```

   Note: the optional commit `--all` command line option will automatically "add" and "rm" edited files.

8. Push your branch to GitHub:

   ```shell
   git push origin my-fix-branch
   ```

9. In GitHub, send a pull request to `angular:main`.

### Reviewing a Pull Request

The Angular team reserves the right not to accept pull requests from community members who haven't been good citizens of the community. Such behavior includes not following the [Angular code of conduct](https://github.com/angular/code-of-conduct) and applies within or outside of Angular managed channels.

#### Addressing review feedback

If we ask for changes via code reviews then:

1. Make the required updates to the code.

2. Re-run the Angular test suites to ensure tests are still passing.

3. Create a fixup commit and push to your GitHub repository (this will update your Pull Request):

   ```shell
   git commit --all --fixup HEAD
   git push
   ```

   For more info on working with fixup commits see [here](./contributing-docs/using-fixup-commits.md).

That's it! Thank you for your contribution!

##### Updating the commit message

A reviewer might often suggest changes to a commit message (for example, to add more context for a change or adhere to our [commit message guidelines][commit-message-guidelines]).
In order to update the commit message of the last commit on your branch:

1. Check out your branch:

   ```shell
   git checkout my-fix-branch
   ```

2. Amend the last commit and modify the commit message:

   ```shell
   git commit --amend
   ```

3. Push to your GitHub repository:

   ```shell
   git push --force-with-lease
   ```

> NOTE:<br />
> If you need to update the commit message of an earlier commit, you can use `git rebase` in interactive mode.
> See the [git docs](https://git-scm.com/docs/git-rebase#_interactive_mode) for more details.

#### After your pull request is merged

After your pull request is merged, you can safely delete your branch and pull the changes from the main (upstream) repository:

- Delete the remote branch on GitHub either through the GitHub web UI or your local shell as follows:

  ```shell
  git push origin --delete my-fix-branch
  ```

- Check out the main branch:

  ```shell
  git checkout main -f
  ```

- Delete the local branch:

  ```shell
  git branch -D my-fix-branch
  ```

- Update your local `main` with the latest upstream version:

  ```shell
  git pull --ff upstream main
  ```

## <a name="rules"></a> Coding Rules

To ensure consistency throughout the source code, keep these rules in mind as you are working:

- All features or bug fixes **must be tested** by one or more specs (unit-tests).
- All public API methods **must be documented**.
- We follow [Google's TypeScript Style Guide][ts-style-guide], but wrap all code at **100 characters**.

  An automated formatter is available, see [building-and-testing-angular.md](./contributing-docs/building-and-testing-angular.md#formatting-your-source-code).

## <a name="commit"></a> Commit Message Guidelines

We have very precise rules over how our Git commit messages must be formatted:

```
<type>(<scope>): <short summary>
```

See [Commit Message Guidelines][commit-message-guidelines] for details.

## <a name="cla"></a> Signing the CLA

Please sign our Contributor License Agreement (CLA) before sending pull requests. For any code
changes to be accepted, the CLA must be signed. It's a quick process, we promise!

- For individuals, we have a [simple click-through form][individual-cla].
- For corporations, we'll need you to
  [print, sign and one of scan+email, fax or mail the form][corporate-cla].

If you have more than one GitHub account, or multiple email addresses associated with a single GitHub account, you must sign the CLA using the primary email address of the GitHub account used to author Git commits and send pull requests.

The following documents can help you sort out issues with GitHub accounts and multiple email addresses:

- https://help.github.com/articles/setting-your-commit-email-address-in-git/
- https://stackoverflow.com/questions/37245303/what-does-usera-committed-with-userb-13-days-ago-on-github-mean
- https://help.github.com/articles/about-commit-email-addresses/
- https://help.github.com/articles/blocking-command-line-pushes-that-expose-your-personal-email-address/

[coc]: https://github.com/angular/code-of-conduct/blob/main/CODE_OF_CONDUCT.md
[corporate-cla]: https://cla.developers.google.com/about/google-corporate
[dev-doc]: ./contributing-docs/building-and-testing-angular.md
[commit-message-guidelines]: ./contributing-docs/commit-message-guidelines.md
[github]: https://github.com/angular/angular
[discord]: https://discord.gg/angular
[individual-cla]: https://cla.developers.google.com/about/google-individual
[ts-style-guide]: https://google.github.io/styleguide/tsguide.html

```

### Source: `README.md`
```markdown
<h1 align="center">Angular - The modern web developer's platform</h1>

<p align="center">
  <img src="adev/src/assets/images/press-kit/angular_icon_gradient.gif" alt="angular-logo" width="120px" height="120px"/>
  <br>
  <em>Angular is a development platform for building mobile and desktop web applications
    <br> using TypeScript/JavaScript and other languages.</em>
  <br>
</p>

<p align="center">
  <a href="https://angular.dev/"><strong>angular.dev</strong></a>
  <br>
</p>

<p align="center">
  <a href="CONTRIBUTING.md">Contributing Guidelines</a>
  ·
  <a href="https://github.com/angular/angular/issues">Submit an Issue</a>
  ·
  <a href="https://blog.angular.dev/">Blog</a>
  <br>
  <br>
</p>

<p align="center">
  <a href="https://www.npmjs.com/@angular/core">
    <img src="https://img.shields.io/npm/v/@angular/core.svg?logo=npm&logoColor=fff&label=NPM+package&color=limegreen" alt="Angular on npm" />
  </a>
</p>

<hr>

## Documentation

Get started with Angular, learn the fundamentals and explore advanced topics on our documentation website.

- [Getting Started][quickstart]
- [Architecture][architecture]
- [Components and Templates][componentstemplates]
- [Forms][forms]
- [API][api]

### Advanced

- [Angular Elements][angularelements]
- [Server Side Rendering][ssr]
- [Schematics][schematics]
- [Lazy Loading][lazyloading]
- [Animations][animations]

### Local Development

To contribute to the Angular Docs, check out the [Angular.dev README](adev/README.md)

## Development Setup

### Prerequisites

- Install [Node.js] which includes [Node Package Manager][npm]

### Setting Up a Project

Install the Angular CLI globally:

```
npm install -g @angular/cli
```

Create a workspace:

```
ng new [PROJECT NAME]
```

Run the application:

```
cd [PROJECT NAME]
ng serve
```

Angular is cross-platform, fast, scalable, has incredible tooling, and is loved by millions.

## Quickstart

[Get started in 5 minutes][quickstart].

## Ecosystem

<p>
  <img src="/contributing-docs/images/angular-ecosystem-logos.png" alt="angular ecosystem logos" width="500px" height="auto">
</p>

- [Angular Command Line (CLI)][cli]
- [Angular Material][angularmaterial]

## Changelog

[Learn about the latest improvements][changelog].

## Upgrading

Check out our [upgrade guide](https://angular.dev/update-guide/) to find out the best way to upgrade your project.

## Contributing

### Contributing Guidelines

Read through our [contributing guidelines][contributing] to learn about our submission process, coding rules, and more.

### Want to Help?

Want to report a bug, contribute some code, or improve the documentation? Excellent! Read up on our guidelines for [contributing][contributing] and then check out one of our issues labeled as <kbd>[help wanted](https://github.com/angular/angular/labels/help%20wanted)</kbd> or <kbd>[good first issue](https://github.com/angular/angular/labels/good%20first%20issue)</kbd>.

### Code of Conduct

Help us keep Angular open and inclusive. Please read and follow our [Code of Conduct][codeofconduct].

## Community

Join the conversation and help the community.

- [X (formerly Twitter)][X (formerly Twitter)]
- [Bluesky][bluesky]
- [Discord][discord]
- [YouTube][youtube]
- [StackOverflow][stackoverflow]
- Find a Local [Meetup][meetup]

[![Love Angular badge](https://img.shields.io/badge/angular-love-blue?logo=angular&angular=love)](https://www.github.com/angular/angular)

**Love Angular? Give our repo a star :star: :arrow_up:.**

[contributing]: CONTRIBUTING.md
[quickstart]: https://angular.dev/tutorials/learn-angular
[changelog]: CHANGELOG.md
[ng]: https://angular.dev
[documentation]: https://angular.dev/overview
[angularmaterial]: https://material.angular.dev/
[cli]: https://angular.dev/tools/cli
[architecture]: https://angular.dev/essentials
[componentstemplates]: https://angular.dev/tutorials/learn-angular/1-components-in-angular
[forms]: https://angular.dev/tutorials/learn-angular/15-forms
[api]: https://angular.dev/api
[angularelements]: https://angular.dev/guide/elements
[ssr]: https://angular.dev/guide/ssr
[schematics]: https://angular.dev/tools/cli/schematics
[lazyloading]: https://angular.dev/guide/routing/define-routes#lazily-loaded-components
[node.js]: https://nodejs.org/
[npm]: https://www.npmjs.com/get-npm
[codeofconduct]: CODE_OF_CONDUCT.md
[X (formerly Twitter)]: https://www.x.com/angular
[bluesky]: https://bsky.app/profile/angular.dev
[discord]: https://discord.gg/angular
[stackoverflow]: https://stackoverflow.com/questions/tagged/angular
[youtube]: https://youtube.com/angular
[meetup]: https://www.meetup.com/find/?keywords=angular
[animations]: https://angular.dev/guide/animations

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
