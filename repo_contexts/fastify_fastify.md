# Technical System Context: fastify/fastify

**Repository URL:** https://github.com/fastify/fastify
**Primary Language:** JavaScript
**Description:** Fast and low overhead web framework, for Node.js

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .borp.yaml
- .editorconfig
- .gitattributes
- .github/
  - dependabot.yml
  - labeler.yml
  - problem-matcher.json
  - scripts/
  - workflows/
- .gitignore
- .gitpod.yml
- .markdownlint-cli2.yaml
- .npmignore
- .npmrc
- .prettierignore
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- EXPENSE_POLICY.md
- GOVERNANCE.md
- LICENSE
- PROJECT_CHARTER.md
- README.md
- SECURITY.md
- SPONSORS.md
- build/
  - build-error-serializer.js
  - build-validation.js
  - sync-version.js
- docs/
  - Guides/
  - Reference/
  - index.md
  - resources/
- eslint.config.js
- examples/
  - asyncawait.js
  - benchmark/
  - hooks.js
  - http2.js
  - https.js
  - parser.js
  - plugin.js
  - route-prefix.js
  - shared-schema.js
  - simple-stream.js
  - simple.js
  - simple.mjs
  - typescript-server.ts
  - use-plugin.js
- fastify.d.ts
- fastify.js
- integration/
  - server.js
  - test.sh
- lib/
  - config-validator.js
  - content-type-parser.js
  - content-type.js
  - context.js
  - decorate.js
  - error-handler.js
  - error-serializer.js
  - error-status.js
  - errors.js
  - four-oh-four.js
  - handle-request.js
  - head-route.js
  - hooks.js
  - initial-config-validation.js
  - logger-factory.js
  - logger-pino.js
  - noop-set.js
  - plugin-override.js
  - plugin-utils.js
  - promise.js
  - reply.js
  - req-id-gen-factory.js
  - request.js
  - route.js
  - schema-controller.js
  - schemas.js
  - server.js
  - symbols.js
  - validation.js
  - warnings.js
  - wrap-thenable.js
- package.json
- scripts/
  - validate-ecosystem-links.js
- test/
  - 404s.test.js
  - 500s.test.js
  - allow-unsafe-regex.test.js
  - als.test.js
  - async-await.test.js
  - async-dispose.test.js
  - async_hooks.test.js
  - body-limit.test.js
  - buffer.test.js
  - build-certificate.js
  - build/
  - bundler/
  - case-insensitive.test.js
  - chainable.test.js
  - child-logger-factory.test.js
  - client-timeout.test.js
  - close-pipelining.test.js
  - close.test.js
  - conditional-pino.test.js
  - connection-timeout.test.js
  - constrained-routes.test.js
  - content-length.test.js
  - content-parser.test.js
  - content-type.test.js
  - context-config.test.js
  - custom-http-server.test.js
  - custom-parser-async.test.js
  - custom-parser.0.test.js
  - custom-parser.1.test.js
  - custom-parser.2.test.js
  - custom-parser.3.test.js
  - custom-parser.4.test.js
  - custom-parser.5.test.js
  - custom-querystring-parser.test.js
  - decorator.test.js
  - delete.test.js
  - diagnostics-channel/
  - encapsulated-child-logger-factory.test.js
  - encapsulated-error-handler.test.js
  - esm/
  - fastify-instance.test.js
  - find-route.test.js
  - fluent-schema.test.js
  - genReqId.test.js
  - handler-context.test.js
  - handler-timeout.test.js
  - has-route.test.js
  - header-overflow.test.js
  - helper.js
  - hooks-async.test.js
  - hooks.on-listen.test.js
  - hooks.on-ready.test.js
  - hooks.test.js
  - http-methods/
  - http2/
  - https/
  - imports.test.js
  - inject.test.js
  - input-validation.js
  - internals/
  - issue-4959.test.js
  - keep-alive-timeout.test.js
  - listen.1.test.js
  - listen.2.test.js
  - listen.3.test.js
  - listen.4.test.js
  - listen.5.test.js
  - logger/
  - max-requests-per-socket.test.js
  - middleware.test.js
  - noop-set.test.js
  - nullable-validation.test.js
  - options.error-handler.test.js
  - options.test.js
  - output-validation.test.js
  - patch.error-handler.test.js
  - patch.test.js
  - plugin.1.test.js
  - plugin.2.test.js
  - plugin.3.test.js
  - plugin.4.test.js
  - plugin.helper.js
  - plugin.name.display.js
  - post-empty-body.test.js
  - pretty-print.test.js
  - promises.test.js
  - proto-poisoning.test.js
  - put.error-handler.test.js
  - put.test.js
  - register.test.js
  - reply-code.test.js
  - reply-early-hints.test.js
  - reply-error.test.js
  - reply-trailers.test.js
  - reply-web-stream-locked.test.js
  - request-error.test.js
  - request-header-host.test.js
  - request-id.test.js
  - request-media-type.test.js
  - request-port.test.js
  - request-timeout.test.js
  - route-hooks.test.js
  - route-prefix.test.js
  - route-shorthand.test.js
  - route.1.test.js
  - route.2.test.js
  - route.3.test.js
  - route.4.test.js
  - route.5.test.js
  - route.6.test.js
  - route.7.test.js
  - route.8.test.js
  - router-options.test.js
  - same-shape.test.js
  - schema-examples.test.js
  - schema-feature.test.js
  - schema-serialization.test.js
  - schema-special-usage.test.js
  - schema-validation.test.js
  - scripts/
  - serialize-response.test.js
  - server.test.js
  - set-error-handler.test.js
  - skip-reply-send.test.js
  - stream-serializers.test.js
  - stream.1.test.js
  - stream.2.test.js
  - stream.3.test.js
  - stream.4.test.js
  - stream.5.test.js
  - sync-routes.test.js
  - throw.test.js
  - toolkit.js
  - trust-proxy.test.js
  - type-provider.test.js
  - types/
  - upgrade.test.js
  - url-rewriting.test.js
  - use-semicolon-delimiter.test.js
  - validation-error-handling.test.js
  - versioned-routes.test.js
  - web-api.test.js
  - wrap-thenable.test.js
- types/
  - content-type-parser.d.ts
  - context.d.ts
  - errors.d.ts
  - hooks.d.ts
  - instance.d.ts
  - logger.d.ts
  - plugin.d.ts
  - register.d.ts
  - reply.d.ts
  - request.d.ts
  - route.d.ts
  - schema.d.ts
  - server-factory.d.ts
  - type-provider.d.ts
  - utils.d.ts
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "fastify",
  "version": "5.8.5",
  "description": "Fast and low overhead web framework, for Node.js",
  "main": "fastify.js",
  "type": "commonjs",
  "types": "fastify.d.ts",
  "scripts": {
    "bench": "branchcmp -r 2 -g -s \"npm run benchmark\"",
    "benchmark": "concurrently -k -s first \"node ./examples/benchmark/simple.js\" \"autocannon -c 100 -d 30 -p 10 localhost:3000/\"",
    "benchmark:parser": "concurrently -k -s first \"node ./examples/benchmark/parser.js\" \"autocannon -c 100 -d 30 -p 10 -i ./examples/benchmark/body.json -H \"content-type:application/jsoff\" -m POST localhost:3000/\"",
    "benchmark:parser:error": "concurrently -k -s first \"node ./examples/benchmark/parser.js\" \"autocannon -c 100 -d 30 -p 10 -i ./examples/benchmark/body.json -H \"content-type:application/jsoff\" -H \"content-length:123\" -m POST localhost:3000/\"",
    "build:validation": "node build/build-error-serializer.js && node build/build-validation.js",
    "build:sync-version": "node build/sync-version.js",
    "coverage": "c8 --reporter html borp --reporter=@jsumners/line-reporter",
    "coverage:ci-check-coverage": "borp --reporter=@jsumners/line-reporter --coverage --check-coverage --lines 100",
    "lint": "npm run lint:eslint",
    "lint:fix": "eslint --fix",
    "lint:markdown": "markdownlint-cli2",
    "lint:eslint": "eslint",
    "prepublishOnly": "cross-env PREPUBLISH=true borp --reporter=@jsumners/line-reporter && npm run test:validator:integrity && npm run build:sync-version",
    "test": "npm run lint && npm run unit && npm run test:typescript",
    "test:ci": "npm run unit && npm run test:typescript",
    "test:report": "npm run lint && npm run unit:report && npm run test:typescript",
    "test:validator:integrity": "npm run build:validation && git diff --quiet --ignore-all-space --ignore-blank-lines --ignore-cr-at-eol lib/error-serializer.js && git diff --quiet --ignore-all-space --ignore-blank-lines --ignore-cr-at-eol lib/config-validator.js",
    "test:typescript": "tsc test/types/import.ts --target es2022 --moduleResolution node16 --module node16 --noEmit && tsd",
    "test:watch": "npm run unit -- --watch --coverage-report=none --reporter=terse",
    "unit": "borp",
    "unit:report": "c8 --reporter html borp --reporter=@jsumners/line-reporter",
    "citgm": "borp --reporter=@jsumners/line-reporter --coverage --check-coverage --concurrency=1"
  },
  "repository": {
    "type": "git",
    "url": "git+https://github.com/fastify/fastify.git"
  },
  "keywords": [
    "web",
    "framework",
    "json",
    "schema",
    "open",
    "api"
  ],
  "author": "Matteo Collina <hello@matteocollina.com>",
  "contributors": [
    {
      "name": "Tomas Della Vedova",
      "url": "http://delved.org",
      "author": true
    },
    {
      "name": "Tommaso Allevi",
      "email": "tomallevi@gmail.com"
    },
    {
      "name": "Ethan Arrowood",
      "url": "https://github.com/Ethan-Arrowood",
      "email": "ethan.arrowood@gmail.com"
    },
    {
      "name": "Dustin Deus",
      "url": "http://starptech.de",
      "email": "deusdustin@gmail.com"
    },
    {
      "name": "Ayoub El Khattabi",
      "url": "https://github.com/AyoubElk",
      "email": "elkhattabi.ayoub@gmail.com"
    },
    {
      "name": "Rafael Gonzaga",
      "email": "rafael.nunu@hotmail.com",
      "url": "https://github.com/rafaelgss"
    },
    {
      "name": "Trivikram Kamat",
      "url": "http://trivikr.github.io",
      "email": "trivikr.dev@gmail.com"
    },
    {
      "name": "Luciano Mammino",
      "url": "https://loige.co"
    },
    {
      "name": "Cemre Mengu",
      "email": "cemremengu@gmail.com"
    },
    {
      "name": "Evan Shortiss",
      "email": "evanshortiss@gmail.com"
    },
    {
      "name": "Maksim Sinik",
      "url": "https://maksim.dev"
    },
    {
      "name": "Manuel Spigolon",
      "email": "behemoth89@gmail.com"
    },
    {
      "name": "James Sumners",
      "url": "https://james.sumners.info"
    },
    {
      "name": "Denis Fäcke",
      "url": "https://github.com/SerayaEryn"
    },
    {
      "name": "Igor Savin",
      "email": "kibertoad@gmail.com",
      "url": "https://github.com/kibertoad"
    },
    {
      "name": "Vincent Le Goff",
      "email": "vince.legoff@gmail.com",
      "url": "https://github.com/zekth"
    },
    {
      "name": "Luis Orbaiceta",
      "email": "luisorbaiceta@gmail.com",
      "url": "https://luisorbaiceta.com"
    },
    {
      "name": "Carlos Fuentes",
      "email": "me@metcoder.dev",
      "url": "https://metcoder.dev"
    },
    {
      "name": "Gürgün Dayıoğlu",
      "email": "hey@gurgun.day",
      "url": "https://heyhey.to/G"
    },
    {
      "name": "Aras Abbasi",
      "email": "aras.abbasi@gmail.com"
    },
    {
      "name": "Frazer Smith",
      "email": "frazer.dev@icloud.com",
      "url": "https://github.com/fdawgs"
    },
    {
      "name": "KaKa Ng",
      "email": "kaka@kakang.dev",
      "url": "https://github.com/climba03003"
    },
    {
      "name": "Jean Michelet",
      "email": "jean.antoine.michelet@gmail.com",
      "url": "https://github.com/jean-michelet"
    }
  ],
  "license": "MIT",
  "bugs": {
    "url": "https://github.com/fastify/fastify/issues"
  },
  "homepage": "https://fastify.dev/",
  "funding": [
    {
      "type": "github",
      "url": "https://github.com/sponsors/fastify"
    },
    {
      "type": "opencollective",
      "url": "https://opencollective.com/fastify"
    }
  ],
  "devDependencies": {
    "@jsumners/line-reporter": "^1.0.1",
    "@sinonjs/fake-timers": "^11.2.2",
    "@stylistic/eslint-plugin": "^5.1.0",
    "@stylistic/eslint-plugin-js": "^4.1.0",
    "@types/node": "^25.0.3",
    "ajv": "^8.12.0",
    "ajv-errors": "^3.0.0",
    "ajv-formats": "^3.0.1",
    "ajv-i18n": "^4.2.0",
    "ajv-merge-patch": "^5.0.1",
    "autocannon": "^8.0.0",
    "borp": "^1.0.0",
    "branch-comparer": "^1.1.0",
    "concurrently": "^9.1.2",
    "cross-env": "^10.0.0",
   
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Fastify is an OPEN Open Source Project

## What?

Individuals making significant and valuable contributions are given
commit-access to the project to contribute as they see fit. This project is more
like an open wiki than a standard guarded open source project.

See our [informal contributing guide](./docs/Guides/Contributing.md) for more
details on contributing to this project.

### I want to be a collaborator!

If you think you meet the above criteria and we have not invited you yet, we are
sorry! Feel free to reach out to a [Lead
Maintainer](https://github.com/fastify/fastify#team) privately with a few links
to your valuable contributions. Read the [GOVERNANCE](GOVERNANCE.md) to get more
information.

## Rules

There are a few basic ground rules for contributors:

1. **No `--force` pushes** on `main` or modifying the Git history in any way
   after a PR has been merged.
1. **Non-main branches** ought to be used for ongoing work.
1. **External API changes and significant modifications** ought to be subject to
   an **internal pull request** to solicit feedback from other contributors.
1. Internal pull requests to solicit feedback are *encouraged* for any other
   non-trivial contribution but are left to the discretion of the contributor.
1. Contributors should attempt to adhere to the prevailing code style.
1. At least two contributors, or one core member, must approve pull requests
   before merging.
1. All integrated CI services must be green before a pull request can be merged.
1. A lead maintainer must merge SemVer-major changes in this repository.
1. If it is not possible to reach a consensus in a pull request, the decision
   is left to the lead maintainer's team.
1. Pure-AI contributions with no human in the loop are not welcome. Pull
requests ***MUST*** be opened by a human. Pull requests opened by bots not
managed by the Fastify organization will result in the bot being banned
from the organization.

### Fastify previous versions

Every version of Fastify has its own branch. All Fastify related
changes should be based on the corresponding branch.

We have a [Long Term Support](./docs/Reference/LTS.md) policy that defines
the organization's efforts for each Fastify's version.

|Version|Branch|
|-------|------|
**v1.x**|[branch 1.x](https://github.com/fastify/fastify/tree/1.x)|
**v2.x**|[branch 2.x](https://github.com/fastify/fastify/tree/2.x)|
**v3.x**|[branch 3.x](https://github.com/fastify/fastify/tree/3.x)|
**v4.x**|[branch 4.x](https://github.com/fastify/fastify/tree/4.x)|

## Releases

Declaring formal releases remains the prerogative of the lead maintainers. Do
not bump version numbers in pull requests.

## Plugins

Contributors to Fastify plugins must follow the same rules as the main Fastify repository,
 with a few adjustments:

1. Any member can publish a release.
1. The plugin version must follow the [semver](https://semver.org/)
   specification.
1. The Node.js compatibility must match with Fastify's main branch.
1. The new release must have the changelog information stored in the GitHub
     release. For this we suggest adopting a tool like
     [`releasify`](https://github.com/fastify/releasify) to achieve this.
1. PR opened by bots (like Dependabot) can be merged if the CI is green and the
   Node.js versions supported are the same as the plugin.

## Changes to this arrangement

This is an experiment and feedback is welcome! This document may also be subject
to pull requests or changes by contributors where you believe you have something
valuable to add or change.

# Fastify Organization Structure

The Fastify structure is detailed in the [GOVERNANCE](GOVERNANCE.md) document.

### Onboarding Collaborators

Welcome to the team! We are happy to have you. Before you start, please complete
the following tasks:
1. Set up 2 factor authentication for GitHub and NPM
    - [GitHub
    2FA](https://docs.github.com/en/authentication/securing-your-account-with-two-factor-authentication-2fa)
    - [NPM 2FA](https://docs.npmjs.com/about-two-factor-authentication/)
2. Choose which team to join *(more than one is ok!)* based on how you want to
   help.
    - Core team: maintains core Fastify and its documentation
    - Plugins team: maintains Fastify's plugins and its ecosystem
3. Open a pull request to
   [`fastify/fastify:HEAD`](https://github.com/fastify/fastify/pulls) that adds
   your name, username, and email to the team you have chosen in the
   [README.md](./README.md) and [package.json](./package.json) *(if you are part
   of the core team)* files. The member lists are sorted alphabetically by last
   name; make sure to add your name in the proper order.
4. Open a pull request to
   [`fastify/website:HEAD`](https://github.com/fastify/website/pulls) adding
   yourself to the
   [team.yml](https://github.com/fastify/website/blob/HEAD/static/data/team.yml)
   file. This list is also sorted alphabetically so make sure to add your name
   in the proper order. Use your GitHub profile icon for the `picture:` field.
5. Read the [pinned announcements](https://github.com/orgs/fastify/discussions/categories/announcements)
   to be updated with the organization’s news.
6. The person who does the onboarding must open a pull request to
   [`fastify/org-admin`](https://github.com/fastify/org-admin?tab=readme-ov-file#org-admin)
   so an admin can add the new member to the
   [npm org](https://www.npmjs.com/org/fastify) and the GitHub Team,
   so that the new joiner can help maintain the official plugins.
8. Optionally, the person can be added as an Open Collective member
   by the lead team.

### Offboarding Collaborators

We are thankful to you and we are really glad to have worked with you. We'd be
really happy to see you here again if you want to come back, but for now the
person that did the onboarding must:
1. Ask the collaborator if they want to stay or not.
1. If the collaborator can't work with us anymore, they should:
  1. Open a pull request to
     [`fastify/fastify:HEAD`](https://github.com/fastify/fastify/pulls) and move
     themselves to the *Past Collaborators* section.
  2. Open a pull request to
     [`fastify/website:HEAD`](https://github.com/fastify/website/pulls) and move
     themselves to the *Past Collaborators* section in the
     [team.yml](https://github.com/fastify/website/blob/HEAD/static/data/team.yml)
     file.

The person that did the onboarding must:
1. If the collaborator does not reply to the ping in a reasonable time, open the
   pull requests described above.
2. Open a pull request to [`fastify/org-admin`](https://github.com/fastify/org-admin?tab=readme-ov-file#org-admin)
   so an admin will:
  1. Remove the collaborator from the Fastify teams on GitHub.
  2. Remove the collaborator from the [npm
   org](https://www.npmjs.com/org/fastify).
  3. Remove the collaborator from the Azure team.
  4. Remove the collaborator from the Open Collective members.

-----------------------------------------

<a id="developers-certificate-of-origin"></a>
## Developer's Certificate of Origin 1.1

By making a contribution to this project, I certify that:

* (a) The contribution was created in whole or in part by me and I have the
  right to submit it under the open source license indicated in the file; or

* (b) The contribution is based upon previous work that, to the best of my
  knowledge, is covered under an appropriate open source license and I have the
  right under that license to submit that work with modifications, whether
  created in whole or in part by me, under the same open source license (unless
  I am permitted to submit under a different license), as indicated in the file;
  or

* (c) The contribution was provided directly to me by some other person who
  certified (a), (b) or (c) and I have not modified it.

* (d) I understand and agree that this project and the contribution are public
  and that a record of the contribution (including all personal information I
  submit with it, including my sign-off) is maintained indefinitely and may be
  redistributed consistent with this project or the open source license(s)
  involved.

```

### Source: `README.md`
```markdown
<div align="center"> <a href="https://fastify.dev/">
    <img
      src="https://github.com/fastify/graphics/raw/HEAD/fastify-landscape-outlined.svg"
      width="650"
      height="auto"
    />
  </a>
</div>

<div align="center">

[![CI](https://github.com/fastify/fastify/actions/workflows/ci.yml/badge.svg?branch=main)](https://github.com/fastify/fastify/actions/workflows/ci.yml)
[![Package Manager
CI](https://github.com/fastify/fastify/actions/workflows/package-manager-ci.yml/badge.svg?branch=main)](https://github.com/fastify/fastify/actions/workflows/package-manager-ci.yml)
[![Web
site](https://github.com/fastify/fastify/actions/workflows/website.yml/badge.svg?branch=main)](https://github.com/fastify/fastify/actions/workflows/website.yml)
[![neostandard javascript style](https://img.shields.io/badge/code_style-neostandard-brightgreen?style=flat)](https://github.com/neostandard/neostandard)
[![CII Best Practices](https://bestpractices.coreinfrastructure.org/projects/7585/badge)](https://bestpractices.coreinfrastructure.org/projects/7585)

</div>

<div align="center">

[![NPM
version](https://img.shields.io/npm/v/fastify.svg?style=flat)](https://www.npmjs.com/package/fastify)
[![NPM
downloads](https://img.shields.io/npm/dm/fastify.svg?style=flat)](https://www.npmjs.com/package/fastify)
[![Security Responsible
Disclosure](https://img.shields.io/badge/Security-Responsible%20Disclosure-yellow.svg)](https://github.com/fastify/fastify/blob/main/SECURITY.md)
[![Discord](https://img.shields.io/discord/725613461949906985)](https://discord.gg/fastify)
[![Contribute with Gitpod](https://img.shields.io/badge/Contribute%20with-Gitpod-908a85?logo=gitpod&color=blue)](https://gitpod.io/#https://github.com/fastify/fastify)
[![Open Collective backers and sponsors](https://img.shields.io/opencollective/all/fastify)](https://github.com/sponsors/fastify#sponsors)

</div>

<br />

An efficient server implies a lower cost of the infrastructure, better
responsiveness under load, and happy users. How can you efficiently handle the
resources of your server, knowing that you are serving the highest number of
requests possible, without sacrificing security validations and handy
development?

Enter Fastify. Fastify is a web framework highly focused on providing the best
developer experience with the least overhead and a powerful plugin architecture.
It is inspired by Hapi and Express and as far as we know, it is one of the
fastest web frameworks in town.

The `main` branch refers to the Fastify `v5` release.
Check out the [`4.x` branch](https://github.com/fastify/fastify/tree/4.x) for `v4`.

### Table of Contents

 - [Quick start](#quick-start)
 - [Install](#install)
 - [Example](#example)
 - [Core features](#core-features)
 - [Benchmarks](#benchmarks)
 - [Documentation](#documentation)
 - [Ecosystem](#ecosystem)
 - [Support](#support)
 - [Team](#team)
 - [Hosted by](#hosted-by)
 - [License](#license)


### Quick start

Create a folder and make it your current working directory:

```sh
mkdir my-app
cd my-app
```

Generate a fastify project with `npm init`:

```sh
npm init fastify
```

Install dependencies:

```sh
npm i
```

To start the app in dev mode:

```sh
npm run dev
```

For production mode:

```sh
npm start
```

Under the hood `npm init` downloads and runs [Fastify
Create](https://github.com/fastify/create-fastify), which in turn uses the
generate functionality of [Fastify CLI](https://github.com/fastify/fastify-cli).


### Install

To install Fastify in an existing project as a dependency:

```sh
npm i fastify
```

### Example

```js
// Require the framework and instantiate it

// ESM
import Fastify from 'fastify'

const fastify = Fastify({
  logger: true
})
// CommonJs
const fastify = require('fastify')({
  logger: true
})

// Declare a route
fastify.get('/', (request, reply) => {
  reply.send({ hello: 'world' })
})

// Run the server!
fastify.listen({ port: 3000 }, (err, address) => {
  if (err) throw err
  // Server is now listening on ${address}
})
```

With async-await:

```js
// ESM
import Fastify from 'fastify'

const fastify = Fastify({
  logger: true
})
// CommonJs
const fastify = require('fastify')({
  logger: true
})

fastify.get('/', async (request, reply) => {
  reply.type('application/json').code(200)
  return { hello: 'world' }
})

fastify.listen({ port: 3000 }, (err, address) => {
  if (err) throw err
  // Server is now listening on ${address}
})
```

Do you want to know more? Head to the <a
href="./docs/Guides/Getting-Started.md"><code><b>Getting Started</b></code></a>.
If you learn best by reading code, explore the official [demo](https://github.com/fastify/demo).

> ## Note
> `.listen` binds to the local host, `localhost`, interface by default
> (`127.0.0.1` or `::1`, depending on the operating system configuration). If
> you are running Fastify in a container (Docker,
> [GCP](https://cloud.google.com/), etc.), you may need to bind to `0.0.0.0`. Be
> careful when listening on all interfaces; it comes with inherent
> [security
> risks](https://web.archive.org/web/20170711105010/https://snyk.io/blog/mongodb-hack-and-secure-defaults/).
> See [the documentation](./docs/Reference/Server.md#listen) for more
> information.

### Core features

- **Highly performant:** as far as we know, Fastify is one of the fastest web
  frameworks in town, depending on the code complexity we can serve up to 76+
  thousand requests per second.
- **Extensible:** Fastify is fully extensible via its hooks, plugins, and
  decorators.
- **Schema-based:** even if it is not mandatory we recommend using [JSON
  Schema](https://json-schema.org/) to validate your routes and serialize your
  outputs. Internally Fastify compiles the schema in a highly performant
  function.
- **Logging:** logs are extremely important but are costly; we chose the best
  logger to almost remove this cost, [Pino](https://github.com/pinojs/pino)!
- **Developer friendly:** the framework is built to be very expressive and help
  developers in their daily use without sacrificing performance and
  security.

### Benchmarks

__Machine:__ EX41S-SSD, Intel Core i7, 4Ghz, 64GB RAM, 4C/8T, SSD.

__Method__: `autocannon -c 100 -d 40 -p 10 localhost:3000` * 2, taking the
second average

| Framework          | Version                    | Router?      |  Requests/sec |
| :----------------- | :------------------------- | :----------: | ------------: |
| Express            | 4.17.3                     | &#10003;     | 14,200        |
| hapi               | 20.2.1                     | &#10003;     | 42,284        |
| Restify            | 8.6.1                      | &#10003;     | 50,363        |
| Koa                | 2.13.0                     | &#10007;     | 54,272        |
| **Fastify**        | **4.0.0**                  | **&#10003;** | **77,193**    |
| -                  |                            |              |               |
| `http.Server`      | 16.14.2	                  | &#10007;     | 74,513        |

These benchmarks taken using https://github.com/fastify/benchmarks. This is a
synthetic "hello world" benchmark that aims to evaluate the framework overhead.
The overhead that each framework has on your application depends on your
application. You should __always__ benchmark if performance matters to you.

## Documentation
* [__`Getting Started`__](./docs/Guides/Getting-Started.md)
* [__`Guides`__](./docs/Guides/Index.md)
* [__`Server`__](./docs/Reference/Server.md)
* [__`Routes`__](./docs/Reference/Routes.md)
* [__`Encapsulation`__](./docs/Reference/Encapsulation.md)
* [__`Logging`__](./docs/Reference/Logging.md)
* [__`Middleware`__](./docs/Reference/Middleware.md)
* [__`Hooks`__](./docs/Reference/Hooks.md)
* [__`Decorators`__](./docs/Reference/Decorators.md)
* [__`Validation and Serialization`__](./docs/Reference/Validation-and-Serialization.md)
* [__`Fluent Schema`__](./docs/Guides/Fluent-Schema.md)
* [__`Lifecycle`__](./docs/Reference/Lifecycle.md)
* [__`Reply`__](./docs/Reference/Reply.md)
* [__`Request`__](./docs/Reference/Request.md)
* [__`Errors`__](./docs/Reference/Errors.md)
* [__`Content Type Parser`__](./docs/Reference/ContentTypeParser.md)
* [__`Plugins`__](./docs/Reference/Plugins.md)
* [__`Testing`__](./docs/Guides/Testing.md)
* [__`Benchmarking`__](./docs/Guides/Benchmarking.md)
* [__`How to write a good plugin`__](./docs/Guides/Write-Plugin.md)
* [__`Plugins Guide`__](./docs/Guides/Plugins-Guide.md)
* [__`HTTP2`__](./docs/Reference/HTTP2.md)
* [__`Long Term Support`__](./docs/Reference/LTS.md)
* [__`TypeScript and types support`__](./docs/Reference/TypeScript.md)
* [__`Serverless`__](./docs/Guides/Serverless.md)
* [__`Recommendations`__](./docs/Guides/Recommendations.md)

## Ecosystem

- [Core](./docs/Guides/Ecosystem.md#core) - Core plugins maintained by the
  _Fastify_ [team](#team).
- [Community](./docs/Guides/Ecosystem.md#community) - Community-supported
  plugins.
- [Live Examples](https://github.com/fastify/example) - Multirepo with a broad
  set of real working examples.
- [Discord](https://discord.gg/D3FZYPy) - Join our discord server and chat with
  the maintainers.

## Support
Please visit [Fastify help](https://github.com/fastify/help) to view prior
support issues and to ask new support questions.

Version 3 of Fastify and lower are EOL and will not receive any security or bug
fixes.

Fastify's partner, HeroDevs, provides commercial security fixes for all
unsupported versions at [https://herodevs.com/support/fastify-nes][hd-link].
Fastify's supported version matrix is available in the
[Long Term Support][lts-link] documentation.

## Contributing

Whether reporting bugs, discussing improvements and new ideas, or writing code,
we welcome contributions from anyone and everyone. Please read the [CONTRIBUTING](./CONTRIBUTING.md)
guidelines before submitting pull requests.

## Team

_Fastify_ is the result of the work of a great community. Team members are
listed in alphabetical order.

**Lead Maintainers:**
* [__Matteo Collina__](https://github.com/mcollina),
  <https://x.com/matteocollina>, <https://www.npmjs.com/~matteo.collina>
* [__Tomas Della Vedova__](https://github.com/delvedor),
  <https://x.com/delvedor>, <https://www.npmjs.com/~delvedor>
* [__KaKa Ng__](https://github.com/climba03003),
  <https://www.npmjs.com/~climba03003>
* [__Manuel Spigolon__](https://github.com/eomm),
  <https://x.com/manueomm>, <https://www.npmjs.com/~eomm>
* [__James Sumners__](https://github.com/jsumners),
  <https://x.com/jsumners79>, <https://www.npmjs.com/~jsumners>

### Fastify Core team
* [__Aras Abbasi__](https://github.com/uzlopak),
  <https://www.npmjs.com/~uzlopak>
* [__Harry Brundage__](https://github.com/airhorns/),
  <https://x.com/harrybrundage>, <https://www.npmjs.com/~airhorns>
* [__Matteo Collina__](https://github.com/mcollina),
  <https://x.com/matteocollina>, <https://www.npmjs.com/~matteo.collina>
* [__Gürgün Dayıoğlu__](https://github.com/gurgunday),
  <https://www.npmjs.com/~gurgunday>
* [__Tomas Della Vedova__](https://github.com/delvedor),
  <https://x.com/delvedor>, <https://www.npmjs.com/~delvedor>
* [__Carlos Fuentes__](https://github.com/metcoder95),
  <https://x.com/metcoder95>, <https://www.npmjs.com/~metcoder95>
* [__Vincent Le Goff__](https://github.com/zekth)
* [__Luciano Mammino__](https://github.com/lmammino),
  <https://x.com/loige>, <https://www.npmjs.com/~lmammino>
* [__Jean Michelet__](https://github.com/jean-michelet),
  <https://www.npmjs.com/~jean-michelet>
* [__KaKa Ng__](https://github.com/climba03003),
  <https://www.npmjs.com/~climba03003>
* [__Luis Orbaiceta__](https://github.com/luisorbaiceta),
  <https://x.com/luisorbai>, <https://www.npmjs.com/~luisorbaiceta>
* [__Maksim Sinik__](https://github.com/fox1t),
  <https://x.com/maksimsinik>, <https://www.npmjs.com/~fox1t>
* [__Manuel Spigolon__](https://github.com/eomm),
  <https://x.com/manueomm>, <https://www.npmjs.com/~eomm>
* [__James Sumners__](https://github.com/jsumners),
  <https://x.com/jsumners79>, <https://www.npmjs.com/~jsumners>

### Fastify Plugins team
* [__Harry Brundage__](https://github.com/airhorns/),
  <https://x.com/harrybrundage>, <https://www.npmjs.com/~airhorns>
* [__Simone Busoli__](https://github.com/simoneb),
  <https://x.com/simonebu>, <https://www.npmjs.com/~simoneb>
* [__Dan Castillo__](https://github.com/dancastillo),
  <https://www.npmjs.com/~dancastillo>
* [__Matteo Collina__](https://github.com/mcollina),
  <https://x.com/matteocollina>, <https://www.npmjs.com/~matteo.collina>
* [__Gürgün Dayıoğlu__](https://github.com/gurgunday),
  <https://www.npmjs.com/~gurgunday>
* [__Tomas Della Vedova__](https://github.com/delvedor),
  <https://x.com/delvedor>, <https://www.npmjs.com/~delvedor>
* [__Carlos Fuentes__](https://github.com/metcoder95),
  <https://x.com/metcoder95>, <https://www.npmjs.com/~metcoder95>
* [__Vincent Le Goff__](https://github.com/zekth)
* [__Jean Michelet__](https://github.com/jean-michelet),
  <https://www.npmjs.com/~jean-michelet>
* [__KaKa Ng__](https://github.com/climba03003),
  <https://www.npmjs.com/~climba03003>
* [__Maksim Sinik__](https://github.com/fox1t),
  <https://x.com/maksimsinik>, <https://www.npmjs.com/~fox1t>
* [__Frazer Smith__](https://github.com/Fdawgs), <https://www.npmjs.com/~fdawgs>
* [__Manuel Spigolon__](https://github.com/eomm),
  <https://x.com/manueomm>, <https://www.npmjs.com/~eomm>
* [__Antonio Tripodi__](https://github.com/Tony133), <https://www.npmjs.com/~tony133>

### Emeritus Contributors
Great contributors to a specific area of the Fastify ecosystem will be invited
to join this group by Lead Maintainers when they decide to step down from the
active contributor's group.

* [__Tommaso Allevi__](https://github.com/allevo),
  <https://x.com/allevitommaso>, <https://www.npmjs.com/~allevo>
* [__Ethan Arrowood__](https://github.com/Ethan-Arrowood/),
  <https://x.com/arrowoodtech>, <https://www.npmjs.com/~ethan_arrowood>
* [__Çağatay Çalı__](https://github.com/cagataycali),
  <https://x.com/cagataycali>, <https://www.npmjs.com/~cagataycali>
* [__David Mark Clements__](https://github.com/davidmarkclements),
  <https://x.com/davidmarkclem>,
  <https://www.npmjs.com/~davidmarkclements>
* [__dalisoft__](https://github.com/dalisoft), <https://x.com/dalisoft>,
  <https://www.npmjs.com/~dalisoft>
* [__Dustin Deus__](https://github.com/StarpTech),
  <https://x.com/dustindeus>, <https://www.npmjs.com/~starptech>
* [__Denis Fäcke__](https://github.com/SerayaEryn),
  <https://x.com/serayaeryn>, <https://www.npmjs.com/~serayaeryn>
* [__Rafael Gonzaga__](https://github.com/rafaelgss),
  <https://x.com/_rafaelgss>, <https://www.npmjs.com/~rafaelgss>
* [__Trivikram Kamat__](https://github.com/trivikr),
  <https://x.com/trivikram>, <https://www.npmjs.com/~trivikr>
* [__Ayoub El Khattabi__](https://github.com/AyoubElk),
  <https://x.com/ayoubelkh>, <https://www.npmjs.com/~ayoubelk>
* [__Cemre Mengu__](https://github.com/cemremengu),
  <https://x.com/cemremengu>, <https://www.npmjs.com/~cemremengu>
* [__S
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
