# Technical System Context: pola-rs/polars

**Repository URL:** https://github.com/pola-rs/polars
**Primary Language:** Rust
**Description:** Extremely fast Query Engine for DataFrames, written in Rust

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .gitattributes
- .github/
  - CODEOWNERS
  - CODE_OF_CONDUCT.md
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - codecov.yml
  - dependabot.yml
  - issue-labeler.yml
  - pr-title-checker-config.json
  - pull_request_template.md
  - release-drafter-python.yml
  - release-drafter-rust.yml
  - release-drafter.yml
  - scripts/
  - workflows/
- .gitignore
- .typos.toml
- AI_POLICY.md
- CONTRIBUTING.md
- Cargo.lock
- Cargo.toml
- LICENSE
- Makefile
- README.md
- SECURITY.md
- crates/
  - Makefile
  - clippy.toml
  - polars-arrow/
  - polars-buffer/
  - polars-compute/
  - polars-config/
  - polars-core/
  - polars-dtype/
  - polars-dylib/
  - polars-error/
  - polars-expr/
  - polars-ffi/
  - polars-io/
  - polars-json/
  - polars-lazy/
  - polars-mem-engine/
  - polars-ooc/
  - polars-ops/
  - polars-parquet/
  - polars-plan/
  - polars-python/
  - polars-row/
  - polars-schema/
  - polars-sql/
  - polars-stream/
  - polars-testing/
  - polars-time/
  - polars-utils/
  - polars/
- deny.toml
- docs/
  - README.md
  - assets/
  - mlc-config.json
  - source/
- dprint.json
- examples/
  - datasets/
- flake.lock
- flake.nix
- mkdocs.yml
- py-polars/
  - LICENSE
  - Makefile
  - README.md
  - debug/
  - docs/
  - pyproject.toml
  - requirements-ci.txt
  - requirements-dev.txt
  - requirements-lint.txt
  - runtime/
  - rust-toolchain.toml
  - src/
  - tests/
- pyo3-polars/
  - LICENSE
  - README.md
  - example/
  - pyo3-polars-derive/
  - pyo3-polars/
- rust-toolchain.toml
- rustfmt.toml
- tools/
  - cargo-fail-warning.py
  - update-cargo-env.py
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `Cargo.toml`
```toml
[workspace]
resolver = "2"
members = [
  "crates/*",
  "docs/source/src/rust",
  "py-polars/runtime/polars-runtime-32",
  "py-polars/runtime/polars-runtime-64",
  "py-polars/runtime/polars-runtime-compat",
  "pyo3-polars/example/derive_expression/expression_lib",
  "pyo3-polars/example/extend_polars_python_dispatch/extend_polars",
  "pyo3-polars/example/io_plugin/io_plugin",
  "pyo3-polars/pyo3-polars",
  "pyo3-polars/pyo3-polars-derive",
]
default-members = [
  "crates/*",
]

[workspace.package]
version = "0.53.0"
authors = ["Ritchie Vink <ritchie46@gmail.com>"]
edition = "2024"
homepage = "https://www.pola.rs/"
license = "MIT"
repository = "https://github.com/pola-rs/polars"

[workspace.dependencies]
aho-corasick = "1.1"
arboard = { version = "3.4.0", default-features = false }
argminmax = { version = "0.6.3", default-features = false, features = ["float", "half"] }
async-channel = { version = "2.3.1" }
async-trait = { version = "0.1.59" }
atoi_simd = "0.17"
atomic-waker = "1"
avro-schema = { version = "0.3" }
base64 = "0.22.0"
bigdecimal = "0.4.8"
bincode = { version = "2.0", features = ["serde", "std"] }
bitflags = "2"
blake3 = { version = "1.8.2" }
boxcar = "0.2.12"
bytemuck = { version = "1.22", features = ["derive", "extern_crate_alloc"] }
bytes = { version = "1.11" }
chrono = { version = "0.4.42", default-features = false, features = ["std"] }
chrono-tz = "0.10"
color-backtrace = { version = "0.7.2", default-features = false, features = ["use-btparse-crate"] }
compact_str = { version = "0.9.0", features = ["serde"] }
crossbeam-channel = "0.5.15"
crossbeam-deque = "0.8.5"
crossbeam-queue = "0.3"
crossbeam-utils = "0.8.20"
either = "1.14"
ethnum = "1.3.2"
fallible-streaming-iterator = "0.1.9"
fast-float2 = { version = "^0.2.2" }
flate2 = { version = "1", default-features = false }
foldhash = "0.2.0"
futures = "0.3.25"
getrandom = "0.3"
half = { version = "2.7.1", features = ["num-traits"] }
hashbrown = { version = "0.16.0", features = ["rayon", "serde"] }
hex = "0.4.3"
indexmap = { version = "2.12", features = ["std", "serde"] }
itoa = "1.0.6"
libc = "0.2"
libloading = "0.9.0"
libm = "0.2"
memchr = "2.6"
memmap = { package = "memmap2", version = "0.9" }
ndarray = { version = "0.17", default-features = false }
num-bigint = "0.4.6"
num-derive = "0.4.2"
num-traits = "0.2"
numpy = "0.28"
object_store = { version = "0.13.1", default-features = false, features = ["fs"] }
parking_lot = "0.12"
percent-encoding = "2.3"
pin-project-lite = "0.2"
proptest = { version = "1.6", default-features = false, features = ["std"] }
pyo3 = "0.28"
rand = "0.9"
rand_distr = "0.5"
raw-cpuid = "11"
rayon = "1.9"
recursive = "0.1"
regex = "1.9"
regex-syntax = "0.8.5"
reqwest = { version = "0.12", default-features = false }
rmp-serde = "1.3"
rustflags = "0.1.7"
schemars = { version = "0.9.0", features = ["preserve_order"] }
serde = { version = "1.0.188", features = ["derive", "rc"] }
serde_json = "1"
serde_stacker = "0.1.12"
sha2 = "0.10"
simd-json = { version = "0.17", features = ["known-key", "128bit"] }
simdutf8 = "0.1.4"
slotmap = "1"
sqlparser = { version = "0.60", features = ["visitor"] }
stacker = "0.1"
streaming-iterator = "0.1.9"
strength_reduce = "0.2"
strum = "0.27"
strum_macros = "0.27"
tokio = { version = "1.44", default-features = false }
unicode-normalization = "0.1.24"
unicode-reverse = "1.0.8"
uuid = { version = "1.15.1", features = ["v4", "v7"] }
version_check = "0.9.4"
xxhash-rust = { version = "0.8.6", features = ["xxh3"] }
zmij = "1.0.0"
zstd = "0.13"

polars = { version = "0.53.0", path = "crates/polars", default-features = false }
polars-buffer = { version = "0.53.0", path = "crates/polars-buffer", default-features = false }
polars-compute = { version = "0.53.0", path = "crates/polars-compute", default-features = false }
polars-config = { version = "0.53.0", path = "crates/polars-config", default-features = false }
polars-core = { version = "0.53.0", path = "crates/polars-core", default-features = false }
polars-dtype = { version = "0.53.0", path = "crates/polars-dtype", default-features = false }
polars-dylib = { version = "0.53.0", path = "crates/polars-dylib", default-features = false }
polars-error = { version = "0.53.0", path = "crates/polars-error", default-features = false }
polars-expr = { version = "0.53.0", path = "crates/polars-expr", default-features = false }
polars-ffi = { version = "0.53.0", path = "crates/polars-ffi", default-features = false }
polars-io = { version = "0.53.0", path = "crates/polars-io", default-features = false }
polars-json = { version = "0.53.0", path = "crates/polars-json", default-features = false }
polars-lazy = { version = "0.53.0", path = "crates/polars-lazy", default-features = false }
polars-mem-engine = { version = "0.53.0", path = "crates/polars-mem-engine", default-features = false }
polars-ooc = { version = "0.53.0", path = "crates/polars-ooc", default-features = false }
polars-ops = { version = "0.53.0", path = "crates/polars-ops", default-features = false }
polars-parquet = { version = "0.53.0", path = "crates/polars-parquet", default-features = false }
polars-plan = { version = "0.53.0", path = "crates/polars-plan", default-features = false }
polars-python = { version = "0.53.0", path = "crates/polars-python", default-features = false }
polars-row = { version = "0.53.0", path = "crates/polars-row", default-features = false }
polars-schema = { version = "0.53.0", path = "crates/polars-schema", default-features = false }
polars-sql = { version = "0.53.0", path = "crates/polars-sql", default-features = false }
polars-stream = { version = "0.53.0", path = "crates/polars-stream", default-features = false }
polars-testing = { version = "0.53.0", path = "crates/polars-testing", default-features = false }
polars-time = { version = "0.53.0", path = "crates/polars-time", default-features = false }
polars-utils = { version = "0.53.0", path = "crates/polars-utils", default-features = false }
pyo3-polars = { version = "0.26.0", path = "pyo3-polars/pyo
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Polars

Thanks for taking the time to contribute! We appreciate all contributions, from reporting bugs to
implementing new features.

Please refer to the [contributing section](https://docs.pola.rs/development/contributing/) of our
documentation to get started.

We look forward to your contributions!

```

### Source: `README.md`
```markdown
<h1 align="center">
  <a href="https://pola.rs">
    <img src="https://raw.githubusercontent.com/pola-rs/polars-static/master/banner/polars_github_banner.svg" alt="Polars logo">
  </a>
</h1>

<div align="center">
  <a href="https://crates.io/crates/polars">
    <img src="https://img.shields.io/crates/v/polars.svg" alt="crates.io Latest Release"/>
  </a>
  <a href="https://pypi.org/project/polars/">
    <img src="https://img.shields.io/pypi/v/polars.svg" alt="PyPi Latest Release"/>
  </a>
  <a href="https://www.npmjs.com/package/nodejs-polars">
    <img src="https://img.shields.io/npm/v/nodejs-polars.svg" alt="NPM Latest Release"/>
  </a>
  <a href="https://community.r-multiverse.org/polars">
    <img src="https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fcommunity.r-multiverse.org%2Fapi%2Fpackages%2Fpolars&query=%24.Version&label=r-multiverse" alt="R-multiverse Latest Release"/>
  </a>
  <a href="https://doi.org/10.5281/zenodo.7697217">
    <img src="https://zenodo.org/badge/DOI/10.5281/zenodo.7697217.svg" alt="DOI Latest Release"/>
  </a>
</div>

<p align="center">
  <b>Documentation</b>:
  <a href="https://docs.pola.rs/api/python/stable/reference/index.html">Python</a>
  -
  <a href="https://docs.rs/polars/latest/polars/">Rust</a>
  -
  <a href="https://pola-rs.github.io/nodejs-polars/index.html">Node.js</a>
  -
  <a href="https://pola-rs.github.io/r-polars/index.html">R</a>
  |
  <b>StackOverflow</b>:
  <a href="https://stackoverflow.com/questions/tagged/python-polars">Python</a>
  -
  <a href="https://stackoverflow.com/questions/tagged/rust-polars">Rust</a>
  -
  <a href="https://stackoverflow.com/questions/tagged/nodejs-polars">Node.js</a>
  -
  <a href="https://stackoverflow.com/questions/tagged/r-polars">R</a>
  |
  <a href="https://docs.pola.rs/">User guide</a>
  |
  <a href="https://discord.gg/4UfP5cfBE7">Discord</a>
</p>

## Polars: Extremely fast Query Engine for DataFrames, written in Rust

Polars is an analytical query engine written for DataFrames. It is designed to be fast, easy to use
and expressive. Key features are:

- Lazy | Eager execution
- Streaming (larger-than-RAM datasets)
- Query optimization
- Multi-threaded
- Written in Rust
- SIMD
- Powerful expression API
- Front end in Python | Rust | NodeJS | R | SQL
- [Apache Arrow Columnar Format](https://arrow.apache.org/docs/format/Columnar.html)

To learn more, read the [user guide](https://docs.pola.rs/).

## Performance 🚀🚀

### Blazingly fast

Polars is very fast. In fact, it is one of the best performing solutions available. See the
[PDS-H benchmarks](https://www.pola.rs/benchmarks.html) results.

### Lightweight

Polars is also very lightweight. It comes with zero required dependencies, and this shows in the
import times:

- polars: 70ms
- numpy: 104ms
- pandas: 520ms

### Handles larger-than-RAM data

If you have data that does not fit into memory, Polars' query engine is able to process your query
(or parts of your query) in a streaming fashion. This drastically reduces memory requirements, so
you might be able to process your 250GB dataset on your laptop. Collect with
`collect(engine='streaming')` to run the query streaming.

## Setup

### Python

Install the latest Polars version with:

```sh
pip install polars
```

See the [User Guide](https://docs.pola.rs/user-guide/installation/#feature-flags) for more details
on optional dependencies

To see the current Polars version and a full list of its optional dependencies, run:

```python
pl.show_versions()
```

## Contributing

Want to contribute? Read our [contributing guide](https://docs.pola.rs/development/contributing/).

## Managed/Distributed Polars

Do you want a managed solution or scale out to distributed clusters? Consider our
[offering](https://cloud.pola.rs/) and help the project!

## Python: compile Polars from source

If you want a bleeding edge release or maximal performance you should compile Polars from source.

This can be done by going through the following steps in sequence:

1. Install the latest [Rust compiler](https://www.rust-lang.org/tools/install)
2. Install [maturin](https://maturin.rs/): `pip install maturin`
3. `cd py-polars` and choose one of the following:
   - `make build`, slow binary with debug assertions and symbols, fast compile times
   - `make build-release`, fast binary without debug assertions, minimal debug symbols, long compile
     times
   - `make build-nodebug-release`, same as build-release but without any debug symbols, slightly
     faster to compile
   - `make build-debug-release`, same as build-release but with full debug symbols, slightly slower
     to compile
   - `make build-dist-release`, fastest binary, extreme compile times

By default the binary is compiled with optimizations turned on for a modern CPU. Specify `LTS_CPU=1`
with the command if your CPU is older and does not support e.g. AVX2.

Note that the Rust crate implementing the Python bindings is called `py-polars` to distinguish from
the wrapped Rust crate `polars` itself. However, both the Python package and the Python module are
named `polars`, so you can `pip install polars` and `import polars`.

## Using custom Rust functions in Python

Extending Polars with UDFs compiled in Rust is easy. We expose PyO3 extensions for `DataFrame` and
`Series` data structures. See more in https://github.com/pola-rs/polars/tree/main/pyo3-polars.

## Going big...

Do you expect more than 2^32 (~4.2 billion) rows? Compile Polars with the `bigidx` feature flag or,
for Python users, install `pip install polars[rt64]`.

Don't use this unless you hit the row boundary as the default build of Polars is faster and consumes
less memory.

## Legacy

Do you want Polars to run on an old CPU (e.g. dating from before 2011), or on an `x86-64` build of
Python on Apple Silicon under Rosetta? Install `pip install polars[rtcompat]`. This version of
Polars is compiled without [AVX](https://en.wikipedia.org/wiki/Advanced_Vector_Extensions) target
features.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
