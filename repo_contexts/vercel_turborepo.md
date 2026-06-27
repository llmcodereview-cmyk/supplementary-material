# Technical System Context: vercel/turborepo

**Repository URL:** https://github.com/vercel/turborepo
**Primary Language:** Rust
**Description:** Build system optimized for JavaScript and TypeScript, written in Rust

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .cargo/
  - config.toml
- .config/
  - insta.yaml
  - nextest.toml
- .devcontainer/
  - Dockerfile
  - devcontainer.json
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - DISCUSSION_TEMPLATE/
  - ISSUE_TEMPLATE/
  - actions/
  - pull_request_template.md
  - release.yml
  - turbo-orchestrator.yml
  - workflows/
- .gitignore
- .husky/
  - pre-push
- .npmrc
- .oxfmtrc.jsonc
- .oxlintrc.json
- .prettierignore
- .rustfmt.toml
- .taplo.toml
- AGENTS.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Cargo.lock
- Cargo.toml
- LICENSE
- README.md
- RELEASE.md
- SECURITY.md
- apps/
  - docs/
- cli/
  - .gitignore
  - LICENSE
  - Makefile
  - README.md
  - package.json
  - turbo.json
- clippy.toml
- crates/
  - turbo-trace/
  - turborepo-ai-agents/
  - turborepo-analytics/
  - turborepo-api-client/
  - turborepo-auth/
  - turborepo-boundaries/
  - turborepo-cache/
  - turborepo-ci/
  - turborepo-config/
  - turborepo-daemon/
  - turborepo-devtools/
  - turborepo-dirs/
  - turborepo-engine/
  - turborepo-env/
  - turborepo-errors/
  - turborepo-filewatch/
  - turborepo-fixed-map/
  - turborepo-frameworks/
  - turborepo-fs/
  - turborepo-gitignore/
  - turborepo-globwalk/
  - turborepo-globwatch/
  - turborepo-graph-utils/
  - turborepo-hash/
  - turborepo-json-rewrite/
  - turborepo-lib/
  - turborepo-lockfiles/
  - turborepo-log/
  - turborepo-lsp/
  - turborepo-microfrontends-proxy/
  - turborepo-microfrontends/
  - turborepo-otel/
  - turborepo-paths/
  - turborepo-pidlock/
  - turborepo-process/
  - turborepo-profile-md/
  - turborepo-query-api/
  - turborepo-query/
  - turborepo-rayon-compat/
  - turborepo-repository/
  - turborepo-run-cache/
  - turborepo-run-summary/
  - turborepo-schema-gen/
  - turborepo-scm/
  - turborepo-scope/
  - turborepo-shim/
  - turborepo-signals/
  - turborepo-task-executor/
  - turborepo-task-hash/
  - turborepo-task-id/
  - turborepo-telemetry/
  - turborepo-turbo-json/
  - turborepo-types/
  - turborepo-ui/
  - turborepo-unescape/
  - turborepo-updater/
  - turborepo-vercel-api-mock/
  - turborepo-vercel-api/
  - turborepo-vt100/
  - turborepo-wax/
  - turborepo/
- deny.toml
- docs/
  - link-checker/
- examples/
  - basic/
  - check-examples.ts
  - design-system/
  - install-all.ts
  - kitchen-sink/
  - non-monorepo/
  - package.json
  - turbo.json
  - update-turbo.ts
  - with-angular/
  - with-berry/
  - with-biome/
  - with-changesets/
  - with-docker/
  - with-gatsby/
  - with-microfrontends/
  - with-nestjs/
  - with-nextjs-elysia/
  - with-nextjs/
  - with-npm/
  - with-otel/
  - with-prisma/
  - with-react-native-web/
  - with-rollup/
  - with-shell-commands/
  - with-solid/
  - with-svelte/
  - with-tailwind/
  - with-typeorm/
  - with-ultracite/
  - with-vite-react/
  - with-vite/
  - with-vitest/
  - with-vue-nuxt/
  - with-yarn/
- lockfile-tests/
  - .gitignore
  - check-lockfiles.ts
  - fixtures/
  - package.json
  - runners/
  - tsconfig.json
  - turbo.json
  - types.ts
- package.json
- packages/
  - create-turbo/
  - eslint-config-turbo/
  - eslint-plugin-turbo/
  - tbx/
  - tsconfig/
  - turbo-codemod/
  - turbo-gen/
  - turbo-ignore/
  - turbo-releaser/
  - turbo-repository/
  - turbo-telemetry/
  - turbo-test-utils/
  - turbo-types/
  - turbo-utils/
  - turbo-vsc/
  - turbo-workspaces/
  - turbo/
- pnpm-lock.yaml
- pnpm-workspace.yaml
- rust-toolchain.toml
- scripts/
  - create-github-api-commit.mjs
  - create-github-api-commit.test.mjs
  - server.js
  - update-examples-dep.sh
  - version.js
- skills/
  - turborepo/
- socket.yaml
- test-codemod/
  - turbo.json
- tsconfig.json
- turbo.json
- turborepo-tests/
  - README.md
  - helpers/
  - integration/
- vercel.json
- version.txt
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "turbo-monorepo",
  "version": "0.0.0",
  "private": true,
  "scripts": {
    "build": "turbo run build",
    "build:turbo": "pnpm run --filter=@turbo/cli build",
    "build:ts": "tsc -b tsconfig.project.json",
    "lint": "pnpm exec oxlint --deny-warnings .",
    "lint:fix": "pnpm exec oxlint --fix .",
    "format": "oxfmt --check",
    "format:fix": "oxfmt .",
    "check:toml": "taplo format --check",
    "fix:toml": "taplo format",
    "docs:dev": "turbo run dev --filter=./apps/docs",
    "turbo": "pnpm run build:turbo && ./target/debug/turbo",
    "turbo-prebuilt": "pnpm -- turbo",
    "prepare": "husky install",
    "test": "turbo run test",
    "tbx": "pnpm --filter @turbo/tbx tbx",
    "rustdoc": "RUSTDOCFLAGS=\"-Z unstable-options --enable-index-page\" cargo doc --workspace --no-deps --keep-going || true",
    "rustdoc:open": "RUSTDOCFLAGS=\"-Z unstable-options --enable-index-page\" cargo doc --workspace --no-deps --keep-going --open",
    "check": "ultracite check",
    "fix": "ultracite fix"
  },
  "devDependencies": {
    "@taplo/cli": "0.5.2",
    "@types/node": "22.15.3",
    "husky": "8.0.3",
    "lint-staged": "16.4.0",
    "oxfmt": "^0.34.0",
    "oxlint": "^1.49.0",
    "semver": "7.5.2",
    "typescript": "5.5.4",
    "ultracite": "7.4.3"
  },
  "lint-staged": {
    "*.{js,jsx,ts,tsx,md,mdx,mjs,yml,yaml,css,json,jsonc}": "oxfmt --no-error-on-unmatched-pattern",
    "*.toml": "taplo format"
  },
  "engines": {
    "node": "22.x"
  },
  "packageManager": "pnpm@10.28.0"
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
Thank you for your interest in contributing to Turborepo!

- [General dependencies](#general-dependencies)
- [Optional dependencies](#optional-dependencies)
- [Structure of the repository](#structure-of-the-repository)
- [Building Turborepo](#building-turborepo)
  - [TLS Implementation](#tls-implementation)
- [Running tests](#running-tests)
- [Manually testing `turbo`](#manually-testing-turbo)
  - [Repositories to test with](#repositories-to-test-with)
- [Debugging tips](#debugging-tips)
  - [Links in error messages](#links-in-error-messages)
  - [Verbose logging](#verbose-logging)
  - [Crash logs](#crash-logs)
  - [Terminal UI debugging](#terminal-ui-debugging)
- [Publishing `turbo` to the npm registry](#publishing-turbo-to-the-npm-registry)
- [Contributing to examples](#contributing-to-examples)
  - [Contributing to an existing example](#contributing-to-an-existing-example)
  - [Philosophy for new examples](#philosophy-for-new-examples)
    - [Designing a new example](#designing-a-new-example)
  - [Testing examples](#testing-examples)

## General dependencies

You will need to have these dependencies installed on your machine to work on this repository:

- [Rust](https://www.rust-lang.org/tools/install) (via [rustup](https://rustup.rs/), which will automatically use the [repository toolchain](https://github.com/vercel/turborepo/blob/main/rust-toolchain.toml))
- [Node.js](https://nodejs.org/en) v22
- [pnpm](https://pnpm.io/) v10
- [protoc](https://grpc.io/docs/protoc-installation/)
- [capnp](https://capnproto.org)

### Optional dependencies

- [Bun](https://bun.sh) is required to build `@turbo/gen` (the `turbo gen` code generator). The `@turbo/gen` package is compiled into a standalone binary using `bun build --compile`.
- For running tests locally, `jq` and `zstd` are also required.
  - macOS: `brew install jq zstd`
  - Linux: `sudo apt update && sudo apt install jq zstd`
  - Windows: `choco install jq zstandard`
- On Linux, ensure LLD (LLVM Linker) is installed, as it's not installed by default on many Linux distributions (e.g. `apt install lld`).

## Structure of the repository

In general, there are two major areas in the repository:

- The `crates` directory with the Rust code for the `turbo` binary
- The `packages` directory with JavaScript packages
- The `examples` directory with examples of how to use Turborepo with other tools and frameworks
- The `docs` directory with the documentation for Turborepo

## Building Turborepo

1. Run `pnpm install` at the root of the repository
2. Run `cargo build`

### TLS Implementation

Turborepo uses [`reqwest`](https://docs.rs/reqwest/latest/reqwest/) to make requests to the Remote Cache.

`reqwest` supports two TLS
implementations: `rustls` and `native-tls`. `rustls` is a pure Rust implementation of TLS, while `native-tls`
is a wrapper around OpenSSL. You may select which implementation you want with the `native-tls`
and `rustls-tls` features.

By default, the `rustls-tls` feature is selected so that `cargo build` works
out of the box. If you wish to select `native-tls`, you may do so by running `cargo build --no-default-features --features native-tls`.

### OpenTelemetry Observability

Turborepo includes OpenTelemetry (OTel) support for exporting metrics in default builds.

If you need to build without OTel support, use:

```bash
cargo build -p turbo --no-default-features --features rustls-tls
```

`experimentalObservability` is still gated by `futureFlags.experimentalObservability` in `turbo.json`.

## Running tests

> [!IMPORTANT]
> You will need to have `jq` and `zstd` installed on your system in order to run tests. See [General dependencies](#general-dependencies) for instructions on how to install these tools.

First, install Turborepo globally with your package manager of choice. For instance, with npm, `npm install -g turbo`. This will install the `turbo` binary in your system's `PATH`, making it globally available.

Now, from the root directory, you can run:

- Unit tests

```bash
  cargo test
```

- A module's unit tests

```bash
cargo test -p <module>
```

- Integration tests

  ```bash
  cargo test -p turbo
  ```

- A single integration test file

  ```bash
  cargo test -p turbo --test force_test
  ```

## Manually testing `turbo`

After [building `turbo`](#building-turborepo), you can manually test `turbo` for the behaviors you're affecting with your changes. We recommend setting an alias to the built binary so you can call it with your alias.

```bash
alias devturbo='~/projects/turbo/target/debug/turbo'
devturbo run build --skip-infer
```

> [!IMPORTANT]
> The `--skip-infer` flag is required so that `turbo` doesn't try to use a locally installed binary of `turbo`. Forgetting to use this flag will cause `devturbo` to defer to the binary installed into the repository.

A non-exhaustive list of things to check on:

- Features related to your changes
- Test with and without daemon (daemon is deprecated for `turbo run` but still used by `turbo watch`)
- Installation scenarios
  - Global only. `turbo` is installed as global binary without a local `turbo` in repository.
  - Local only. `turbo` is installed as local binary without global `turbo` in PATH. `turbo` is invoked via a root package
    script.
  - Global and local. `turbo` is installed as global binary, and local `turbo` in repository. Global `turbo` delegates to
    local `turbo`

### Repositories to test with

There are many open-source Turborepos out in the community that you can test with. A few are listed below:

- [Next.js](https://github.com/vercel/next.js)
- [tldraw](https://github.com/tldraw/tldraw)
- [Tailwind CSS](https://github.com/tailwindlabs/tailwindcss)
- [Vercel CLI](https://github.com/vercel/vercel)
- This repository! Keep in mind that you'll be building and running `turbo` in the same repository, which can be confusing at times.

## Debugging tips

## Logging & Output

All output in Turborepo flows through `turborepo-log`. Use the following decision tree when adding new output:

| What you're writing              | Use this                                                               | Why                                                                                                                                        |
| -------------------------------- | ---------------------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------ |
| Internal debug/trace info        | `tracing::{debug,trace,info,warn}!`                                    | Developer diagnostics, filtered by `TURBO_LOG_VERBOSITY`. Not user-facing.                                                                 |
| User-facing warning/error/status | `turborepo_log::{warn,error,info}(Source::turbo(Subsystem::X), ...)`   | Renders in both terminal and TUI via sinks. Structured, sanitized.                                                                         |
| Task child process output        | `TaskHandle::task_output(channel, bytes)`                              | Routes through `GroupingLayer` for grouped/passthrough buffering, then to sinks for rendering. `TerminalSink` adds per-line task prefixes. |
| Task-scoped error/warning        | `task_handle.emit(LogEvent::new(Level::Error, Source::task(id), msg))` | Appears inline in the task's output stream (grouped with child process bytes).                                                             |
| Cache status message             | `task_handle.task_output(OutputChannel::Stdout, message.as_bytes())`   | Plain text, rendered with task prefix by `TerminalSink`. Also call `TaskSender::status()` for TUI lifecycle.                               |

### Adding a new subsystem

To emit logs from a new area of the codebase, add a variant to the `Subsystem` enum in `crates/turborepo-log/src/event.rs`. The enum is `#[non_exhaustive]` so this is non-breaking. Each variant maps to a lowercase string via the `Display` impl.

### Architecture

```
Task Executor / Commands
        |
   GroupingLayer          <- per-task buffering (passthrough vs grouped)
        |
     Logger               <- broadcasts to all sinks
        |
   +---------+---------+
   |         |         |
Terminal   TuiSink   FileSink
 Sink
```

- `TerminalSink`: Owns line prefixing (ColorSelector, per-task line buffers), CI group markers, and color rendering.
- `TuiSink`: Routes task output to the TUI's task panes, normalizes `\n` to `\r\n` for the VT100 parser.
- `FileSink` / `CollectorSink`: Structured JSON capture.
- `GroupingLayer`: Manages per-task buffering. In passthrough mode (stream), events flow immediately. In grouped mode, events buffer per-task and flush atomically on task completion.

### Links in error messages

Many of Turborepo's error messages include links to information or documentation to help end users.

The base URL for the links can be set to a value of your choosing by providing a `TURBO_SITE` environment variable at compilation time.

```bash
TURBO_SITE="http://localhost:3000" cargo build
```

### Verbose logging

Verbose logging can be enabled by using the `-v`, `-vv`, or `-vvv` flag on your `turbo` command, depending on the level of logging you're looking for:

```bash
turbo build --vvv
```

### Crash logs

In the event of a crash, Rust's crash logs will be written to your temp directory. When `turbo` crashes, the location of the crash log will be printed to the console.

### Terminal UI debugging

The architecture of the Terminal UI makes for a tricky debugging experience. Because the UI writes to the console through `stdout` in a specific way, using `println!()` statements won't work as expected.

Instead, use `eprintln!()` to print to `stdout` and output `stdout` to a file:

```bash
# devturbo is an alias to the debug binary of `turbo` in this case
devturbo run build --ui=tui --skip-infer 2&> ~/tmp/logs.txt
```

> [!IMPORTANT]
> The `--skip-infer` flag is required so that `turbo` doesn't try to use a locally installed binary of `turbo`. Forgetting to use this flag will cause `devturbo` to defer to the binary installed into the repository rather than the one you're developing.

## Publishing `turbo` to the npm registry

See [the publishing guide](./RELEASE.md).

## Contributing to examples

Contributing to examples helps the Turborepo community by showcasing how to use Turborepo in real-world scenarios with other tools and frameworks. They can be found in [the examples directory](https://github.com/vercel/turborepo/tree/main/examples) of this repository.

> [!IMPORTANT]
> As Turborepo usage has grown, the community has contributed more and more examples to the repository. While this is exciting for us on the core team, we're unable to maintain the full surface area of every example, given the constant updates across the breadth of tooling that Turborepo works with in the examples.
>
> Because of this, a handful of the examples are explicitly marked as maintained by the core team. For the rest, we work with the community to keep them as up to date and correct as possible. If you find a problem with a community-supported template, we ask that you do not open a GitHub Issue for it. Instead, please open a pull request with the needed fixes.

The `basic` example is the default used by `create-turbo`.

For simplicity, each example is treated as a standalone "repository", separate from the rest of the repository, with its own dependencies, lockfile, `turbo` version, etc. You are able to run code and make code updates in an example without needing to install the dependencies of the rest of the repository.

> [!NOTE]
> You may find that opening your code editor directly in the example's directory that you're working on can give you a better sense of how the example will feel to community members who download the example.

### Contributing to an existing example

To contribute to an existing example, create your code updates and submit a pull request to the repository. No special steps are required to contribute to an example.

### Philosophy for new examples

Turborepo works with any framework, tool, or even language. Because of this, the community often expresses interest in creating new examples to showcase Turborepo working with other tooling.

However, we aim to have as few examples in the repository while still showcasing Turborepo's flexibility. By having fewer examples, the core team has a better chance to maintain the collection of examples, keeping them at a higher quality. The ecosystem evolves quickly, and keeping every example up-to-date for every tool requires a wealth of attention. Our goal is to balance the needs of the core team and the community together to keep the Turboverse in a healthy state.

Due to these considerations, we ask that you first [open a Discussion](https://github.com/vercel/turborepo/discussions/categories/ideas) before working on a new example for the repository. It's best to make sure ahead of time that the example you'd like to propose will be accepted. Once you have received approval, you can work on and create a pull request for your example.

#### Designing a new example

Each example should have a specific focus when compared to the `basic` example. The goal is for an example to show how to use a singular, distinct technology's usage in a Turborepo.

You're encouraged to start with the [`basic` example](https://github.com/vercel/turborepo/tree/main/examples/basic) and add your specific tool of interest to it. Each example should have as few modifications to the `basic` example as possible required to showcase the tool or framework.

Key characteristics of a great example include:

- One technology added to the `basic` example
- An updated README at the root of the example directory. Make sure to include any steps required to run the example
- All tasks in `turbo.json` in the example run successfully without any code changes needed
- Works with every package manager listed in our [Support Policy](https://turborepo.dev/docs/getting-started/support-policy#package-managers)

Once you've created your example (with prior approval, as discussed above), you can submit a pull request to the repository.

### Testing examples

To test out the experience of your example with `create-turbo`, run `create-turbo` with the `--example` flag pointed to a URL to your example's source code:

```bash
npx create-turbo@latest --example https://github.com/your-org/your-repo/tree/your-branch/...
```

This will allow you to use the example as a user would.

```

### Source: `README.md`
```markdown
<p align="center">
  <a href="https://turborepo.dev">
    <picture>
      <source media="(prefers-color-scheme: dark)" srcset="https://user-images.githubusercontent.com/4060187/196936123-f6e1db90-784d-4174-b774-92502b718836.png">
      <img src="https://user-images.githubusercontent.com/4060187/196936104-5797972c-ab10-4834-bd61-0d1e5f442c9c.png" height="128">
    </picture>
    <h1 align="center">Turborepo</h1>
  </a>
</p>

<p align="center">
  <a aria-label="Vercel logo" href="https://vercel.com/"><img src="https://img.shields.io/badge/MADE%20BY%20Vercel-000000.svg?style=for-the-badge&logo=Vercel&labelColor=000"></a>
  <a aria-label="NPM version" href="https://www.npmjs.com/package/turbo"><img alt="" src="https://img.shields.io/npm/v/turbo.svg?style=for-the-badge&labelColor=000000"></a>
  <a aria-label="License" href="https://github.com/vercel/turborepo/blob/main/LICENSE"><img alt="" src="https://img.shields.io/npm/l/turbo.svg?style=for-the-badge&labelColor=000000&color="></a>
  <a aria-label="Join the community on GitHub" href="https://github.com/vercel/turborepo/discussions"><img alt="" src="https://img.shields.io/badge/Join%20the%20community-blueviolet.svg?style=for-the-badge&logo=turborepo&labelColor=000000&logoWidth=20&logoColor=white"></a>
</p>

Turborepo is a high-performance build system for JavaScript and TypeScript codebases, written in Rust.

## Getting Started

Visit https://turborepo.dev to get started with Turborepo.

## Contributing

See [CONTRIBUTING.md](https://github.com/vercel/turborepo/blob/main/CONTRIBUTING.md) for more information.

## Community

The Turborepo community can be found on [GitHub Discussions](https://github.com/vercel/turborepo/discussions), where you can ask questions, voice ideas, and share your projects.

To chat with other community members, you can join [Vercel Community's `#turborepo` tag](https://vercel.community/tag/turborepo).

Our [Code of Conduct](https://github.com/vercel/turborepo/blob/main/CODE_OF_CONDUCT.md) applies to all Turborepo community channels.

## Who is using Turborepo?

Turborepo is used by the world's leading companies. Check out the [Turborepo Showcase](https://turborepo.dev/showcase) to learn more.

## Updates

Follow [@turborepo](https://x.com/turborepo) on X for project updates.

## Security

If you believe you have found a security vulnerability in Turborepo, we encourage you to responsibly disclose this and not open a public issue. We will investigate all legitimate reports. Email `security@vercel.com` to disclose any security vulnerabilities.

https://vercel.com/security

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
