# Technical System Context: Eugeny/tabby

**Repository URL:** https://github.com/Eugeny/tabby
**Primary Language:** TypeScript
**Description:** A terminal for a more modern age

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .all-contributorsrc
- .editorconfig
- .env
- .eslintrc.yml
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - dependabot.yml
  - stale.yml
  - workflows/
- .gitignore
- .mergify.yml
- .pug-lintrc.js
- .vscode/
  - launch.json
- .well-known/
  - funding-manifest-urls
- CODE_OF_CONDUCT.md
- HACKING.md
- LICENSE
- README.de-DE.md
- README.es-ES.md
- README.id-ID.md
- README.it-IT.md
- README.ja-JP.md
- README.ko-KR.md
- README.md
- README.pl-PL.md
- README.pt-BR.md
- README.ru-RU.md
- README.zh-CN.md
- app/
  - assets/
  - dev-app-update.yml
  - index.pug
  - lib/
  - package.json
  - patches/
  - src/
  - tsconfig.json
  - tsconfig.main.json
  - webpack.config.main.mjs
  - webpack.config.mjs
  - yarn.lock
- build/
  - icons/
  - installer.nsh
  - linux/
  - mac/
  - windows/
- docs/
  - kofi.png
  - readme-ssh.png
  - readme-terminal.png
  - readme.png
- electron-builder.yml
- extras/
  - UAC.exe
  - automator-workflows/
  - clink/
- firebase.json
- locale/
  - STOP.txt
  - af-ZA.po
  - app.pot
  - bg-BG.po
  - cs-CZ.po
  - da-DK.po
  - de-DE.po
  - en-GB.po
  - en-US.po
  - es-ES.po
  - fr-FR.po
  - hr-HR.po
  - id-ID.po
  - it-IT.po
  - ja-JP.po
  - ko-KR.po
  - pl-PL.po
  - pt-BR.po
  - pt-PT.po
  - ru-RU.po
  - sr-SP.po
  - sv-SE.po
  - tr-TR.po
  - uk-UA.po
  - zh-CN.po
  - zh-TW.po
- package.json
- patches/
  - app-builder-lib+26.0.12.patch
- scripts/
  - build-docs.mjs
  - build-linux.mjs
  - build-macos.mjs
  - build-modules.mjs
  - build-native.mjs
  - build-typings.mjs
  - build-windows.mjs
  - generate-icon-metadata.mjs
  - i18n-extract.mjs
  - install-deps.mjs
  - prepackage-plugins.mjs
  - publish-plugins.mjs
  - sentry-upload.mjs
  - vars.mjs
- snap/
  - snapcraft.yaml
- tabby-auto-sudo-password/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-community-color-schemes/
  - .editorconfig
  - package.json
  - schemes/
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-core/
  - README.md
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-electron/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-linkifier/
  - README.md
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-local/
  - README.md
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-plugin-manager/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-serial/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-settings/
  - README.md
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-ssh/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-telnet/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-terminal/
  - README.md
  - package.json
  - patches/
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tabby-uac/
  - .gitignore
  - UAC.sln
  - UAC/
- tabby-web-demo/
  - data/
  - package.json
  - src/
  - tsconfig.json
  - webpack.config.mjs
  - yarn.lock
- tabby-web/
  - package.json
  - src/
  - tsconfig.json
  - tsconfig.typings.json
  - webpack.config.mjs
  - yarn.lock
- tsconfig.json
- typedoc.mjs
- web/
  - entry.preload.ts
  - entry.ts
  - package.json
  - patches/
  - polyfills.buffer.ts
  - polyfills.ts
  - tsconfig.json
  - webpack.config.mjs
  - yarn.lock
- webpack.config.mjs
- webpack.plugin.config.mjs
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "devDependencies": {
    "@angular/animations": "^15.2.6",
    "@angular/cdk": "^15.2.6",
    "@angular/common": "^15.2.6",
    "@angular/compiler": "^15.2.6",
    "@angular/compiler-cli": "^15.2.6",
    "@angular/core": "^15.2.6",
    "@angular/forms": "^15.2.6",
    "@angular/localize": "^15.2.9",
    "@angular/platform-browser": "^15.2.6",
    "@angular/platform-browser-dynamic": "^15.2.6",
    "@biesbjerg/ngx-translate-extract-marker": "^1.0.0",
    "@electron/notarize": "^1.2.3",
    "@electron/rebuild": "^4",
    "@fortawesome/fontawesome-free": "^6.4.0",
    "@ng-bootstrap/ng-bootstrap": "^14.1.0",
    "@ngtools/webpack": "^15.2.5",
    "@popperjs/core": "^2.11.6",
    "@sentry/cli": "^2.18.1",
    "@sentry/electron": "^2.5.4",
    "@tabby-gang/to-string-loader": "^1.1.7-beta.2",
    "@types/deep-equal": "1.0.1",
    "@types/electron-debug": "^2.1.0",
    "@types/fs-extra": "^9.0.13",
    "@types/js-yaml": "^4.0.5",
    "@types/node": "^20.3.1",
    "@typescript-eslint/eslint-plugin": "^6.4.1",
    "@typescript-eslint/parser": "^6.4.1",
    "apply-loader": "2.0.0",
    "axios": "^1.4.0",
    "babel-loader": "^9.1.2",
    "browserify-sign": "^4.2.1",
    "clone-deep": "^4.0.1",
    "compare-versions": "^5",
    "core-js": "^3.31.0",
    "core-js-pure": "^3.21.1",
    "cross-env": "7.0.3",
    "css-loader": "^6.7.3",
    "deep-equal": "2.0.5",
    "electron": "38",
    "electron-builder": "^26.0",
    "electron-download": "^4.1.1",
    "electron-installer-snap": "^5.1.0",
    "eslint": "^8.48.0",
    "eslint-import-resolver-typescript": "^3.6.0",
    "eslint-plugin-import": "^2.28.1",
    "filesize": "^9",
    "file-loader": "^6.2.0",
    "gettext-extractor": "^3.8.0",
    "graceful-fs": "^4.2.10",
    "html-loader": "4.2.0",
    "json-loader": "^0.5.7",
    "lru-cache": "^6.0.0",
    "macos-release": "^3.3.0",
    "ngx-toastr": "^16.0.2",
    "ngx-filesize": "^3.0.2",
    "node-abi": "^4",
    "npmlog": "6.0.2",
    "npx": "^10.2.2",
    "patch-package": "^6.4.7",
    "po-gettext-loader": "^1.0.0",
    "pug": "3",
    "pug-cli": "^1.0.0-alpha6",
    "pug-html-loader": "1.1.5",
    "pug-lint": "^2.6.0",
    "pug-loader": "^2.4.0",
    "pug-static-loader": "2.0.0",
    "raw-loader": "4.0.2",
    "rxjs": "^7.5.7",
    "sass": "^1.63.4",
    "sass-loader": "^13.2.0",
    "shell-quote": "^1.7.4",
    "shelljs": "0.8.5",
    "slugify": "^1.6.5",
    "source-code-pro": "^2.38.0",
    "source-map-loader": "^4.0.1",
    "source-sans-pro": "3.6.0",
    "style-loader": "^3.3.1",
    "svg-inline-loader": "^0.8.2",
    "thenby": "^1.3.4",
    "ts-loader": "^9.4.2",
    "tsimportlib": "^0.0.3",
    "tslib": "^2.5.0",
    "typedoc": "^0.22.18",
    "typescript": "^4.9.5",
    "utils-decorators": "^2.0.6",
    "val-loader": "5.0.1",
    "webpack": "^5.90.0",
    "webpack-bundle-analyzer": "^4.7.0",
    "webpack-cli": "^5.0.1",
    "yaml-loader": "0.8.0",
    "zone.js": "^0.13.0"
  },
  "resolutions": {
    "*/pug": "^3",
    "lzma-native": "^8.0.6",
    "**/graceful-fs": "^4.2.4",
    "nan": "2.22.2",
    "node-abi": "^4",
    "node-gyp": "^10.0.0"
  },
  "scripts": {
    "build": "npm run build:typings && node scripts/build-modules.mjs",
    "build:typings": "node scripts/build-typings.mjs",
    "watch": "cross-env TABBY_DEV=1 webpack --progress --color --watch",
    "start": "cross-env TABBY_DEV=1 electron app -d --inspect",
    "start:prod": "electron app --debug",
    "prod": "cross-env TABBY_DEV=1 electron app",
    "docs": "node scripts/build-docs.mjs",
    "lint": "eslint --ext ts */src */lib",
    "postinstall": "patch-package && node ./scripts/install-deps.mjs && node ./scripts/build-native.mjs",
    "i18n:pull": "crowdin pull --skip-untranslated-strings",
    "i18n:extract": "node scripts/i18n-extract.mjs",
    "i18n:push": "crowdin push"
  },
  "type": "module",
  "private": true,
  "dependencies": {
    "dotenv": "^16.3.1"
  }
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
[![](docs/readme.png)](https://tabby.sh)


<p align="center">
  <a href="https://github.com/Eugeny/tabby/releases/latest"><img alt="GitHub All Releases" src="https://img.shields.io/github/downloads/eugeny/tabby/total.svg?label=DOWNLOADS&logo=github&style=for-the-badge"></a> &nbsp; <a href="https://nightly.link/Eugeny/tabby/workflows/build/master"><img src="https://shields.io/badge/-Nightly%20Builds-orange?logo=hackthebox&logoColor=fff&style=for-the-badge"/></a> &nbsp; <a href="https://discord.gg/Vn7BjmzhtF"><img alt="Discord" src="https://img.shields.io/discord/1280890060195233934?style=for-the-badge&color=blue&logo=discord&logoColor=white&label=Discord"></a> &nbsp <a href="https://translate.tabby.sh/"><img alt="Translate" src="https://shields.io/badge/Translate-UI-white?logo=googletranslate&style=for-the-badge&color=white&logoColor=fff"></a>
</p>

<p align="center">
  <a href="https://ko-fi.com/J3J8KWTF">
    <img src="https://cdn.ko-fi.com/cdn/kofi3.png?v=2" width="150">
  </a>
</p>

---


> 👋 Managing remote environments? Check out [Warpgate, my smart SSH/HTTP/MySQL bastion server](https://github.com/warp-tech/warpgate), it works great with Tabby, you'll love it.

----

### Downloads:

* [Latest release](https://github.com/Eugeny/tabby/releases/latest)
* [Repositories](https://packagecloud.io/eugeny/tabby): [Debian/Ubuntu-based](https://packagecloud.io/eugeny/tabby/install#bash-deb), [RPM-based](https://packagecloud.io/eugeny/tabby/install#bash-rpm)
* [Latest nightly build](https://nightly.link/Eugeny/tabby/workflows/build/master)

<br/>
<p align="center">
This README is also available in: <a  href="./README.es-ES.md">:es: Spanish</a> · <a  href="./README.ru-RU.md">:ru: Русский</a> · <a  href="./README.ko-KR.md">:kr: 한국어</a> · <a  href="./README.zh-CN.md">:cn: 简体中文</a> · <a  href="./README.it-IT.md">:it: Italiano</a> · <a href="./README.de-DE.md">:de: Deutsch</a> · <a href="./README.ja-JP.md">:jp: 日本語</a> · <a href="./README.id-ID.md">:id: Bahasa Indonesia</a> · <a href="./README.pt-BR.md">:brazil: Português</a> · <a href="./README.pl-PL.md">:poland: Polski</a>
</p>

----

[**Tabby**](https://tabby.sh) (formerly **Terminus**) is a highly configurable terminal emulator, SSH and serial client for Windows 10, macOS and Linux

* Integrated SSH and Telnet client and connection manager
* Integrated serial terminal
* Theming and color schemes
* Fully configurable shortcuts and multi-chord shortcuts
* Split panes
* Remembers your tabs
* PowerShell (and PS Core), WSL, Git-Bash, Cygwin, MSYS2, Cmder and CMD support
* Direct file transfer from/to SSH sessions via Zmodem
* Full Unicode support including double-width characters
* Doesn't choke on fast-flowing outputs
* Proper shell experience on Windows including tab completion (via Clink)
* Integrated encrypted container for SSH secrets and configuration
* SSH, SFTP and Telnet client available as a [web app](https://tabby.sh/app) (also [self-hosted](https://github.com/Eugeny/tabby-web)).

# Contents <!-- omit in toc -->

- [What Tabby is and isn't](#what-tabby-is-and-isnt)
- [Terminal features](#terminal-features)
- [SSH Client](#ssh-client)
- [Serial Terminal](#serial-terminal)
- [Portable](#portable)
- [Plugins](#plugins)
- [Themes](#themes)
- [Contributing](#contributing)

<a name="about"></a>

# What Tabby is and isn't

* **Tabby is** an alternative to Windows' standard terminal (conhost), PowerShell ISE, PuTTY, macOS Terminal.app and iTerm

* **Tabby is not** a new shell or a MinGW or Cygwin replacement. Neither is it lightweight - if RAM usage is of importance, consider [Conemu](https://conemu.github.io) or [Alacritty](https://github.com/jwilm/alacritty)

<a name="terminal"></a>

# Terminal features

![](docs/readme-terminal.png)

* A VT220 terminal + various extensions
* Multiple nested split panes
* Tabs on any side of the window
* Optional dockable window with a global spawn hotkey ("Quake console")
* Progress detection
* Notification on process completion
* Bracketed paste, multiline paste warnings
* Font ligatures
* Custom shell profiles
* Optional RMB paste and copy-on select (PuTTY style)

<a name="ssh"></a>

# SSH Client

![](docs/readme-ssh.png)

* SSH2 client with a connection manager
* X11 and port forwarding
* Automatic jump host management
* Agent forwarding (incl. Pageant and Windows native OpenSSH Agent)
* Login scripts

<a name="serial"></a>

# Serial Terminal

* Saved connections
* Readline input support
* Optional hex byte-by-byte input and hexdump output
* Newline conversion
* Automatic reconnection

<a name="portable"></a>

# Portable

Tabby will run as a portable app on Windows, if you create a `data` folder in the same location where `Tabby.exe` lives.

<a name="plugins"></a>

# Plugins

Plugins and themes can be installed directly from the Settings view inside Tabby.

* [docker](https://github.com/Eugeny/tabby-docker) - connect to Docker containers
* [title-control](https://github.com/kbjr/terminus-title-control) - allows modifying the title of the terminal tabs by providing a prefix, suffix, and/or strings to be removed
* [quick-cmds](https://github.com/Domain/terminus-quick-cmds) - quickly send commands to one or all terminal tabs
* [save-output](https://github.com/Eugeny/tabby-save-output) - record terminal output into a file
* [sync-config](https://github.com/starxg/terminus-sync-config) - sync the config to Gist or Gitee
* [clippy](https://github.com/Eugeny/tabby-clippy) - an example plugin which annoys you all the time
* [workspace-manager](https://github.com/composer404/tabby-workspace-manager) - allows creating custom workspace profiles based on the given config
* [search-in-browser](https://github.com/composer404/tabby-search-in-browser) - opens default system browser with a text selected from the Tabby's tab
* [sftp-tab](https://github.com/wljince007/tabby-sftp-tab) - open sftp tab for ssh connection like SecureCRT
* [background](https://github.com/moemoechu/tabby-background) - change Tabby background image and more...
* [highlight](https://github.com/moemoechu/tabby-highlight) - Tabby terminal keyword highlight plugin
* [web-auth-handler](https://github.com/Jazzmoon/tabby-web-auth-handler) - In-app web authentication popups (Built primarily for warpgate in-browser auth)
* [mcp-server](https://github.com/thuanpham582002/tabby-mcp-server) - Powerful Model Context Protocol server integration for Tabby that seamlessly connects with AI assistants through MCP clients like Cursor and Windsurf, enhancing your terminal workflow with intelligent AI capabilities.
* [ssh-keymap](https://github.com/mathys-lopinto/tabby-ssh-keymap) - lets your synced Tabby SSH profiles reference private keys by name instead of by absolute file path. A local mapping file (never synced) translates each name to the real path on that machine

<a name="themes"></a>

# Themes

* [hype](https://github.com/Eugeny/tabby-theme-hype) - a Hyper inspired theme
* [relaxed](https://github.com/Relaxed-Theme/relaxed-terminal-themes#terminus) - the Relaxed theme for Tabby
* [gruvbox](https://github.com/porkloin/terminus-theme-gruvbox)
* [windows10](https://www.npmjs.com/package/terminus-theme-windows10)
* [altair](https://github.com/yxuko/terminus-altair)
* [catppuccin](https://github.com/catppuccin/tabby) - Soothing pastel theme for Tabby
* [noctis](https://github.com/aaronhuggins/tabby-colors-noctis) - color themes inspired by Noctis VS Code theme

# Sponsors <!-- omit in toc -->

<a href="https://packagecloud.io"><img src="https://assets-production.packagecloud.io/assets/logo_v1-d5895e7b89b2dee19030e85515fd0f91d8f3b37c82d218a6531fc89c2b1b613c.png" width="200"></a>

[**packagecloud**](https://packagecloud.io) has provided free Debian/RPM repository hosting

[![](https://user-images.githubusercontent.com/161476/200423885-7aba2202-fea7-4409-95b9-3a062ce902c7.png)](https://keygen.sh/?via=eugene)

[**keygen**](https://keygen.sh/?via=eugene) has provided free release & auto-update hosting

<a href="https://iqhive.com/"><img src="https://iqhive.com/img/icons/logo.svg" width="200"></a>

[**IQ Hive**](https://iqhive.com) is providing financial support for the project development


<a name="contributing"></a>
# Contributing

Pull requests and plugins are welcome!

See [HACKING.md](https://github.com/Eugeny/tabby/blob/master/HACKING.md) and [API docs](https://docs.tabby.sh/) for information of how the project is laid out, and a very brief plugin development tutorial.

---
<a name="contributors"></a>

Thanks goes to these wonderful people ([emoji key](https://allcontributors.org/docs/en/emoji-key)):

<!-- ALL-CONTRIBUTORS-LIST:START - Do not remove or modify this section -->
<!-- prettier-ignore-start -->
<!-- markdownlint-disable -->
<table>
  <tbody>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="http://www.russellmyers.com"><img src="https://avatars2.githubusercontent.com/u/184085?v=4?s=100" width="100px;" alt="Russell Myers"/><br /><sub><b>Russell Myers</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=mezner" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://www.morwire.com"><img src="https://avatars1.githubusercontent.com/u/3991658?v=4?s=100" width="100px;" alt="Austin Warren"/><br /><sub><b>Austin Warren</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=ehwarren" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Drachenkaetzchen"><img src="https://avatars1.githubusercontent.com/u/162974?v=4?s=100" width="100px;" alt="Felicia Hummel"/><br /><sub><b>Felicia Hummel</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=Drachenkaetzchen" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/mikemaccana"><img src="https://avatars2.githubusercontent.com/u/172594?v=4?s=100" width="100px;" alt="Mike MacCana"/><br /><sub><b>Mike MacCana</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=mikemaccana" title="Tests">⚠️</a> <a href="#design-mikemaccana" title="Design">🎨</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/yxuko"><img src="https://avatars1.githubusercontent.com/u/1786317?v=4?s=100" width="100px;" alt="Yacine Kanzari"/><br /><sub><b>Yacine Kanzari</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=yxuko" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/BBJip"><img src="https://avatars2.githubusercontent.com/u/32908927?v=4?s=100" width="100px;" alt="BBJip"/><br /><sub><b>BBJip</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=BBJip" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Futagirl"><img src="https://avatars2.githubusercontent.com/u/33533958?v=4?s=100" width="100px;" alt="Futagirl"/><br /><sub><b>Futagirl</b></sub></a><br /><a href="#design-Futagirl" title="Design">🎨</a></td>
    </tr>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://www.levrik.io"><img src="https://avatars3.githubusercontent.com/u/9491603?v=4?s=100" width="100px;" alt="Levin Rickert"/><br /><sub><b>Levin Rickert</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=levrik" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://kwonoj.github.io"><img src="https://avatars2.githubusercontent.com/u/1210596?v=4?s=100" width="100px;" alt="OJ Kwon"/><br /><sub><b>OJ Kwon</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=kwonoj" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/Domain"><img src="https://avatars2.githubusercontent.com/u/903197?v=4?s=100" width="100px;" alt="domain"/><br /><sub><b>domain</b></sub></a><br /><a href="#plugin-Domain" title="Plugin/utility libraries">🔌</a> <a href="https://github.com/Eugeny/tabby/commits?author=Domain" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://www.jbrumond.me"><img src="https://avatars1.githubusercontent.com/u/195127?v=4?s=100" width="100px;" alt="James Brumond"/><br /><sub><b>James Brumond</b></sub></a><br /><a href="#plugin-kbjr" title="Plugin/utility libraries">🔌</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://www.growingwiththeweb.com"><img src="https://avatars0.githubusercontent.com/u/2193314?v=4?s=100" width="100px;" alt="Daniel Imms"/><br /><sub><b>Daniel Imms</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=Tyriar" title="Code">💻</a> <a href="#plugin-Tyriar" title="Plugin/utility libraries">🔌</a> <a href="https://github.com/Eugeny/tabby/commits?author=Tyriar" title="Tests">⚠️</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/baflo"><img src="https://avatars2.githubusercontent.com/u/834350?v=4?s=100" width="100px;" alt="Florian Bachmann"/><br /><sub><b>Florian Bachmann</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=baflo" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://michael-kuehnel.de"><img src="https://avatars2.githubusercontent.com/u/441011?v=4?s=100" width="100px;" alt="Michael Kühnel"/><br /><sub><b>Michael Kühnel</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=mischah" title="Code">💻</a> <a href="#design-mischah" title="Design">🎨</a></td>
    </tr>
    <tr>
      <td align="center" valign="top" width="14.28%"><a href="https://github.com/NieLeben"><img src="https://avatars3.githubusercontent.com/u/47182955?v=4?s=100" width="100px;" alt="Tilmann Meyer"/><br /><sub><b>Tilmann Meyer</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=NieLeben" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="http://www.jubeat.net"><img src="https://avatars3.githubusercontent.com/u/11289158?v=4?s=100" width="100px;" alt="PM Extra"/><br /><sub><b>PM Extra</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/issues?q=author%3APMExtra" title="Bug reports">🐛</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://jjuhas.keybase.pub//"><img src="https://avatars1.githubusercontent.com/u/6438760?v=4?s=100" width="100px;" alt="Jonathan"/><br /><sub><b>Jonathan</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=IgnusG" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"><a href="https://hans-koch.me"><img src="https://avatars0.githubusercontent.com/u/1093709?v=4?s=100" width="100px;" alt="Hans Koch"/><br /><sub><b>Hans Koch</b></sub></a><br /><a href="https://github.com/Eugeny/tabby/commits?author=hammster" title="Code">💻</a></td>
      <td align="center" valign="top" width="14.28%"
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
