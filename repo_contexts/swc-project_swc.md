# Technical System Context: swc-project/swc

**Repository URL:** https://github.com/swc-project/swc
**Primary Language:** Rust
**Description:** Rust-based platform for the Web

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .cargo/
  - config.toml
- .changeset/
  - .gitkeep
  - smooth-buckets-hammer.md
- .claude/
  - settings.json
- .gitattributes
- .github/
  - .gitignore
  - .prettierrc
  - CODEOWNERS
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - bot/
  - invalid-link.md
  - swc-ecosystem-ci/
  - workflows/
- .gitignore
- .gitmodules
- .husky/
  - pre-commit
  - pre-push
- .kodiak.toml
- .mocha.setup.js
- .mocharc.js
- .node-version
- .prettierignore
- .prettierrc
- .rustfmt.toml
- .taplo.toml
- .tokeignore
- .vscode/
  - settings.json
- .yarnrc.yml
- AGENTS.md
- ARCHITECTURE.md
- CHANGELOG-CORE.md
- CHANGELOG.md
- CLAUDE.md
- CONTRIBUTING.md
- Cargo.lock
- Cargo.toml
- LICENSE
- MAINTENANCE.md
- README.md
- bindings/
  - .gitignore
  - README.md
  - binding_core_node/
  - binding_core_wasm/
  - binding_es_ast_viewer/
  - binding_html_node/
  - binding_html_wasm/
  - binding_minifier_node/
  - binding_minifier_wasm/
  - binding_react_compiler_node/
  - binding_typescript_wasm/
  - swc_cli/
- cliff-core.toml
- cliff.toml
- clippy.toml
- crates/
  - ast_node/
  - better_scoped_tls/
  - binding_macros/
  - dbg-swc/
  - from_variant/
  - hstr/
  - jsdoc/
  - preset_env_base/
  - string_enum/
  - swc-ast-explorer/
  - swc/
  - swc_allocator/
  - swc_arena/
  - swc_atoms/
  - swc_bundler/
  - swc_cli_impl/
  - swc_common/
  - swc_compiler_base/
  - swc_config/
  - swc_config_macro/
  - swc_core/
  - swc_css/
  - swc_css_ast/
  - swc_css_codegen/
  - swc_css_codegen_macros/
  - swc_css_compat/
  - swc_css_lints/
  - swc_css_minifier/
  - swc_css_modules/
  - swc_css_parser/
  - swc_css_prefixer/
  - swc_css_utils/
  - swc_css_visit/
  - swc_ecma_ast/
  - swc_ecma_codegen/
  - swc_ecma_codegen_macros/
  - swc_ecma_compat_bugfixes/
  - swc_ecma_compat_common/
  - swc_ecma_compat_es2015/
  - swc_ecma_compat_es2016/
  - swc_ecma_compat_es2017/
  - swc_ecma_compat_es2018/
  - swc_ecma_compat_es2019/
  - swc_ecma_compat_es2020/
  - swc_ecma_compat_es2021/
  - swc_ecma_compat_es2022/
  - swc_ecma_compat_es3/
  - swc_ecma_compat_regexp/
  - swc_ecma_ext_transforms/
  - swc_ecma_hooks/
  - swc_ecma_lexer/
  - swc_ecma_lints/
  - swc_ecma_loader/
  - swc_ecma_minifier/
  - swc_ecma_parser/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `Cargo.toml`
```toml
[workspace]
members = [
  "xtask",
  "bindings/*",
  "crates/*",
  "tools/generate-code",
  "tools/swc-releaser",
]
resolver = "2"

[workspace.package]
edition    = "2021"
license    = "Apache-2.0"
repository = "https://github.com/swc-project/swc.git"


[workspace.dependencies]
# bytecheck version should be in sync with rkyv version. Do not bump individually.
bytecheck = "0.8.0"
rancor    = "0.1.0"
rkyv      = "0.8.8"


Inflector                 = "0.11.4"
allocator-api2            = "0.2.18"
ansi_term                 = "0.12.1"
anyhow                    = "1.0.98"
arbitrary                 = "1"
arrayvec                  = "0.7.4"
ascii                     = "1.1.0"
assert_cmd                = "2.0.17"
assert_fs                 = "1.0.13"
auto_impl                 = "1.2.0"
backtrace                 = "0.3"
base64                    = "0.22.1"
bitflags                  = "2.5.0"
blake3                    = "1.5.4"
browserslist-rs           = "0.19.0"
bumpalo                   = "3.16.0"
bytes-str                 = "0.2.5"
cargo_metadata            = "0.18.1"
changesets                = "0.2.2"
chrono                    = "0.4.38"
codspeed-criterion-compat = "3.0.4"
compact_str               = "0.7.1"
console_error_panic_hook  = "0.1.7"
copyless                  = "0.1.5"
crc                       = "2.1.0"
criterion                 = "0.5.1"
dashmap                   = "5.5.3"
dialoguer                 = "0.10.2"
difference                = "2"
dragonbox_ecma            = "0.1.0"
either                    = "1.10.0"
enumset                   = "1.1.2"
flate2                    = "1.0"
getrandom                 = "0.3.3"
glob                      = "0.3.0"
globset                   = { version = "0.4.16", default-features = false }
hashbrown                 = "0.14.5"
hex                       = "0.4.3"
humansize                 = "2.1.3"
indexmap                  = "2.0.0"
is-macro                  = "0.3.5"
js-sys                    = "0.3.77"
jsonc-parser              = "0.26.2"
kstring                   = "2.0.0"
lazy_static               = "1.4.0"
lexical                   = "6.1.0"
lightningcss              = "1.0.0-alpha.68"
lru                       = "0.16.1"
memchr                    = "2.6.1"
miette                    = "7.6.0"
napi                      = { version = "3", default-features = false }
napi-build                = "2"
napi-derive               = { version = "3", default-features = false }
new_debug_unreachable     = "1.0.6"
nom                       = "7.1.3"
ntest                     = "0.7.2"
num-bigint                = "0.4.3"
num_cpus                  = "1.13.1"
once_cell                 = "1.19.0"
owo-colors                = "4.2.1"
par-core                  = { version = "2.0.0", default-features = false }
par-iter                  = "2.0.0"
parking_lot               = "0.12.1"
path-absolutize           = "3.0.11"
path-clean                = "1.0"
pathdiff                  = "0.2.1"
petgraph                  = "0.7.1"
phf                       = "0.11.2"
pretty_assertions         = "1.3"
proc-macro2               = "1.0.24"
quote                     = "1.0.7"
radix_fmt                 = "1.0.0"
rand                      = "0.8.5"
rayon                     = "1.7.0"
regex                     = "1.5.4"
regress                   = "0.10.3"
relative-path             = "1.6.1"
reqwest                   = "0.11.14"
rustc-hash                = "2"
ryu-js                    = "1.0.0"
scoped-tls                = "1.0.1"
semver                    = "1.0.20"
seq-macro                 = "0.3"
serde                     = "1.0.225"
serde-wasm-bindgen        = "0.6.5"
serde_derive              = "1.0.225"
serde_json                = "1.0.140"
sha1                      = "0.10.6"
sha2                      = "0.10.8"
shrink-to-fit             = "0.2.1"
siphasher                 = "0.3.9"
smallvec                  = "1.8.0"
smartstring               = "1.0.1"
smol_str                  = "0.2.0"
st-map                    = "0.2.0"
string_cache              = "0.8.7"
swc_sourcemap             = { version = "10.0.2", path = "crates/swc_sourcemap" }
syn                       = "2"
tempfile                  = "3.6.0"
termcolor                 = "1.0"
thiserror                 = "1.0.30"
tokio                     = { version = "1", default-features = false }
toml                      = "0.8.2"
tracing                   = "0.1.41"
tracing-chrome            = "0.7.2"
tracing-subscriber        = "0.3.20"
triomphe                  = "0.1.13"
unicode-id-start          = "1.2.0"
unicode-width             = "0.2.1"
url                       = "2.5.4"
vergen                    = { version = "9.0.0", default-features = false }
walkdir                   = "2.4.0"
wasi-common               = { version = "38", default-features = false }
wasm-bindgen              = "0.2.100"
wasm-bindgen-futures      = "0.4.50"
wasmer                    = { version = "6.1.0-rc.3", default-features = false }
wasmer-wasix              = { version = "0.601.0-rc.3", default-features = false }
wasmtime                  = { version = "38", default-features = false }


cbor4ii         = "1.2"
foldhash        = "0.1"
precomputed-map = "0.2"

[workspace.metadata.cargo-shear]
# `serde` is used when #[ast_node] is expanded
# the rests are used for enabling features
ignored = [
  "par-core",
  "serde",
  "napi",
  "napi-derive",
  "indexmap",
  "tracing",
  "num-bigint",
  "swc_ecma_utils",
  "swc_ecma_transforms_base",
  "getrandom",
]

[profile.release]
lto = "fat"

# debug = true
# opt-level = 'z'

# Strip debug symbols
strip = "symbols"

# Reduce binary size
codegen-units = 1

# Abort on panic to remove unwinding code
panic = "abort"

[profile.bench]
debug = true
lto   = true

# Optimize for iteration
[profile.dev.build-override]
opt-level = 3

[profile.dev.package."*"]
opt-level = 3


[profile.test.package.swc_ecma_minifier]
opt-level = 3

[profile.test.package.swc_ecma_transforms_optimization]
opt-level = 3

[profile.
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `ARCHITECTURE.md`
```markdown
# SWC architecture

This document gives a high level overview of SWC internals. You may find it useful if you want to contribute to SWC or if you are interested in the inner workings of SWC.

## Macros

<!-- TODO: fix link -->
<!-- See [blog post about SWC macros](https://swc.rs/blog/2020/01/04/pmutil#macros-built-with-pmutil). -->

SWC uses proc macro extensively to reduce work. Please see links below to know what each macro do.

-   [string_enum][]
-   [ast_node][]

And some adhoc-macros are used.

-   [parser_macros][]
-   [codegen_macros][]

These macro breaks macro hygiene.

## Structure

### [`/crates/swc_atoms`](crates/swc_atoms)

Handle string interning for the SWC project. The crate depends on [hstr](https://github.com/dudykr/ddbase).

### [`/crates/swc_common`](crates/swc_common)

Contains code related to span, hygiene and error reporting.

Also, it contains / re-exports codes for visitor pattern. `Visit<T>` is non-mutating visitor, while `Fold<T>` is a mutating visitor.

### [`/crates/swc_ecma_ast`](crates/swc_ecma_ast)

Contains AST nodes for javascript and typescript.

### [`/crates/swc_ecma_codegen`](crates/swc_ecma_codegen)

Converts javascript AST into javascript code.

### [`/crates/swc_ecma_parser`](crates/swc_ecma_parser)

Parses javascript and typescript

### [`/crates/swc_ecma_transforms_base`](crates/swc_ecma_transforms_base)

There are three core transforms named `resolver`, `hygiene`, `fixer`. Other transforms depend on them.

#### [`/crates/swc_ecma_transforms_base/src/resolver`](crates/swc_ecma_transforms_base/src/resolver)

This pass resolves and marks all identifiers in the file.

e.g.

```js
let a = 1;
{
    let a = 1;
}
```

becomes

```js
let a#0 = 1;
{
  let a#1 = 1;
}
```

where the number after the hash (`#`) denotes the hygiene id. If two identifiers have the same symbol but different hygiene ids, they are considered different.

#### [`/crates/swc_ecma_transforms_base/src/hygiene`](crates/swc_ecma_transforms_base/src/hygiene)

The hygiene pass actually changes symbols of identifiers with the same symbol but different hygiene ids to different symbols.

```js
let a#0 = 1;
{
  let a#1 = 2;
}
```

becomes

```js
let a = 1;
{
    let a1 = 2;
}
```

#### [`/crates/swc_ecma_transforms_base/src/fixer`](crates/swc_ecma_transforms_base/src/fixer)

Fixes broken AST. This allow us to simply fold types like `BinExpr` without caring about operator precedence.

It means,

```rust
let v = BinExpr {
    left: "1 + 2",
    op: "*",
    right: "3",
};
```

(other passes generate AST like this)

is converted into

```rust
let v = BinExpr {
    left: "(1 + 2)",
    op: "*",
    right: "3",
};
```

and printed as

```js
(1 + 2) * 3;
```

<!-- TODO: add correct references to files -->
<!-- #### `/ecmascript/transforms/src/compat`

Contains code related to converting new generation javascript code into code understood by old browsers.

#### `/ecmascript/transforms/src/modules`

Contains code related to transforming es6 modules to other modules.

#### `/ecmascript/transforms/src/optimization`

Contains code related to making code faster on runtime. Currently only a small set of optimizations is implemented. -->

## Tests

SWC uses the [official ecmascript conformance test suite called test262][test262] for testing.

Parser tests ensure that the parsed results of `test262/pass` are identical with `test262/pass-explicit`.

Codegen tests ensure that the generated code is equivalent to the golden fixture files located at [tests/references](crates/swc_ecma_codegen/tests).

[string_enum]: https://rustdoc.swc.rs/string_enum/derive.StringEnum.html
[ast_node]: https://rustdoc.swc.rs/ast_node/index.html
[parser_macros]: https://rustdoc.swc.rs/swc_ecma_parser_macros/index.html
[codegen_macros]: https://rustdoc.swc.rs/swc_ecma_codegen_macros/index.html
[test262]: https://github.com/tc39/test262

```

### Source: `CONTRIBUTING.md`
```markdown
# Contributing to SWC

Thank you for your interest in contributing to SWC! Good places to start are:

-   Reading this document
-   Reading the high-level structure of SWC in [ARCHITECTURE.md](ARCHITECTURE.md)
-   [E-easy][e-easy] labeled issues on the [issue tracker][issue-tracker]

## Code of Conduct

All contributors are expected to follow our [Code of Conduct].

## Bug reports

We can't fix what we don't know about, so please report problems. This
includes problems with understanding the documentation, unhelpful error messages,
and unexpected behavior.

You can open a new issue by following [this link][new-issues] and choosing one of the issue templates.

## Feature requests

Please feel free to open an issue using the [feature request template][new-issues].

## Working on issues

If you're looking for somewhere to start, check out the [E-easy][e-easy] and
[E-mentor][e-mentor] tags.

Feel free to ask for guidelines on how to tackle a problem on [Discord][discord] or open a
[new issue][new-issues]. This is especially important if you want to add new
features to SWC or make large changes to the already existing code-base.
The SWC core developers will do their best to provide help.

If you start working on an already-filed issue, post a comment on this issue to
let people know that somebody is working it. Feel free to ask for comments if
you are unsure about the solution you would like to submit.

We use the "fork and pull" model [described here][development-models], where
contributors push changes to their personal fork and create pull requests to
bring those changes into the source repository. This process is partly
automated: Pull requests are made against SWC's repository, tested and
reviewed. Once a change is approved to be merged, a friendly bot merges the
changes into an internal branch, runs the full test-suite on that branch
and only then merges into main. This ensures that SWC passes the test-suite at all times.

Steps to get started:

-   Fork SWC and create a branch from main for the issue you are working on.
-   Make sure you have the `make` utility installed, along with Rust and C/C++
    compilers.
-   Please adhere to the code style that you see around the location you are
    working on.
-   Commit as you go.
-   Include tests that cover all non-trivial code. The existing tests
    in `tests/` provide templates on how to test SWC's behavior in a
    sandbox-environment. The internal crate `testing` provides a vast amount
    of helpers to minimize boilerplate. See [`testing/lib.rs`] for an
    introduction to writing tests.
-   Run `cargo test` and make sure that it passes.
-   All code changes are expected to comply with the formatting suggested by `rustfmt`.
    You can use `rustup component add --toolchain nightly rustfmt-preview` to install `rustfmt` and use
    `rustfmt +nightly --unstable-features --skip-children` on the changed files to automatically format your code.
-   Push your commits to GitHub and create a pull request against the `swc-project/swc` `main` branch.

## Getting your development environment set up

### Optional CLI tools

CLI tools below will help development.
Note that these tools are optional.

-   [fd](https://github.com/sharkdp/fd)

This is used for performant file operations in git hooks.

---

After cloning the project there are a few steps required to get the project running.
For running all tests, take the following steps:

1. Fetch submodules to pull ECMAScript test suites.

    ```bash
    git submodule update --init --recursive
    ```

2. Install js dependencies.
   Ensure [Yarn Package Manager is installed](https://yarnpkg.com/getting-started/install)

    ```bash
    yarn
    ```

3. Setup some environment variables which is required for tests.

    ```bash
    export RUST_BACKTRACE=full
    export PATH="$PATH:$PWD/node_modules/.bin"
    export RUST_MIN_STACK=16777216
    ```

4. Install deno

    See [official install guide of deno](https://docs.deno.com/runtime/manual/getting_started/installation/) to install it.

5. Add wasm32-wasip1 target

    `rustup target add wasm32-wasip1`

6. Ensure you're using Node.JS >= 16

    Since tests make use of `atob` which was only introduced in node 16.

7. Run tests

    ```bash
    cargo test --all --no-default-features --features swc_v1 --features filesystem_cache
    ```

    Or

    ```bash
    cargo test --all --no-default-features --features swc_v2 --features filesystem_cache
    ```

    **TIP**: If you see errors while attempting to run the commands above, we usually do not run all tests at once. Instead, we run tests per package ([see below](#running-tests-per-package)), which you can use to verify your local setup.

## Running tests per package

While working on specific packages, individual tests can be run by specifying a package to the
cargo test runner, e.g.

```bash
cargo test -p swc_ecma_transforms --all-features
```

### Overriding a local project's `@swc/core` package

If you want to test your changes to SWC with a local project that uses `@swc/core`, you can use the `scripts/patch-project.sh` script to override the project's `@swc/core` dependency with your local version.

Run the patch script from the repo root, providing the path to your project as the only argument:

    ```bash
    ./scripts/patch-project.sh /path/to/your/project
    ```

The script will:

- Add necessary patches to `bindings/Cargo.toml`
- Update Cargo dependencies
- Build the project
- Update your project's `package.json` to use the local `@swc/core`

If `@swc/core` is not found in your project's dependencies, the script will provide instructions for adding it based on your package manager (yarn, npm, or pnpm).

To revert the changes:

1. Restore the original Cargo files in this repository:

    ```bash
    git restore bindings/Cargo.toml bindings/Cargo.lock
    ```

2. Update your overriden project's `package.json` to use the published version of `@swc/core`

## Pull requests

After the pull request is made, one of the SWC project developers will review your code.
The review-process will make sure that the proposed changes are sound.
Please give the assigned reviewer sufficient time, especially during weekends.
If you don't get a reply, you may ping the core developers on [Discord][discord].

A merge of SWC's main-branch and your changes is immediately queued
to be tested after the pull request is made. In case unforeseen
problems are discovered during this step (e.g. a failure on a platform you
originally did not develop on), you may ask for guidance. Push additional
commits to your branch to tackle these problems.

The reviewer might point out changes deemed necessary. Please add them as
extra commits; this ensures that the reviewer can see what has changed since
the code was previously reviewed. Large or tricky changes may require several
passes of review and changes.

Once the reviewer approves your pull request, a friendly bot picks it up
and merges it into the SWC `main` branch.

SWC uses changeset for changelog management with a bit of custom logic.
A changeset for SWC looks like this:

```markdown
---
swc_core: patch
swc_ecma_transforms_base: patch
---

fix(es/renamer): Check `preserved` in normal renaming mode
```

You need to list the `crate names: patch | minor | major` in the front matter (`---` section).
If you are not sure, you can skip it and the maintainer will help you.

## Contributing to the documentation

The SWC documentation can be found at [`swc-project/website`](https://github.com/swc-project/website/tree/main/pages/docs).

At the bottom of each page on [swc.rs](https://swc.rs) there is a `Edit this page on GitHub` button that immediately links to the right page to edit.

## Issue Triage

Sometimes an issue will stay open, even though the bug has been fixed. And
sometimes, the original bug may go stale because something has changed in the
meantime.

It can be helpful to go through older bug reports and make sure that they are
still valid. Load up an older issue, double check that it's still true, and
leave a comment letting us know if it is or is not. The [least recently
updated sort][lru] is good for finding issues like this.

Contributors with sufficient permissions on the SWC repository can help by
adding labels to triage issues:

-   Yellow, **A**-prefixed labels state which **area** of the project an issue
    relates to.

-   Magenta, **B**-prefixed labels identify bugs which are **blockers**.

-   Red, **C**-prefixed labels represent the **category** of an issue.
    In particular, **C-feature-request** marks _proposals_ for new features. If
    an issue is **C-feature-request**, but is not **Feature accepted**,
    then it was not thoroughly discussed, and might need some additional design
    or perhaps should be implemented as an external subcommand first. Ping
    `@swc-project/swc` if you want to send a PR for an such issue.

-   Green, **E**-prefixed labels explain the level of **experience** or
    **effort** necessary to fix the issue. [**E-mentor**][e-mentor] issues also
    have some instructions on how to get started.

-   Purple gray, **O**-prefixed labels are the **operating system** or platform
    that this issue is specific to.

-   Orange, **P**-prefixed labels indicate a bug's **priority**.
-   Light orange, **L**-prefixed labels indicate language related to the bug.

[gist]: https://gist.github.com/
[new-issues]: https://github.com/swc-project/swc/issues/new/choose
[e-easy]: https://github.com/swc-project/swc/labels/E-easy
[e-mentor]: https://github.com/swc-project/swc/labels/E-mentor
[code of conduct]: https://www.rust-lang.org/conduct.html
[development-models]: https://docs.github.com/en/pull-requests/collaborating-with-pull-requests/getting-started/about-collaborative-development-models
[discord]: https://discord.com/invite/GnHbXTdZz6
[`testing/lib.rs`]: https://github.com/swc-project/swc/blob/main/crates/testing/src/lib.rs
[irlo]: https://internals.rust-lang.org/
[lru]: https://docs.github.com/en/search-github/getting-started-with-searching-on-github/sorting-search-results#sort-by-updated-date
[subcommands]: https://doc.rust-lang.org/cargo/reference/external-tools.html#custom-subcommands
[issue-tracker]: https://github.com/swc-project/swc/issues

```

### Source: `README.md`
```markdown
<p align="center">
  <a href="https://swc.rs/">
    <img alt="swc" src="https://raw.githubusercontent.com/swc-project/logo/master/swc.png" width="546">
  </a>
</p>

<p align="center">
  Make the web (development) faster.
</p>

<p align="center">
  <a href="https://www.npmjs.com/package/@swc/core"><img alt="downloads (@swc/core)" src="https://img.shields.io/npm/dm/@swc/core?label=downloads%20%28%40swc%2Fcore%29"></a>
  <a href="https://www.npmjs.com/package/@swc/counter?activeTab=dependents"><img alt="downloads (3rd party)" src="https://img.shields.io/npm/dm/@swc/counter?label=downloads%20%283rd%20party%29"></a>
</p>
<p align="center">
  <a href="https://crates.io/crates/swc_ecma_parser"><img alt="undefined" src="https://img.shields.io/crates/d/swc_ecma_parser.svg?label=crates.io%20downloads"></a>
  <a href="https://github.com/swc-project/swc/releases/latest"><img alt="GitHub release (latest SemVer)" src="https://img.shields.io/github/v/release/swc-project/swc"></a>
</p>
<p align="center">
  <img alt="GitHub code size in bytes" src="https://img.shields.io/github/languages/code-size/swc-project/swc">
  <a href="https://github.com/swc-project/swc/blob/main/package.json#L22"><img alt="node-current (scoped)" src="https://img.shields.io/node/v/@swc/core"></a>
</p>
<p align="center">
  <a href="https://discord.com/invite/GnHbXTdZz6"><img alt="Discord" src="https://img.shields.io/discord/889779439272075314"></a>
</p>

SWC (stands for `Speedy Web Compiler`) is a super-fast TypeScript / JavaScript compiler written in Rust. It's a library for Rust and JavaScript at the same time. If you are using SWC from Rust, see [rustdoc](https://rustdoc.swc.rs/swc/) and for most users, your entry point for using the library will be [parser](https://rustdoc.swc.rs/swc_ecma_parser/).

Also, SWC tries to ensure that

> If you select the latest version of each crates, it will work

for rust users.

MSRV of crates is currently `1.73`.

To update all SWC crates you use, you can run `curl https://raw.githubusercontent.com/swc-project/swc/main/scripts/update-all-swc-crates.sh | bash -s`. This script will update all dependencies to the latest version and run `cargo build` to ensure that everything works.
Note that you need

-   `jq`
-   `cargo upgrade`

command to run the script.

Supported Node Versions:

-   Node v10+ for usage
-   Node v20+ for development

---

If you are using SWC from JavaScript, please refer to [docs on the website](https://swc.rs/docs/installation/).

# Documentation

Check out the documentation [in the website](https://swc.rs/docs/installation/).

# Features

Please see [comparison with babel](https://swc.rs/docs/migrating-from-babel).

# Performance

Please see [benchmark results](https://swc.rs/docs/benchmark-transform) on the website.

# Supporting development

<h2 align="center">Supporting swc</h2>

## Star History

[![Star History Chart](https://api.star-history.com/svg?repos=swc-project/swc&type=Timeline)](https://www.star-history.com/#swc-project/swc&Timeline)

## Powered by

[![JetBrains logo.](https://resources.jetbrains.com/storage/products/company/brand/logos/jetbrains.svg)](https://jb.gg/OpenSourceSupport)

## Sponsors

<p align="center">
  <a href="https://opencollective.com/swc">
    <img src="https://raw.githubusercontent.com/swc-project/swc-sponsor-images/main/sponsors.svg" alt="Sponsors">
  </a>
</p>

SWC is a community-driven project, and is maintained by a group of [volunteers](https://swc.rs/docs/team). If you'd like to help support the future of the project, please consider:

-   Giving developer time on the project. (Message us on [Discord](https://discord.gg/GnHbXTdZz6) (preferred) or [Github discussions](https://github.com/swc-project/swc/discussions) for guidance!)
-   Giving funds by becoming a sponsor (see https://opencollective.com/swc)!

## Contributing

See [CONTRIBUTING.md](CONTRIBUTING.md). You may also find the architecture
documentation useful ([ARCHITECTURE.md](ARCHITECTURE.md)).

## License

SWC is primarily distributed under the terms of the Apache License (Version 2.0).

See [LICENSE](LICENSE) for details.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
