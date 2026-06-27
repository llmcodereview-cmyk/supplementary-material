# Technical System Context: mastodon/mastodon

**Repository URL:** https://github.com/mastodon/mastodon
**Primary Language:** Ruby
**Description:** Your self-hosted, globally interconnected microblogging community

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .annotaterb.yml
- .browserslistrc
- .buildpacks
- .devcontainer/
  - Dockerfile
  - codespaces/
  - compose.yaml
  - devcontainer.json
  - welcome-message.txt
- .dockerignore
- .editorconfig
- .env.development
- .env.production.sample
- .env.test
- .env.vagrant
- .foreman
- .gitattributes
- .github/
  - .well-known/
  - ISSUE_TEMPLATE/
  - actions/
  - codecov.yml
  - renovate.json5
  - stale.yml
  - workflows/
- .gitignore
- .haml-lint.yml
- .husky/
  - pre-commit
- .nvmrc
- .oxfmtrc.json
- .rspec
- .rubocop.yml
- .rubocop/
  - custom.yml
  - i18n.yml
  - layout.yml
  - metrics.yml
  - naming.yml
  - rails.yml
  - rspec.yml
  - rspec_rails.yml
  - strict.yml
  - style.yml
- .rubocop_todo.yml
- .ruby-gemset
- .ruby-version
- .slugignore
- .storybook/
  - main.ts
  - manager.ts
  - modes.ts
  - preview-body.html
  - preview-head.html
  - preview.tsx
  - static/
  - storybook-theme.ts
  - storybook.d.ts
  - styles.css
- .watchmanconfig
- .yarn/
  - .gitkeep
- .yarnrc.yml
- AUTHORS.md
- Aptfile
- CHANGELOG.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Dockerfile
- FEDERATION.md
- Gemfile
- Gemfile.lock
- LICENSE
- Procfile
- Procfile.dev
- README.md
- Rakefile
- SECURITY.md
- Vagrantfile
- app.json
- app/
  - chewy/
  - controllers/
  - helpers/
  - inputs/
  - javascript/
  - lib/
  - mailers/
  - models/
  - policies/
  - presenters/
  - serializers/
  - services/
  - validators/
  - views/
  - workers/
- bin/
  - brakeman
  - bundler-audit
  - dev
  - flatware
  - haml-lint
  - heroku-web
  - i18n-tasks
  - prometheus_exporter
  - rails
  - rake
  - retry
  - rspec
  - rubocop
  - setup
  - tootctl
  - update
  - vite
  - yarn
- chart/
  - README.md
- config.ru
- config/
  - application.rb
  - boot.rb
  - brakeman.yml
  - cache_buster.yml
  - captcha.yml
  - database.yml
  - email.yml
  - environment.rb
  - environments/
  - formatjs-formatter.js
  - i18n-tasks.yml
  - initializers/
  - locales/
  - mastodon.yml
  - navigation.rb
  - omniauth.yml
  - pghero.yml
  - puma.rb
  - roles.yml
  - routes.rb
  - routes/
  - settings.yml
  - sidekiq.yml
  - templates/
  - themes.yml
  - translation.yml
  - vapid.yml
  - vite.json
  - vite/
- crowdin.yml
- db/
  - migrate/
  - post_migrate/
  - schema.rb
  - seeds.rb
  - seeds/
  - views/
- dist/
  - mastodon-prometheus-exporter.service
  - mastodon-sidekiq.service
  - mastodon-streaming.service
  - mastodon-streaming@.service
  - mastodon-web.service
  - nginx.conf
- docker-compose.yml
- docs/
  - DEVELOPMENT.md
  - hero-nodes.gif
- eslint.config.mjs
- jsconfig.json
- lib/
  - action_dispatch/
  - active_record/
  - assets/
  - chewy/
  - devise/
  - elasticsearch/
  - exceptions.rb
  - generators/
  - linter/
  - mastodon/
  - paperclip/
  - premailer_bundled_asset_strategy.rb
  - rails/
  - sanitize_ext/
  - simple_navigation/
  - tasks/
  - templates/
  - terrapin/
  - vite_ruby/
- lint-staged.config.js
- log/
  - .keep
- package.json
- priv-config
- public/
  - 500.html
  - avatars/
  - badge.png
  - embed.js
  - emoji/
  - headers/
  - loading.gif
  - loading.png
  - ocr/
  - oops.gif
  - oops.png
  - robots.txt
  - sounds/
  - sw.js
  - sw.js.map
  - web-push-icon_expand.png
  - web-push-icon_favourite.png
  - web-push-icon_reblog.png
- publiccode.yml
- scalingo.json
- spec/
  - chewy/
  - config/
  - configuration/
  - controllers/
  - fabrication/
  - fabricators/
  - fixtures/
  - flatware_helper.rb
  - generators/
  - helpers/
  - lib/
  - locales/
  - mailers/
  - models/
  - policies/
  - presenters/
  - rails_helper.rb
  - requests/
  - routing/
  - search/
  - serializers/
  - services/
  - spec_helper.rb
  - support/
  - system/
  - validators/
  - views/
  - workers/
- streaming/
  - .dockerignore
  - Dockerfile
  - database.js
  - errors.js
  - eslint.config.mjs
  - index.js
  - lint-staged.config.mjs
  - logging.js
  - metrics.js
  - package.json
  - redis.js
  - tsconfig.json
  - utils.js
- stylelint.config.js
- tsconfig.json
- vendor/
  - .keep
- vite.config.mts
- vitest.config.mts
- vitest.shims.d.ts
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "@mastodon/mastodon",
  "license": "AGPL-3.0-or-later",
  "packageManager": "yarn@4.14.1",
  "engines": {
    "node": ">=20"
  },
  "workspaces": [
    ".",
    "streaming"
  ],
  "scripts": {
    "dev": "vite dev",
    "build:development": "cross-env RAILS_ENV=development NODE_ENV=development vite build",
    "build:production": "cross-env RAILS_ENV=production NODE_ENV=production vite build",
    "fix:js": "eslint . --cache --fix",
    "fix:css": "stylelint --fix \"**/*.{css,scss}\"",
    "fix": "yarn fix:js && yarn fix:css",
    "format": "oxfmt",
    "format:check": "oxfmt --check",
    "i18n:extract": "formatjs extract 'app/javascript/**/*.{js,jsx,ts,tsx}' config/vite/plugin-sw-locales.ts --ignore '**/*.d.ts' --out-file app/javascript/mastodon/locales/en.json --format config/formatjs-formatter.js",
    "lint:js": "cd $INIT_CWD && eslint --cache --report-unused-disable-directives",
    "lint:css": "stylelint \"**/*.{css,scss}\"",
    "lint": "yarn lint:js && yarn lint:css",
    "postversion": "git push --tags",
    "postinstall": "test -d node_modules/husky && husky || echo \"husky is not installed\"",
    "start": "node ./streaming/index.js",
    "test": "yarn lint && yarn run typecheck && yarn test:js run",
    "test:js": "vitest --project=legacy-tests",
    "test:storybook": "vitest --project=storybook",
    "typecheck": "tsc --noEmit",
    "storybook": "storybook dev -p 6006",
    "build-storybook": "storybook build",
    "chromatic": "npx chromatic -d storybook-static",
    "msw:updateWorker": "msw init"
  },
  "repository": {
    "type": "git",
    "url": "https://github.com/mastodon/mastodon.git"
  },
  "private": true,
  "dependencies": {
    "@csstools/stylelint-formatter-github": "^2.0.0",
    "@dnd-kit/core": "^6.1.0",
    "@dnd-kit/modifiers": "^9.0.0",
    "@dnd-kit/sortable": "^10.0.0",
    "@dnd-kit/utilities": "^3.2.2",
    "@formatjs/intl-pluralrules": "^6.0.0",
    "@formatjs/unplugin": "^1.1.5",
    "@gamestdio/websocket": "^0.3.2",
    "@github/webauthn-json": "^2.1.1",
    "@optimize-lodash/rollup-plugin": "^6.0.0",
    "@react-spring/web": "^9.7.5",
    "@reduxjs/toolkit": "^2.0.1",
    "@rolldown/plugin-babel": "^0.2.2",
    "@use-gesture/react": "^10.3.1",
    "@vitejs/plugin-legacy": "^8.0.0",
    "@vitejs/plugin-react": "^6.0.0",
    "arrow-key-navigation": "^1.2.0",
    "async-mutex": "^0.5.0",
    "axios": "^1.4.0",
    "babel-plugin-transform-react-remove-prop-types": "^0.4.24",
    "blurhash": "^2.0.5",
    "classnames": "^2.3.2",
    "cocoon-js-vanilla": "^1.5.1",
    "color-blend": "^4.0.0",
    "core-js": "^3.30.2",
    "cross-env": "^10.0.0",
    "debug": "^4.4.1",
    "delegated-events": "^1.1.2",
    "detect-passive-events": "^2.0.3",
    "emoji-mart": "npm:emoji-mart-lazyload@latest",
    "emojibase": "^16.0.0",
    "emojibase-data": "^16.0.3",
    "emojibase-regex": "^16.0.0",
    "escape-html": "^1.0.3",
    "fast-glob": "^3.3.3",
    "fuzzysort": "^3.0.0",
    "history": "^4.10.1",
    "hoist-non-react-statics": "^3.3.2",
    "http-link-header": "^1.1.1",
    "idb": "^8.0.3",
    "immutable": "^4.3.0",
    "intl-messageformat": "^11.0.0",
    "js-yaml": "^4.1.0",
    "lande": "^1.0.10",
    "lodash": "^4.17.21",
    "marky": "^1.2.5",
    "path-complete-extname": "^1.0.0",
    "postcss-preset-env": "^11.0.0",
    "prop-types": "^15.8.1",
    "punycode": "^2.3.0",
    "react": "^18.2.0",
    "react-dom": "^18.2.0",
    "react-easy-crop": "^5.5.6",
    "react-helmet": "^6.1.0",
    "react-immutable-proptypes": "^2.2.0",
    "react-immutable-pure-component": "^2.2.2",
    "react-intl": "^10.0.0",
    "react-overlays": "^5.2.1",
    "react-redux": "^9.0.4",
    "react-redux-loading-bar": "^5.0.8",
    "react-router": "^5.3.4",
    "react-router-dom": "^5.3.4",
    "react-select": "^5.7.3",
    "react-sparklines": "^1.7.0",
    "react-textarea-autosize": "^8.4.1",
    "redux-immutable": "^4.0.0",
    "regenerator-runtime": "^0.14.0",
    "requestidlecallback": "^0.3.0",
    "rollup-plugin-gzip": "^4.2.0",
    "rollup-plugin-visualizer": "^7.0.1",
    "sass": "^1.62.1",
    "scroll-behavior": "^0.11.0",
    "stacktrace-js": "^2.0.2",
    "stringz": "^2.1.0",
    "substring-trie": "^1.0.2",
    "tesseract.js": "^7.0.0",
    "tiny-queue": "^0.2.1",
    "twitter-text": "3.1.0",
    "use-debounce": "^10.0.0",
    "vite": "^8.0.0",
    "vite-plugin-manifest-sri": "^0.2.0",
    "vite-plugin-pwa": "^1.2.0",
    "vite-plugin-svgr": "^5.0.0",
    "wicg-inert": "^3.1.2",
    "workbox-expiration": "^7.3.0",
    "workbox-routing": "^7.3.0",
    "workbox-strategies": "^7.3.0",
    "workbox-window": "^7.3.0"
  },
  "devDependencies": {
    "@eslint/js": "^9.39.2",
    "@formatjs/cli": "^6.1.1",
    "@storybook/addon-a11y": "^10.3.0",
    "@storybook/addon-docs": "^10.3.0",
    "@storybook/addon-vitest": "^10.3.0",
    "@storybook/react-vite": "^10.3.0",
    "@testing-library/dom": "^10.4.1",
    "@testing-library/react": "^16.3.0",
    "@types/debug": "^4",
    "@types/emoji-mart": "3.0.14",
    "@types/escape-html": "^1.0.2",
    "@types/hoist-non-react-statics": "^3.3.1",
    "@types/http-link-header": "^1.0.3",
    "@types/intl": "^1.2.0",
    "@types/js-yaml": "^4.0.5",
    "@types/lodash": "^4.14.195",
    "@types/object-assign": "^4.0.30",
    "@types/prop-types": "^15.7.5",
    "@types/punycode": "^2.1.0",
    "@types/react": "^18.2.7",
    "@types/react-dom": "^18.2.4",
    "@types/react-helmet": "^6.1.6",
    "@types/react-immutable-proptypes": "^2.1.0",
    "@types/react-router": "^5.1.20",
    "@types/react-router-dom": "^5.3.3",
    "@types/react-sparklines": "^1.7.2",
    "@types/react-test-renderer": "^18.0.0",
    "@types/redux-immutable": "^4.0.3",
    "@types/requestidlecallback": "^0.3.5",
    "@vitest/browser": "^4.1.0",
    "@vitest/browser-playwright": "^4.1.0",
    "@vitest/coverage-v8": "^4.1.0",
    "@vitest/ui": "^4.1.0",
    "chromatic": "^16.0.0",
    "eslint": "^9.39.2",
    "eslint-import-resolver-typescript": "^4.2.5",
    
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing

Thank you for considering contributing to Mastodon 🐘

You can contribute in the following ways:

- Finding and reporting bugs
- Translating the Mastodon interface into various languages
- Contributing code to Mastodon by fixing bugs or implementing features
- Improving the documentation

Please review the org-level [contribution guidelines] for high-level acceptance
criteria guidance and the [DEVELOPMENT] guide for environment-specific details.
You should also read the project's [AI Contribution Policy] to understand how we approach
AI-assisted contributions.

## API Changes and Additions

Any changes or additions made to the API should have an accompanying pull
request on our [documentation repository].

## Bug Reports

Bug reports and feature suggestions must use descriptive and concise titles and
be submitted to [GitHub Issues]. Please use the search function to make sure
there are not duplicate bug reports or feature requests.

## Security Issues

If you believe you have identified a security issue in Mastodon or our own apps,
check [SECURITY].

## Translations

Translations are community contributed via [Crowdin]. They are periodically
reviewed and merged into the codebase.

[![Crowdin](https://d322cqt584bo4o.cloudfront.net/mastodon/localized.svg)](https://crowdin.com/project/mastodon)

## Pull Requests

### Size and Scope

Our time is limited and PRs making large, unsolicited changes are unlikely to
get a response. Changes which link to an existing confirmed issue, or which come
from a "help wanted" issue or other request, are more likely to be reviewed.

The smaller and more narrowly focused the changes in a PR are, the easier they
are to review and potentially merge. If the change only makes sense in some
larger context of future ongoing work, note that in the description, but still
aim to keep each distinct PR to a "smallest viable change" chunk of work.

### Description of Changes

Unless the Pull Request is about refactoring code, updating dependencies or
other internal tasks, assume that the audience are not developers, but a
Mastodon user or server admin, and try to describe it from their perspective.

The final commit in the main branch will carry the title from the PR. The main
branch is then fed into the changelog and ultimately into release notes. We try
to follow the [keepachangelog] spec, and while that does not prescribe how
exactly the entries ought to be named, starting titles using one of the verbs
"Add", "Change", "Deprecate", "Remove", or "Fix" (present tense) is helpful.

Example:

| Not ideal                            | Better                                                        |
| ------------------------------------ | ------------------------------------------------------------- |
| Fixed NoMethodError in RemovalWorker | Fix nil error when removing statuses caused by race condition |

### Technical Requirements

Pull requests that do not pass automated checks on CI may not be reviewed. In
particular, please keep in mind:

- Unit and integration tests (rspec, vitest)
- Code style rules (rubocop, eslint)
- Normalization of locale files (i18n-tasks)
- Relevant accessibility or performance concerns

## Documentation

The [Mastodon documentation] is a statically generated site that contains guides
and API docs. Improvements are made via PRs to the [documentation repository].

[contribution guidelines]: https://github.com/mastodon/.github/blob/main/CONTRIBUTING.md
[Crowdin]: https://crowdin.com/project/mastodon
[DEVELOPMENT]: docs/DEVELOPMENT.md
[documentation repository]: https://github.com/mastodon/documentation
[GitHub Issues]: https://github.com/mastodon/mastodon/issues
[keepachangelog]: https://keepachangelog.com/en/1.0.0/
[Mastodon documentation]: https://docs.joinmastodon.org
[SECURITY]: SECURITY.md
[AI Contribution Policy]: https://github.com/mastodon/.github/blob/main/AI_POLICY.md

```

### Source: `README.md`
```markdown
> [!NOTE]
> Want to learn more about Mastodon?
> Click below to find out more in a video.

<p align="center">
  <a style="text-decoration:none" href="https://www.youtube.com/watch?v=IPSbNdBmWKE">
    <img alt="Mastodon hero image" src="./docs/hero-nodes.gif" />
  </a>
</p>

<p align="center">
  <a style="text-decoration:none" href="https://github.com/mastodon/mastodon/releases">
    <img src="https://img.shields.io/github/release/mastodon/mastodon.svg" alt="Release" /></a>
  <a style="text-decoration:none" href="https://github.com/mastodon/mastodon/actions/workflows/test-ruby.yml">
    <img src="https://github.com/mastodon/mastodon/actions/workflows/test-ruby.yml/badge.svg" alt="Ruby Testing" /></a>
  <a style="text-decoration:none" href="https://crowdin.com/project/mastodon">
    <img src="https://d322cqt584bo4o.cloudfront.net/mastodon/localized.svg" alt="Crowdin" /></a>
</p>

Mastodon is a **free, open-source social network server** based on [ActivityPub](https://www.w3.org/TR/activitypub/) where users can follow friends and discover new ones. On Mastodon, users can publish anything they want: links, pictures, text, and video. All Mastodon servers are interoperable as a federated network (users on one server can seamlessly communicate with users from another one, including non-Mastodon software that implements ActivityPub!)

## Navigation

- [Project homepage 🐘](https://joinmastodon.org)
- [Donate to support development 🎁](https://joinmastodon.org/sponsors#donate)
  - [View sponsors](https://joinmastodon.org/sponsors)
- [Blog 📰](https://blog.joinmastodon.org)
- [Documentation 📚](https://docs.joinmastodon.org)
- [Official container image 🚢](https://github.com/mastodon/mastodon/pkgs/container/mastodon)

## Features

<img src="./app/javascript/images/elephant_ui_working.svg?raw=true" align="right" width="30%" />

**Part of the Fediverse. Based on open standards, with no vendor lock-in.** - the network goes beyond just Mastodon; anything that implements ActivityPub is part of a broader social network known as [the Fediverse](https://jointhefediverse.net/). You can follow and interact with users on other servers (including those running different software), and they can follow you back.

**Real-time, chronological timeline updates** - updates of people you're following appear in real-time in the UI.

**Media attachments** - upload and view images and videos attached to the updates. Videos with no audio track are treated like animated GIFs; normal videos loop continuously.

**Safety and moderation tools** - Mastodon includes private posts, locked accounts, phrase filtering, muting, blocking, and many other features, along with a reporting and moderation system.

**OAuth2 and a straightforward REST API** - Mastodon acts as an OAuth2 provider, and third party apps can use the REST and Streaming APIs. This results in a [rich app ecosystem](https://joinmastodon.org/apps) with a variety of choices!

## Deployment

### Tech stack

- [Ruby on Rails](https://github.com/rails/rails) powers the REST API and other web pages.
- [PostgreSQL](https://www.postgresql.org/) is the main database.
- [Redis](https://redis.io/) and [Sidekiq](https://sidekiq.org/) are used for caching and queueing.
- [Node.js](https://nodejs.org/) powers the streaming API.
- [React.js](https://reactjs.org/) and [Redux](https://redux.js.org/) are used for the dynamic parts of the interface.
- [BrowserStack](https://www.browserstack.com/) supports testing on real devices and browsers. (This project is tested with BrowserStack)
- [Chromatic](https://www.chromatic.com/) provides visual regression testing. (This project is tested with Chromatic)

### Requirements

- **Ruby** 3.3+
- **PostgreSQL** 14+
- **Redis** 7.0+
- **Node.js** 20+
- **FFmpeg** 5.1+

This repository includes deployment configurations for **Docker and docker-compose**, as well as for other environments like Heroku and Scalingo. For Helm charts, reference the [mastodon/chart repository](https://github.com/mastodon/chart). A [**standalone** installation guide](https://docs.joinmastodon.org/admin/install/) is available in the main documentation.

## Contributing

Mastodon is **free, open-source software** licensed under **AGPLv3**. We welcome contributions and help from anyone who wants to improve the project.

You should read the overall [CONTRIBUTING](https://github.com/mastodon/.github/blob/main/CONTRIBUTING.md) guide, which covers our development processes.

You should also read and understand the [CODE OF CONDUCT](https://github.com/mastodon/.github/blob/main/CODE_OF_CONDUCT.md) that enables us to maintain a welcoming and inclusive community. Collaboration begins with mutual respect and understanding.

You can learn about setting up a development environment in the [DEVELOPMENT](docs/DEVELOPMENT.md) documentation.

If you would like to help with translations 🌐 you can do so on [Crowdin](https://crowdin.com/project/mastodon).

## LICENSE

Copyright (c) 2016-2025 Eugen Rochko (+ [`mastodon authors`](AUTHORS.md))

Licensed under GNU Affero General Public License as stated in the [LICENSE](LICENSE):

```text
Copyright (c) 2016-2025 Eugen Rochko & other Mastodon contributors

This program is free software: you can redistribute it and/or modify it under
the terms of the GNU Affero General Public License as published by the Free
Software Foundation, either version 3 of the License, or (at your option) any
later version.

This program is distributed in the hope that it will be useful, but WITHOUT
ANY WARRANTY; without even the implied warranty of MERCHANTABILITY or FITNESS
FOR A PARTICULAR PURPOSE. See the GNU Affero General Public License for more
details.

You should have received a copy of the GNU Affero General Public License along
with this program. If not, see https://www.gnu.org/licenses/
```

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
