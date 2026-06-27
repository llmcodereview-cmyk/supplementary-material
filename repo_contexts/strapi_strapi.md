# Technical System Context: strapi/strapi

**Repository URL:** https://github.com/strapi/strapi
**Primary Language:** TypeScript
**Description:** 🚀 Strapi is the leading open-source headless CMS. It’s 100% JavaScript/TypeScript, fully customizable, and developer-first.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .commitlintrc.ts
- .cursor/
  - worktrees.json
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - dependabot.yml
  - filters.yaml
  - workflows/
- .gitignore
- .husky/
  - commit-msg
  - pre-commit
- .npmrc
- .nvmrc
- .nxignore
- .prettierignore
- .prettierrc.js
- .syncpackrc.json
- .yarn/
  - releases/
- .yarnrc.yml
- AGENTS.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- LICENSE
- README.md
- SECURITY.md
- codecov.yml
- docker-compose.dev.yml
- docker-compose.test.yml
- docs/
  - .eslintrc.docs.js
  - .gitignore
  - README.md
  - babel.config.js
  - docs/
  - docusaurus.config.js
  - package.json
  - remark-design-system-links.js
  - sidebars.js
  - static/
  - yarn.lock
- examples/
  - complex/
  - empty/
  - experimental-dev/
  - getstarted/
  - kitchensink-ts/
  - kitchensink/
  - plugins/
- fileTransformer.js
- jest-preset.front.js
- jest-preset.unit.js
- jest.config.api.js
- jest.config.cli.js
- jest.config.front.js
- jest.config.js
- jsconfig.json
- lerna.json
- lint-staged.config.js
- nx.json
- package.json
- packages/
  - admin-test-utils/
  - cli/
  - core/
  - generators/
  - plugins/
  - providers/
  - utils/
- playwright.base.config.js
- public/
  - assets/
- rollup.utils.mjs
- scripts/
  - check-package-versions.mjs
  - front/
  - link.js
  - open-api/
  - pre-publish.sh
  - publish.sh
  - release.js
  - remove-dist-tag.sh
  - unlink.js
  - yalc-link.js
  - yalc-publish.js
- sonar-project.properties
- templates/
  - website/
- tests/
  - .eslintrc
  - api/
  - app-template/
  - cli/
  - e2e/
  - helpers/
  - scripts/
  - setup/
  - utils/
- vercel.json
- vitest.config.ts
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "strapi",
  "private": true,
  "bugs": {
    "url": "https://github.com/strapi/strapi/issues"
  },
  "repository": {
    "type": "git",
    "url": "https://github.com/strapi/strapi.git"
  },
  "license": "SEE LICENSE IN LICENSE",
  "author": {
    "name": "Strapi Solutions SAS",
    "email": "hi@strapi.io",
    "url": "https://strapi.io"
  },
  "maintainers": [
    {
      "name": "Strapi Solutions SAS",
      "email": "hi@strapi.io",
      "url": "https://strapi.io"
    }
  ],
  "workspaces": [
    "packages/*",
    "packages/*/*",
    "examples/*",
    "examples/plugins/*",
    "examples/*/src/plugins/*",
    ".github/actions/*",
    "scripts/*"
  ],
  "scripts": {
    "build": "nx run-many --targets build:code,build:types --nx-ignore-cycles",
    "build:code": "nx run-many --target=build:code --nx-ignore-cycles",
    "build:types": "nx run-many --target=build:types --nx-ignore-cycles",
    "watch": "nx watch --all -- 'nx run-many --targets build:code,build:types --projects $NX_PROJECT_NAME'",
    "build:size": "cd examples/getstarted && yarn build",
    "build:ts": "nx run-many --target=build:ts --nx-ignore-cycles",
    "build:watch": "nx watch --all --nx-ignore-cycles -- nx run \\$NX_PROJECT_NAME:build --nx-ignore-cycles",
    "clean": "nx run-many --target=clean --nx-ignore-cycles",
    "commit": "commit",
    "doc:api": "node scripts/open-api/serve.js",
    "format": "yarn format:code && yarn format:other",
    "format:code": "yarn prettier:code --write",
    "format:other": "yarn prettier:other --write",
    "lint": "nx run-many --target=lint --nx-ignore-cycles && yarn lint:other",
    "lint:fix": "nx run-many --target=lint --nx-ignore-cycles -- --fix",
    "lint:other": "npm run prettier:other -- --check",
    "version:check": "node scripts/check-package-versions.mjs && syncpack lint",
    "version:fix": "node scripts/check-package-versions.mjs --fix --prompt && syncpack prompt && syncpack fix-mismatches",
    "postinstall": "husky",
    "prepack": "pinst --disable",
    "postpack": "pinst --enable",
    "prettier:check": "yarn prettier:code --check && yarn prettier:other --check",
    "prettier:code": "prettier --cache --cache-strategy content \"**/*.{js,ts,jsx,tsx,json}\"",
    "prettier:other": "prettier --cache --cache-strategy content \"**/*.{md,mdx,css,scss,yaml,yml}\"",
    "prettier:write": "prettier --write \"**/*.{js,ts,jsx,tsx,json,md,mdx,css,scss,yaml,yml}\"",
    "release": "node scripts/release.js",
    "setup": "yarn && yarn clean && yarn build --skip-nx-cache",
    "test:api": "node tests/scripts/run-api-tests.js",
    "test:api:clean": "rimraf ./coverage",
    "test:clean": "run-s -c test:api:clean test:e2e:clean test:cli:clean",
    "test:cli": "node tests/scripts/run-cli-tests.js",
    "test:cli:clean": "node tests/scripts/run-cli-tests.js clean",
    "test:cli:debug": "node tests/scripts/run-cli-tests.js --debug",
    "test:cli:update": "node tests/scripts/run-cli-tests.js -u",
    "test:e2e": "node tests/scripts/run-e2e-tests.js",
    "test:e2e:ce": "cross-env STRAPI_E2E_EDITION=ce node tests/scripts/run-e2e-tests.js",
    "test:e2e:ee": "cross-env STRAPI_E2E_EDITION=ee node tests/scripts/run-e2e-tests.js",
    "test:e2e:clean": "node tests/scripts/run-e2e-tests.js clean",
    "test:front": "cross-env IS_EE=true jest --config jest.config.front.js --runInBand",
    "test:front:all": "cross-env IS_EE=true nx run-many --target=test:front --nx-ignore-cycles",
    "test:front:all:ce": "cross-env IS_EE=false nx run-many --target=test:front:ce --nx-ignore-cycles",
    "test:front:ce": "cross-env IS_EE=false run test:front",
    "test:front:update": "run test:front -u",
    "test:front:update:ce": "yarn test:front:ce -u",
    "test:front:watch": "cross-env IS_EE=true run test:front --watch",
    "test:front:watch:ce": "cross-env IS_EE=false run test:front --watch",
    "test:generate-app": "yarn build:ts && node tests/scripts/generate-test-app.js",
    "test:generate-app:no-build": "node tests/scripts/generate-test-app.js",
    "test:ts": "yarn test:ts:packages && yarn test:ts:front && yarn test:ts:back",
    "test:ts:back": "nx run-many --target=test:ts:back --nx-ignore-cycles",
    "test:ts:front": "nx run-many --target=test:ts:front --nx-ignore-cycles",
    "test:ts:packages": "nx run-many --target=test:ts --nx-ignore-cycles",
    "test:unit": "jest --config jest.config.js",
    "test:unit:update": "jest --config jest.config.js -u",
    "test:unit:all": "nx run-many --target=test:unit --nx-ignore-cycles",
    "test:unit:watch": "run test:unit --watch",
    "test:unit:coverage": "jest --config jest.config.js --coverage",
    "test:front:coverage": "cross-env IS_EE=true jest --config jest.config.front.js --runInBand --coverage",
    "test:coverage": "yarn test:unit:coverage && yarn test:front:coverage",
    "test:unit:vitest": "vitest run",
    "test:unit:vitest:watch": "vitest --watch"
  },
  "resolutions": {
    "@types/koa": "2.13.4",
    "@babel/core": "7.26.10",
    "@babel/runtime": "7.26.10",
    "@babel/runtime-corejs3": "7.26.10"
  },
  "devDependencies": {
    "@babel/core": "7.26.10",
    "@babel/eslint-parser": "^7.27.0",
    "@babel/preset-react": "7.26.3",
    "@commitlint/cli": "19.2.0",
    "@commitlint/config-conventional": "19.1.0",
    "@commitlint/prompt-cli": "19.2.0",
    "@nx/js": "20.4.6",
    "@playwright/test": "1.56.1",
    "@rollup/plugin-commonjs": "28.0.1",
    "@rollup/plugin-dynamic-import-vars": "2.1.5",
    "@rollup/plugin-image": "3.0.3",
    "@rollup/plugin-json": "6.1.0",
    "@rollup/plugin-node-resolve": "15.3.0",
    "@rollup/plugin-swc": "0.4.0",
    "@strapi/admin-test-utils": "workspace:*",
    "@strapi/eslint-config": "0.2.0",
    "@swc-node/register": "1.11.1",
    "@swc/cli": "0.7.10",
    "@swc/core": "1.13.5",
    "@swc/helpers": "0.5.17",
    "@swc/jest": "0.2.39",
    "@types/fs-extra": "11.0.4",
    "@types/git-url-parse": "9.0.3",
    "@types/prompts": "2.4.9",
    "@types/react": "18.3.2",
    "@types/
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contribute to Strapi

Strapi is an open-source project administered by [the Strapi team](https://strapi.io/about-us). We appreciate your interest and efforts to contribute to Strapi. See the [LICENSE](https://github.com/strapi/strapi/blob/main/LICENSE) licensing information. All work done is available on GitHub.

We highly appreciate your effort to contribute, but we recommend you talk to a maintainer before spending a lot of time making a pull request that may not align with the project roadmap. Whether it is from Strapi or contributors, every pull request goes through the same process.

## Feature Requests

Feature Requests by the community are highly encouraged. Feel free to submit a new one or upvote an existing feature request on [feedback.strapi.io](https://feedback.strapi.io/).

## Request For Comments (RFC)

Larger chunks of changes to Strapi that might affect many users require a thorough design phase before starting working on a PR. We will do our best to respond as soon as possible, but since we need to discuss these proposals thoroughly, please do not expect them to be merged and accepted immediately.

The Request For Comments process will help us create consensus among the core team and include as much feedback as possible from the community for these upcoming changes.

A Request For Comments has to be created on the [strapi/rfcs](https://github.com/strapi/rfcs) repository.

## Code of Conduct

This project, and everyone participating in it, are governed by the [Strapi Code of Conduct](https://github.com/strapi/strapi/blob/main/CODE_OF_CONDUCT.md). By participating, you are expected to uphold it. Make sure to read the [full text](https://github.com/strapi/strapi/blob/main/CODE_OF_CONDUCT.md) to understand which type of actions may or may not be tolerated.

## Contributor License Agreement (CLA)

### Individual contribution

You need to sign a Contributor License Agreement (CLA) to accept your pull request. You only need to do this once. If you submit a pull request for the first time, you can complete your CLA [here](https://cla.strapi.io/strapi/strapi), or our CLA bot will automatically ask you to sign before merging the pull request.

### Company contribution

If you make contributions to our repositories on behalf of your company, we will need a Corporate Contributor License Agreement (CLA) signed. To do that, please get in touch with us at [contributions@strapi.io](mailto:contributions@strapi.io).

## Documentation

### Userland Documentation

Pull requests related to fixing documentation for the latest release should be directed towards the [documentation repository](https://github.com/strapi/documentation). Please follow the [documentation contributing guide](https://github.com/strapi/documentation/blob/main/CONTRIBUTING.md) for more information.

### Contributor Documentation

You can access the contributor documentation from (`./docs`) online at [contributor.strapi.io](https://contributor.strapi.io/).

## Bugs

Strapi is using [GitHub issues](https://github.com/strapi/strapi/issues) to manage bugs. We keep a close eye on them. Before filing a new issue, try to ensure your problem does not already exist.

---

## Before Submitting a Pull Request

The Strapi core team will review your pull request and either merge it, request changes, or close it.

## Contribution Prerequisites

- You have [Node.js](https://nodejs.org/en/) at version `>= v20 and <= v24` and [Yarn](https://yarnpkg.com/en/) at v1.2.0+ installed.
- You are familiar with [Git](https://git-scm.com).

**Before submitting your pull request** make sure the following requirements are fulfilled:

- Fork the repository and create your new branch from `develop`.
- Run `yarn install` in the root of the repository.
- Run `yarn setup` in the root of the repository.
- If you've fixed a bug or added code that should be tested, please make sure to add tests
- Ensure the following test suites are passing:
  - `yarn test:unit`
  - `yarn test:front`
  - `yarn test:e2e --setup --concurrency=1`
    - you **_may_** need to install Playwright browsers first: `yarn playwright install`
    - Enterprise (EE) e2e: set `STRAPI_LICENSE` in **`tests/e2e/.env`** (see [`docs/docs/guides/e2e/00-setup.md`](docs/docs/guides/e2e/00-setup.md))
- Make sure your code lints by running `yarn lint`.
- If your contribution fixes an existing issue, please make sure to link it in your pull request.

## Development Workflow

### 1. Fork the [repository](https://github.com/strapi/strapi)

[Go to the repository](https://github.com/strapi/strapi) and fork it using your own GitHub account.

### 2. Clone your repository

```bash
git clone git@github.com:YOUR_USERNAME/strapi.git
```

### 3. Install the dependencies

Go to the root of the repository and run the setup:

```bash
cd strapi
yarn install
yarn setup

```

### 4. Start the example application

```bash
cd ./examples/getstarted
yarn develop
```

Make sure to read the [`getstarted` application README](https://github.com/strapi/strapi/blob/main/examples/getstarted/README.md) for more details.

### 5. Running the administration panel in development mode

Start the administration panel server for development:

```bash
cd ./packages/core/admin
yarn watch
```

Run the example application but watching the admin panel:

```bash
cd ./examples/getstarted
yarn develop --watch-admin
```

Both commands must be running at same time; now you will be able to see the admin panel changes on the application example.

**Awesome! You are now able to contribute to Strapi.**

### 6. Available commands

- `yarn watch` starts yarn watch in all packages.
- `yarn build` builds the `strapi-helper-plugin` (use this command when you develop in the administration panel).
- `yarn commit` runs an interactive commit CLI to help you write a good commit message inline with our git conventions.
- `yarn setup` installs dependencies.
- `yarn lint` lints the codebase.
- `yarn test:clean` removes the coverage reports.
- `yarn test:front` runs front-end related tests.
- `yarn test:front:watch` runs an interactive test watcher for the front-end.
- `yarn test:unit` runs the back-end unit tests.
- `yarn test:api` runs the api integration tests.
- `yarn test:generate-app` generates a test application.
- `yarn test:run-app` runs a test application.
- `yarn test:start-app` starts the test application.

---

## Running the API Integration tests

The API integration tests require a Strapi app to be able to run. You can generate a "test app" using `yarn test:generate-app <database>`:

```bash
$ yarn test:generate-app --db=sqlite
$ yarn test:generate-app --db=postgres
$ yarn test:generate-app --db=mysql
```

A new app is required every time you run the API integration tests, otherwise the test suite will fail. A command is available to make this process easier: `yarn test:api`.

This command runs tests using jest behind the scenes. Options for jest can be passed to the command. (e.g. to update snapshots `yarn test:api -u`).

### Changing the database

By default the script run by `test:api` generates an app that uses `sqlite` as a database. But you can run the test suites using different databases:

```bash
$ yarn test:api --db=sqlite
$ yarn test:api --db=postgres
$ yarn test:api --db=mysql
```

### Running the tests for the Enterprise Edition (EE)

The test suites run the tests for the Community Edition (CE) version of Strapi by default.
In order to run the Enterprise Edition tests you need a valid license. To specify a license, you can use the environment variable `STRAPI_LICENSE`:

```bash
$ STRAPI_LICENSE=<license> yarn test:api
```

---

## Git Conventions

### Commit messages

We use the following convention:

```
type: subject

body
```

The goal of this convention is to help us generate changelogs that can be communicated to our users.

#### Type

The types are based on our GitHub label, here are a subset:

- `fix` – When fixing an issue.
- `chore` – When doing some cleanup, working on tooling, some refactoring. (usually reserved for **internal** work)
- `doc` – When writing documentation.
- `feat` – When working on a feature.

You can see the complete list [here](https://github.com/strapi/strapi/blob/develop/.commitlintrc.ts#L11).

#### Subject

The subject of a commit should be a summary of what the commit is about. It should not describe what the code is doing:

- `feat: what the feature is`
- `fix: what the problem is`
- `chore: what the PR is about`
- `doc: what is documented`

Examples:

- `feat: introduce document service`
- `fix: unable to publish documents due to missing permissions`
- `chore: refactor data-fetching in EditView to use react-query`
- `doc: document service API reference`

> ⚠️ For a `fix` commit the message should explain what the commit is fixing. Not what the solution is.

---

## Miscellaneous

### Repository Organization

We chose to use a monorepo design using [Yarn Workspaces](https://yarnpkg.com/en/docs/workspaces) in the way [React](https://github.com/facebook/react/tree/master/packages) or [Babel](https://github.com/babel/babel/tree/master/packages) does. This allows us to maintain the whole ecosystem keep it up-to-date and consistent.

We do our best to keep the develop branch as clean as possible, with tests passing at all times. However, the develop branch can move faster than the release cycle. Therefore check the [releases on npm](https://www.npmjs.com/package/@strapi/strapi) so that you are always up-to-date with the latest stable version.

### Reporting an issue

Before submitting an issue you need to make sure:

- You are experiencing a technical issue with Strapi.
- You have already searched for related [issues](https://github.com/strapi/strapi/issues) and found none open (if you found a related _closed_ issue, please link to it from your post).
- You are not asking a question about how to use Strapi or about whether Strapi has a certain feature. For general help using Strapi, you may:
  - Refer to the [official Strapi documentation](https://docs.strapi.io).
  - Ask a member of the community in the [Strapi Discord Community](https://discord.strapi.io/).
  - Ask a question on the [Strapi community forum](https://forum.strapi.io).
- Your issue title is concise, on-topic, and polite.
- You provide steps to reproduce the issue.
- You have tried all the following (if relevant), and your issue remains:
  - Make sure you have the right application started.
  - Make sure the [issue template] is respected.
  - Make sure your issue body is readable and [well formatted](https://guides.github.com/features/mastering-markdown).
  - Make sure you've stopped the Strapi server with CTRL+C and restarted it.
  - Make sure your application has a clean `node_modules` directory, meaning:
    - you didn't link any dependencies (e.g., by running `yarn link`)
    - you haven't made any inline changes to files in the `node_modules` directory
    - you don't have any global dependency loops. If you aren't sure, the easiest way to double-check any of the above is to run: `$ rm -rf node_modules && yarn cache clean && yarn install && yarn setup`.

```

### Source: `README.md`
```markdown
<p align="center">
  <a href="https://strapi.io/#gh-light-mode-only">
    <img src="https://strapi.io/assets/strapi-logo-dark.svg" width="318px" alt="Strapi logo" />
  </a>
  <a href="https://strapi.io/#gh-dark-mode-only">
    <img src="https://strapi.io/assets/strapi-logo-light.svg" width="318px" alt="Strapi logo" />
  </a>
</p>

<h3 align="center">Open-source headless CMS, self-hosted or Cloud you're in control.</h3>
<p align="center">The leading open-source headless CMS, 100% JavaScript/TypeScript, flexible and fully customizable.</p>
<p align="center"><a href="https://docs.strapi.io">Docs</a> · <a href="https://strapi.io/cloud">Strapi Cloud</a> · <a href="https://feedback.strapi.io">Roadmap</a> · <a href="https://discord.strapi.io">Discord</a> · <a href="https://github.com/strapi/strapi/discussions">Discussions</a></p>

<p align="center">
  <a href="https://www.npmjs.org/package/@strapi/strapi">
    <img src="https://img.shields.io/npm/v/@strapi/strapi/latest.svg" alt="NPM Version" />
  </a>
  <a href="https://github.com/strapi/strapi/actions/workflows/tests.yml">
    <img src="https://github.com/strapi/strapi/actions/workflows/tests.yml/badge.svg?branch=main" alt="Tests" />
  </a>
  <a href="https://discord.strapi.io">
    <img src="https://img.shields.io/discord/811989166782021633?label=Discord" alt="Strapi on Discord" />
  </a>
  <a href="https://github.com/strapi/strapi/actions/workflows/nightly.yml">
    <img src="https://github.com/strapi/strapi/actions/workflows/nightly.yml/badge.svg" alt="Strapi Nightly Release Build Status" />
  </a>
</p>

<br>

Strapi is an open-source, self-hosted headless CMS that lets developers build content APIs fast while giving content creators a friendly editing interface. Define your content models and Strapi generates a full API, ready to consume from any frontend, mobile app, or IoT device.

- Design content structures visually with the [**Content-Type Builder**](https://docs.strapi.io/cms/features/content-type-builder), no code required
- Auto-generated [**REST**](https://docs.strapi.io/cms/api/rest) & [**GraphQL**](https://docs.strapi.io/cms/plugins/graphql) APIs for every content type
- Granular [**Roles & Permissions**](https://docs.strapi.io/cms/features/users-permissions) out of the box
- Built-in [**Media Library**](https://docs.strapi.io/cms/features/media-library), [**Internationalization (i18n)**](https://docs.strapi.io/cms/features/internationalization), and [**Draft & Publish**](https://docs.strapi.io/cms/features/draft-and-publish)
- First-class **TypeScript** support with flexible database options (SQLite, PostgreSQL, MySQL, MariaDB)
- Extensible [**plugin system**](https://docs.strapi.io/cms/plugins-development/developing-plugins) and customizable admin dashboard

> Explore all features at **[strapi.io/features](https://strapi.io/features)**

> **Strapi AI** — Automate content modeling, media alt text, and translations with Strapi's built-in AI layer. [Learn more](https://strapi.io/ai)

### How Strapi handles requests

Every incoming request flows through a layered backend architecture: **Routes → Middlewares → Controllers → Services**.

<p align="center">
  <img src="https://docs.strapi.io/img/assets/backend-customization/diagram-routes.png" alt="Strapi backend request flow: Routes, Middlewares, Controllers, and Services" />
</p>

> Learn more about backend customization in the [official docs](https://docs.strapi.io/cms/backend-customization).

## Getting Started

<a href="https://docs.strapi.io/developer-docs/latest/getting-started/quick-start.html" target="_blank">Read the Getting Started tutorial</a> or follow the steps below:

### ⏳ Installation

Use the **Quickstart** command below to create a new Strapi project instantly:

```bash
npx create-strapi@latest my-project
```

This command generates a brand new project with the default features (authentication, permissions, content management, content type builder & file upload).

> Full installation options (including TypeScript, `--quickstart`, etc.) in the **[CLI installation docs](https://docs.strapi.io/cms/installation/cli#creating-a-strapi-project)**

### Requirements

> Hardware & software requirements (OS, Node.js, databases) at **[Requirements docs](https://docs.strapi.io/cms/deployment#hardware-and-software-requirements)**

## Docker

Strapi doesn't ship official Docker images, so you build your own from your project. The fastest way to get started is with the community CLI tool:

```bash
npx @strapi-community/dockerize@latest
```

This generates a `Dockerfile` and `docker-compose.yml` tailored to your project. See the [strapi-tool-dockerize](https://github.com/strapi-community/strapi-tool-dockerize) repo for more details.

> Dockerfiles, Docker Compose examples, production builds at **[Docker installation docs](https://docs.strapi.io/cms/installation/docker)**

## Deploy to Strapi Cloud

The fastest way to go from local to production. Strapi Cloud is the official managed hosting platform with zero DevOps, a built-in database, media library, and CDN.

> [**Deploy now**](https://cloud.strapi.io)

## LaunchPad

The official demo template combining Strapi with Next.js to get you started quickly.

> [**LaunchPad template**](https://github.com/strapi/LaunchPad)

### Try live demo

See for yourself what's under the hood by getting access to a [hosted Strapi project](https://strapi.io/demo) with sample data — [try it live](https://strapi.io/demo) or [pull locally](https://github.com/strapi/LaunchPad).

## Repositories

| Repository                                                          | Description                                   |
| ------------------------------------------------------------------- | --------------------------------------------- |
| [**strapi/strapi**](https://github.com/strapi/strapi)               | Core monorepo, the CMS itself                 |
| [**strapi/design-system**](https://github.com/strapi/design-system) | Strapi Design System, React component library |
| [**strapi/LaunchPad**](https://github.com/strapi/LaunchPad)         | Demo app: Strapi + Next.js                    |

## Contributing & Community

Strapi is community-built and open source. For help, feedback, or to get involved:

- **[Discord](https://discord.strapi.io)**: Live discussion with the community and Strapi team
- **[GitHub Discussions](https://github.com/strapi/strapi/discussions)**: Ask questions, share projects, get feedback
- **[GitHub](https://github.com/strapi/strapi)**: Bug reports and contributions
- **[Contributing Guide](https://contributor.strapi.io/)**: How to contribute code, docs, and translations
- **[Community Content](https://github.com/strapi/community-content)**: Showcase, tutorials, starters, and templates
- **[Feedback](https://feedback.strapi.io)**: Roadmap and feature requests
- **[Twitter](https://twitter.com/strapijs)**: Get the news fast
- **[YouTube Channel](https://www.youtube.com/strapi)**: Learn from video tutorials

For general help, refer to the [official Strapi documentation](https://docs.strapi.io). New to open source? Check out [How to Contribute to Open Source](https://opensource.guide/).

## Migration

Follow our [migration guides](https://docs.strapi.io/developer-docs/latest/update-migration-guides/migration-guides.html) on the documentation to keep your projects up-to-date.

## Roadmap

Check out our [roadmap](https://feedback.strapi.io) to get informed of the latest features released and the upcoming ones. You may also give us insights and vote for a specific feature.

## Documentation

See our dedicated [repository](https://github.com/strapi/documentation) for the Strapi documentation, or view our documentation live:

- [CMS docs](https://docs.strapi.io/cms/intro)
- [Cloud docs](https://docs.strapi.io/cloud/intro)

## Security

If you discover a security issue, please report it responsibly. See our [Security Policy](https://github.com/strapi/strapi/blob/main/SECURITY.md) for our disclosure process and contact info.

## About Strapi

- **[Company Handbook](https://handbook.strapi.io)**: Our values, how we work, and more
- **[About Us](https://strapi.io/about-us)**: The story of Strapi

[Contact us](https://strapi.io/contact)

## Support Strapi

If Strapi is useful to you, give us a star. It helps more than you think!

## Thanks to All Contributors

Thank you to everyone who has contributed code, reported issues, and helped shape Strapi.

[![Strapi contributors](https://contrib.rocks/image?repo=strapi/strapi&max=400&columns=20)](https://github.com/strapi/strapi/graphs/contributors)

## License

See the [LICENSE](./LICENSE) file for licensing information.

---

[Website](https://strapi.io) · [Docs](https://docs.strapi.io) · [Blog](https://strapi.io/blog) · [Twitter](https://twitter.com/strapijs) · [LinkedIn](https://www.linkedin.com/company/strapi/)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
