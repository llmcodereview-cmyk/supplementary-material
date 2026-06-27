# Technical System Context: parcel-bundler/parcel

**Repository URL:** https://github.com/parcel-bundler/parcel
**Primary Language:** JavaScript
**Description:** The zero configuration build tool for the web. 📦🚀

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .cargo/
  - config.toml
- .devcontainer/
  - devcontainer.json
- .editorconfig
- .eslintignore
- .eslintrc.json
- .flowconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - workflows/
- .gitignore
- .husky/
  - .gitignore
  - pre-commit
- .mocharc.json
- .prettierignore
- .prettierrc
- .proxyrc.js
- .vscode/
  - extensions.json
  - launch.json
  - tasks.json
- .yarn/
  - releases/
- .yarnrc.yml
- CHANGELOG.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Cargo.lock
- Cargo.toml
- LICENSE
- README.md
- babel.config.json
- crates/
  - core/
  - dev-dep-resolver/
  - html/
  - macros/
  - node-bindings/
  - parcel-resolver/
- docs/
  - AdjacencyList.md
  - BundlerExamples.md
  - BundlerGraphs/
  - Continuous Integration/
  - DefaultBundler.md
  - Deferring.md
  - ManualBundling.md
  - Scopehoisting Packager.md
  - Scopehoisting Transformer.md
  - Scopehoisting.md
  - Symbol Propagation.md
  - swc Visitors.md
- flow-libs/
  - ansi-html.js.flow
  - babel-core.js.flow
  - babel-generator.js.flow
  - babel-parser.js.flow
  - babel-preset-env.js.flow
  - babel-template.js.flow
  - babel-traverse.js.flow
  - babel-types.js.flow
  - base-x.js.flow
  - browserslist.js.flow
  - chrome-trace-event.js.flow
  - cli-spinners.js.flow
  - command-exists.js.flow
  - commander.js.flow
  - cross-spawn.js.flow
  - cssnano.js.flow
  - deasync.js
  - dotenv-expand.js.flow
  - fast-glob.js.flow
  - fastest-levenshtein.js.flow
  - fb-watchman.js.flow
  - filesize.js.flow
  - get-port.js.flow
  - grapheme-breaker.js.flow
  - htmlnano.js.flow
  - ink.js.flow
  - inspector.js.flow
  - isbinaryfile.js.flow
  - json5.js.flow
  - less.js.flow
  - micromatch.js.flow
  - ncp.js.flow
  - node-ipc.js.flow
  - ora.js.flow
  - parcel-watcher.js.flow
  - perf_hooks.js.flow
  - pirates.js.flow
  - postcss.js.flow
  - posthtml-parser.js.flow
  - posthtml-render.js.flow
  - posthtml.js.flow
  - preact.js.flow
  - ps-node.js.flow
  - resolve.js.flow
  - serialize-to-js.js.flow
  - split2.js.flow
  - srcset.js.flow
  - strip-ansi.js.flow
  - stylus.js.flow
  - term-size.js.flow
  - terser.js.flow
  - vscode-jsonrpc.js.flow
  - vscode-languageserver.js.flow
  - worker_threads.js.flow
  - ws.js.flow
- flow-typed/
  - npm/
- gulpfile.js
- lerna.json
- package.json
- packages/
  - bundlers/
  - compressors/
  - configs/
  - core/
  - dev/
  - examples/
  - namers/
  - optimizers/
  - packagers/
  - reporters/
  - resolvers/
  - runtimes/
  - transformers/
  - utils/
  - validators/
- patches/
  - @nodelib+fs.scandir+2.1.5.patch
- rust-toolchain
- rustfmt.toml
- scripts/
  - build-native.js
  - common.js
  - link-all.js
  - postinstall.js
  - swc-update-all.sh
  - tag-release.mjs
  - to-fs-fixture.js
  - unlink-all.js
  - update-config-dependencies.js
  - update-engines-peerdeps.js
- verdaccio.yml
- verdaccioPublish.js
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "@parcel/monorepo",
  "description": "Blazing fast, zero configuration web application bundler",
  "license": "MIT",
  "repository": {
    "type": "git",
    "url": "https://github.com/parcel-bundler/parcel.git"
  },
  "private": true,
  "workspaces": [
    "packages/*/*"
  ],
  "scripts": {
    "build": "yarn build-bundles && cross-env NODE_ENV=production PARCEL_BUILD_ENV=production gulp",
    "build-bundles": "rimraf --glob 'packages/*/*/lib' && cross-env NODE_ENV=production PARCEL_BUILD_ENV=production PARCEL_SELF_BUILD=true ./node_modules/.bin/parcel build --no-cache 'packages/core/{fs,codeframe,package-manager,utils}' 'packages/reporters/{cli,dev-server}' 'packages/utils/{parcel-lsp,parcel-lsp-protocol,parcel-watcher-watchman-js,error-overlay}'",
    "build-ts": "lerna run build-ts && lerna run check-ts",
    "build-native": "node scripts/build-native.js",
    "build-native-release": "node scripts/build-native.js --release",
    "build-native-canary": "node scripts/build-native.js --canary",
    "build-native-wasm": "node scripts/build-native.js --release --wasm",
    "build-repl": "yarn build-native-release && yarn build-native-wasm && yarn workspace @parcel/repl build",
    "clean-test": "rimraf packages/core/integration-tests/.parcel-cache && rimraf packages/core/integration-tests/dist",
    "clean": "yarn clean-test && lerna clean --yes && lerna exec -- rimraf ./lib && yarn",
    "format": "prettier --write \"./packages/*/*/{src,bin,test}/**/*.{js,json,md}\" && cargo +nightly fmt --all",
    "link-all": "node scripts/link-all.js packages",
    "unlink-all": "node scripts/unlink-all.js packages",
    "check": "flow check",
    "lint": "eslint . && prettier \"./packages/*/*/{src,bin,test}/**/*.{js,json,md}\" --list-different && cargo fmt --all -- --check",
    "prepublishOnly": "yarn adjust-versions && yarn build && yarn build-ts",
    "test:unit": "cross-env NODE_ENV=test mocha --timeout 5000 && cargo test --workspace --exclude parcel-node-bindings",
    "test:integration": "yarn workspace @parcel/integration-tests test",
    "test:integration-ci": "yarn workspace @parcel/integration-tests test-ci",
    "test": "yarn test:unit && yarn test:integration",
    "dev:release": "SKIP_PLUGIN_COMPATIBILITY_CHECK=true lerna publish -y --canary --preid dev --dist-tag=dev --exact --force-publish='*' --no-git-tag-version --no-push",
    "canary:release": "SKIP_PLUGIN_COMPATIBILITY_CHECK=true lerna publish -y --canary --preid canary --dist-tag=canary --exact --force-publish='*' --no-git-tag-version --no-push",
    "tag:prerelease": "lerna version --exact --force-publish='*' --no-git-tag-version --no-push && yarn adjust-versions --exact",
    "tag:release": "lerna version --exact --force-publish='*' --no-git-tag-version --no-push && yarn adjust-versions",
    "adjust-versions": "node scripts/update-config-dependencies.js && node scripts/update-engines-peerdeps.js",
    "release": "lerna publish -y from-package --pre-dist-tag=next --no-git-tag-version --no-push",
    "prepare": "husky install",
    "postinstall": "patch-package"
  },
  "devDependencies": {
    "@babel/core": "^7.22.11",
    "@khanacademy/flow-to-ts": "^0.5.2",
    "@napi-rs/cli": "^2.18.3",
    "@parcel/babel-register": "*",
    "@swc/core": "^1.11.24",
    "@types/node": "^22.15.17",
    "buffer": "mischnic/buffer#b8a4fa94",
    "cross-env": "^7.0.3",
    "eslint": "^8.57.1",
    "fast-glob": "^3.3.3",
    "flow-bin": "0.184.0",
    "gulp": "^4.0.2",
    "gulp-babel": "^8.0.0",
    "husky": "^6.0.0",
    "lerna": "^6.6.2",
    "lint-staged": "^10.5.4",
    "mocha": "^8.4.0",
    "mocha-junit-reporter": "^2.2.1",
    "mocha-multi-reporters": "^1.5.1",
    "prettier": "2.4.1",
    "punycode": "^2.3.1",
    "rimraf": "^5.0.10",
    "semver": "^7.7.1",
    "sinon": "^7.5.0"
  },
  "engines": {
    "node": ">= 16.0.0"
  },
  "lint-staged": {
    "*.{js,json,md,ts}": "prettier --write",
    "*.rs": "rustfmt"
  },
  "collective": {
    "type": "opencollective",
    "url": "https://opencollective.com/parcel"
  },
  "packageManager": "yarn@4.9.1",
  "browser": {
    "react": "preact/compat",
    "react-dom": "preact/compat",
    "scheduler": false
  },
  "dependencies": {
    "patch-package": "^8.0.0"
  },
  "_": "See issue #9405 for the Vue problem",
  "__": "The watcher complains about non-existing dirs in the integration tests on >=2.3.0",
  "resolutions": {
    "@parcel/watcher": "~2.2.0",
    "@vue/compiler-sfc": "~3.2.47",
    "vue": "~3.2.47"
  }
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing

Welcome, we really appreciate if you're considering to contribute, the joint effort of our contributors make projects like this possible!

The goal of this document is to provide guidance on how you can get involved.

## Asking questions

Have a question or feature request? Rather than opening an issue, use the [Discussions](https://github.com/parcel-bundler/parcel/discussions) board.

Please be polite and take the time to write a well-worded question so our community members can easily assist you.

## Prerequisites

Before starting make sure you have the following installed:

- [git](https://git-scm.com)
- [Node](https://nodejs.org) at LTS
- [Yarn](https://yarnpkg.com) at v4 and/or enable corepack
- [Rust](https://www.rust-lang.org/tools/install) stable
- [Flow](https://flow.org/en/docs/editors) IDE autocompletion and type-checking

## Getting started

In order to make it easier to get familiar with the codebase we labeled simpler issues using [Good First Issue](https://github.com/parcel-bundler/parcel/issues?q=is%3Aopen+is%3Aissue+label%3A%22%E2%9C%A8+Parcel+2%22+label%3A%22%3Ababy%3A+Good+First+Issue%22) and [Help Wanted](https://github.com/parcel-bundler/parcel/issues?q=is%3Aopen+is%3Aissue+label%3A%22%E2%9C%A8+Parcel+2%22+label%3A%22%3Apray%3A+Help+Wanted%22). You can learn the internals by reading the [documentation](https://parceljs.org/docs) or by starting from `packages/core/core/src/Parcel.js`

## Pull requests

For significant changes, it is recommended that you first [propose your solution](https://github.com/parcel-bundler/parcel/discussions) and gather feedback.

**Before submitting a pull request,** you can follow this step by step guide:

1. [Fork](https://docs.github.com/en/github/getting-started-with-github/fork-a-repo) the repository and setup a new branch to work in.

> It's important that the changes are made in separate branches to ensure a pull request only includes the commits related to a bug or feature.

2. Run `yarn` and `yarn build-native` in the repository root to install dependencies.
3. If you fix a bug or introduce a new feature, add tests or ask for help if the use-case is more complex.
4. Commit the `yarn.lock` file if it has changed.
5. Check the steps used in [ci](https://github.com/parcel-bundler/parcel/blob/v2/.github/workflows/ci.yml) pass locally.

```sh
$ yarn build-ts
$ yarn flow check
$ yarn lint
$ yarn test
```

⚠️ Don't modify the `package.json` versioning

Once you are ready to create a pull request, provide relevant details about the change; examples; and test cases. All submissions require review, so please be patient!

## Development workflow

The following commands are available:

- `yarn build-ts` generates the TypeScript type definitions.
- `yarn flow check` runs the [Flow](https://flow.org) type checking.
- `yarn format` keeps the code formatting consistent.
- `yarn lint` checks for stylistic or unwanted errors.
- `yarn test` runs all the unit and integration tests.
- `yarn test:integration` runs the integration tests.
- `yarn test:unit` runs the unit tests.

### Debugging

Both VSCode and CLion can be used to debug commands such as the integration test suite.

- **CLion** is well supported, using default configurations for the relevant language.
- **VSCode** users can use the JavaScript Debug Terminal or Node.js launch configuration to debug JavaScript. Rust debugging requires a [LLDB](https://lldb.llvm.org/) powered launch configuration, which is available by installing the [CodeLLDB](https://marketplace.visualstudio.com/items?itemName=vadimcn.vscode-lldb) extension.

**Breakpoints not triggering?** Try passing in `PARCEL_WORKERS=0` to make all code run on the main thread, instead of in worker processes. Similarly, you can set `PARCEL_MAX_CONCURRENT_CALLS` to change the limit of concurrent calls per worker.

### Plugins

When developing plugins, you should disable caching with the `--no-cache` CLI or `shouldDisableCache: true` Parcel option. This will ensure you do not see stale or incomplete results.

### Working from an example

_Please don't commit these examples._

You can create a temporary example for debugging in the folder `packages/examples`. Start by copying the `simple` example and try to reproduce the bug. It has everything setup for working on local changes and you can run `yarn build` to build the project. If you're re-using another example or creating one from scratch, make sure to use the `--no-cache` flag for `parcel build` to see your local changes reflected.

### Testing outside of the monorepo

You can run `/path/to/monorepo/packages/core/parcel/src/bin.js build src/index.html` provided that you don't have any `@parcel/*` plugins installed in this project.

## Releasing a new version

When releasing a new version of Parcel a couple steps should be followed:

1. Run `yarn tag:prerelease 2.0.0-alpha.1` or `yarn tag:release 2.4.5` based on whether it is a prerelease (alpha, beta, nightly, ...) or a stable release
2. Open a PR (or commit directly to the default branch)
3. Wait for the PR to get merged
4. Create a [GitHub release](https://github.com/parcel-bundler/parcel/releases) and publish it (this should automatically trigger an npm release, with the current state of the default branch and versions defined in the `package.json` files)

After these steps are completed there should be a new version of Parcel published on npm.

In case the automatic npm release failed, or you want to do a manual release for any other reason you can also run `yarn run release`

## Become a backer or sponsor

Showing appreciation makes us happy, donations help us grow.

Our financial situation is fully transparent on our [open collective](https://opencollective.com/parcel).

Anyone can file an expense. If the expense makes sense for the development of the community, it will be "merged" in the ledger of our open collective by the core contributors and the person who filed the expense will be reimbursed.

## Credits

### Contributors

Thank you to all the people who have already contributed to parcel!
<a href="https://github.com/parcel-bundler/parcel/graphs/contributors"><img src="https://opencollective.com/parcel/contributors.svg?width=890" /></a>

### Backers

Thank you to all our backers! [[Become a backer](https://opencollective.com/parcel#backer)]

<a href="https://opencollective.com/parcel#backers" target="_blank"><img src="https://opencollective.com/parcel/backers.svg?width=890"></a>

### Sponsors

Thank you to all our sponsors! (please ask your company to also support this open source project by [becoming a sponsor](https://opencollective.com/parcel#sponsor))

<a href="https://opencollective.com/parcel/sponsor/0/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/0/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/1/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/1/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/2/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/2/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/3/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/3/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/4/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/4/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/5/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/5/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/6/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/6/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/7/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/7/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/8/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/8/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/9/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/9/avatar.svg"></a>

```

### Source: `README.md`
```markdown
<p align="center">
  <a href="https://parceljs.org/" target="_blank">
    <img alt="Parcel" src="https://user-images.githubusercontent.com/19409/135924939-03845d0b-e7bb-414b-89b6-e627dfa9f614.png" width="749">
  </a>
</p>

[![Backers on Open Collective](https://opencollective.com/parcel/backers/badge.svg)](#backers) [![Sponsors on Open Collective](https://opencollective.com/parcel/sponsors/badge.svg)](#sponsors)
[![Build Status](https://dev.azure.com/devongovett/devongovett/_apis/build/status/parcel-bundler.parcel?branchName=v2)](https://dev.azure.com/devongovett/devongovett/_build/latest?definitionId=1)
[![npm package](https://img.shields.io/npm/v/parcel.svg)](https://www.npmjs.com/package/parcel)
[![npm package](https://img.shields.io/npm/dm/parcel.svg)](https://www.npmjs.com/package/parcel)
[![Discord](https://img.shields.io/discord/894288336095690753)](https://discord.gg/XSCzqGRuvr)
[![Twitter Follow](https://img.shields.io/twitter/follow/parceljs.svg?style=social)](https://twitter.com/parceljs)

Parcel is a zero configuration build tool for the web. It combines a great out-of-the-box development experience with a scalable architecture that can take your project from just getting started to massive production application.

## Features

- 😍 **Zero config** – Parcel supports many languages and file types out of the box, from web technologies like HTML, CSS, and JavaScript, to assets like images, fonts, videos, and more. It has a built-in dev server with hot reloading, beautiful error diagnostics, and much more. No configuration needed!
- ⚡️ **Lightning fast** – Parcel's JavaScript compiler is written in Rust for native performance. Your code is built in parallel using worker threads, utilizing all of the cores on your machine. Everything is cached, so you never build the same code twice. It's like using watch mode, but even when you restart Parcel!
- 🚀 **Automatic production optimization** – Parcel optimizes your whole app for production automatically. This includes tree-shaking and minifying your JavaScript, CSS, and HTML, resizing and optimizing images, content hashing, automatic code splitting, and much more.
- 🎯 **Ship for any target** – Parcel automatically transforms your code for your target environments. From modern and legacy browser support, to zero config JSX and TypeScript compilation, Parcel makes it easy to build for any target – or many!
- 🌍 **Scalable** – Parcel requires zero configuration to get started. But as your application grows and your build requirements become more complex, it's possible to extend Parcel in just about every way. A simple configuration format and powerful plugin system that's designed from the ground up for performance means Parcel can support projects of any size.

## Getting Started

See the following guides in our documentation on how to get started with Parcel.

* [Building a webapp with Parcel](https://parceljs.org/getting-started/webapp/)
* [Building a library with Parcel](https://parceljs.org/getting-started/library/)
* [Migrating from Parcel v1](https://parceljs.org/getting-started/migration/)

## Documentation

Read the docs at https://parceljs.org/docs/.

## Community

- ❓ Ask questions on [GitHub Discussions](https://github.com/parcel-bundler/parcel/discussions).
- 💬 Join the community on [Discord](https://discord.gg/XSCzqGRuvr).
- 📣 Stay up to date on new features and announcements on [Twitter](https://twitter.com/parceljs).

## Contributors

This project exists thanks to all the people who contribute. [[Contribute]](CONTRIBUTING.md).
<a href="https://github.com/parcel-bundler/parcel/graphs/contributors"><img src="https://opencollective.com/parcel/contributors.svg?width=890" title="contributors" alt="contributors" /></a>

## Backers

Thank you to all our backers! 🙏 [[Become a backer](https://opencollective.com/parcel#backer)]

<a href="https://opencollective.com/parcel#backers" target="_blank"><img src="https://opencollective.com/parcel/backers.svg?width=890"></a>

## Sponsors

Support this project by becoming a sponsor. Your logo will show up here with a link to your website. [[Become a sponsor](https://opencollective.com/parcel#sponsor)]

<a href="https://opencollective.com/parcel/sponsor/0/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/0/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/1/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/1/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/2/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/2/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/3/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/3/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/4/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/4/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/5/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/5/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/6/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/6/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/7/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/7/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/8/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/8/avatar.svg"></a>
<a href="https://opencollective.com/parcel/sponsor/9/website" target="_blank"><img src="https://opencollective.com/parcel/sponsor/9/avatar.svg"></a>

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
