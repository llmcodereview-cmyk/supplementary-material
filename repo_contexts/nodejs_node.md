# Technical System Context: nodejs/node

**Repository URL:** https://github.com/nodejs/node
**Primary Language:** JavaScript
**Description:** Node.js JavaScript runtime ✨🐢🚀✨

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .configurations/
  - configuration.dsc.yaml
  - configuration.vsBuildTools.dsc.yaml
  - configuration.vsEnterprise.dsc.yaml
  - configuration.vsProfessional.dsc.yaml
- .cpplint
- .devcontainer/
  - base/
- .editorconfig
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - SUPPORT.md
  - actions/
  - codeql-config.yml
  - dependabot.yml
  - label-pr-config.yml
  - workflows/
- .gitignore
- .gitpod.yml
- .mailmap
- .npmrc
- .nycrc
- .yamllint.yaml
- BSDmakefile
- BUILD.gn
- BUILDING.md
- CHANGELOG.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- GOVERNANCE.md
- LICENSE
- Makefile
- README.md
- SECURITY.md
- android-configure
- android-patches/
  - trap-handler.h.patch
- android_configure.py
- benchmark/
  - README.md
  - _benchmark_progress.js
  - _cli.R
  - _cli.js
  - _http-benchmarkers.js
  - _test-double-benchmarker.js
  - abort_controller/
  - assert/
  - async_hooks/
  - bar.R
  - blob/
  - buffers/
  - calibrate-n.js
  - child_process/
  - cluster/
  - common.js
  - compare.R
  - compare.js
  - console/
  - cpu.sh
  - crypto/
  - dgram/
  - diagnostics_channel/
  - dns/
  - domain/
  - error/
  - es/
  - eslint.config_partial.mjs
  - esm/
  - events/
  - ffi/
  - fixtures/
  - fs/
  - http/
  - http2/
  - https/
  - internal/
  - mime/
  - misc/
  - module/
  - napi/
  - net/
  - os/
  - path/
  - perf_hooks/
  - permission/
  - process/
  - querystring/
  - readline/
  - run.js
  - scatter.R
  - scatter.js
  - source_map/
  - sqlite/
  - streams/
  - string_decoder/
  - test_runner/
  - timers/
  - tls/
  - ts/
  - url/
  - util/
  - v8/
  - validators/
  - vm/
  - websocket/
  - webstorage/
  - webstreams/
  - worker/
  - zlib/
- codecov.yml
- common.gypi
- configure
- configure.py
- deps/
  - LIEF/
  - acorn/
  - ada/
  - amaro/
  - brotli/
  - cares/
  - corepack/
  - crates/
  - googletest/
  - histogram/
  - icu-small/
  - inspector_protocol/
  - libffi/
  - llhttp/
  - merve/
  - minimatch/
  - nbytes/
  - ncrypto/
  - nghttp2/
  - ngtcp2/
  - npm/
  - openssl/
  - perfetto/
  - postject/
  - simdjson/
  - sqlite/
  - undici/
  - uv/
  - uvwasi/
  - v8/
  - zlib/
  - zstd/
- doc/
  - README.md
  - abi_version_registry.json
  - api/
  - changelogs/
  - contributing/
  - eslint.config_partial.mjs
  - full-white-stripe.jpg
  - node-config-schema.json
  - node.1
  - osx_installer_logo.png
  - thin-white-stripe.jpg
  - type-map.json
- eslint.config.mjs
- glossary.md
- lib/
  - _http_agent.js
  - _http_client.js
  - _http_common.js
  - _http_incoming.js
  - _http_outgoing.js
  - _http_server.js
  - _tls_common.js
  - _tls_wrap.js
  - assert.js
  - assert/
  - async_hooks.js
  - buffer.js
  - child_process.js
  - cluster.js
  - console.js
  - constants.js
  - crypto.js
  - dgram.js
  - diagnostics_channel.js
  - dns.js
  - dns/
  - domain.js
  - eslint.config_partial.mjs
  - events.js
  - ffi.js
  - fs.js
  - fs/
  - http.js
  - http2.js
  - https.js
  - inspector.js
  - inspector/
  - internal/
  - module.js
  - net.js
  - os.js
  - path.js
  - path/
  - perf_hooks.js
  - process.js
  - punycode.js
  - querystring.js
  - quic.js
  - readline.js
  - readline/
  - repl.js
  - sea.js
  - sqlite.js
  - stream.js
  - stream/
  - string_decoder.js
  - sys.js
  - test.js
  - test/
  - timers.js
  - timers/
  - tls.js
  - trace_events.js
  - tty.js
  - url.js
  - util.js
  - util/
  - v8.js
  - vm.js
  - wasi.js
  - worker_threads.js
  - zlib.js
  - zlib/
- node.gni
- node.gyp
- node.gypi
- onboarding.md
- pyproject.toml
- shell.nix
- src/
  - .clang-tidy
  - README.md
  - acorn_version.h
  - aliased_buffer-inl.h
  - aliased_buffer.h
  - aliased_struct-inl.h
  - aliased_struct.h
  - amaro_version.h
  - api/
  - async_context_frame.cc
  - async_context_frame.h
  - async_wrap-inl.h
  - async_wrap.cc
  - async_wrap.h
  - base_object-inl.h
  - base_object.cc
  - base_object.h
  - base_object_types.h
  - blob_serializer_deserializer-inl.h
  - blob_serializer_deserializer.h
  - builtin_info.cc
  - builtin_info.h
  - callback_queue-inl.h
  - callback_queue.h
  - cares_wrap.cc
  - cares_wrap.h
  - cleanup_queue-inl.h
  - cleanup_queue.cc
  - cleanup_queue.h
  - compile_cache.cc
  - compile_cache.h
  - connect_wrap.cc
  - connect_wrap.h
  - connection_wrap.cc
  - connection_wrap.h
  - cppgc_helpers-inl.h
  - cppgc_helpers.cc
  - cppgc_helpers.h
  - crypto/
  - dataqueue/
  - debug_utils-inl.h
  - debug_utils.cc
  - debug_utils.h
  - diagnosticfilename-inl.h
  - embedded_data.cc
  - embedded_data.h
  - encoding_binding.cc
  - encoding_binding.h
  - env-inl.h
  - env.cc
  - env.h
  - env_properties.h
  - ffi/
  - fs_event_wrap.cc
  - handle_wrap.cc
  - handle_wrap.h
  - heap_utils.cc
  - histogram-inl.h
  - histogram.cc
  - histogram.h
  - inspector/
  - inspector_agent.cc
  - inspector_agent.h
  - inspector_io.cc
  - inspector_io.h
  - inspector_js_api.cc
  - inspector_profiler.cc
  - inspector_profiler.h
  - inspector_socket.cc
  - inspector_socket.h
  - inspector_socket_server.cc
  - inspector_socket_server.h
  - internal_only_v8.cc
  - js_native_api.h
  - js_native_api_types.h
  - js_native_api_v8.cc
  - js_native_api_v8.h
  - js_native_api_v8_internals.h
  - js_stream.cc
  - js_stream.h
  - js_udp_wrap.cc
  - json_utils.cc
  - json_utils.h
  - large_pages/
  - lru_cache-inl.h
  - memory_tracker-inl.h
  - memory_tracker.h
  - module_wrap.cc
  - module_wrap.h
  - node.cc
  - node.h
  - node_api.cc
  - node_api.h
  - node_api_internals.h
  - node_api_types.h
  - node_binding.cc
  - node_binding.h
  - node_blob.cc
  - node_blob.h
  - node_bob-inl.h
  - node_bob.h
  - node_buffer.cc
  - node_buffer.h
  - node_builtins.cc
  - node_builtins.h
  - node_cjs_lexer.cc
  - node_config.cc
  - node_config_file.cc
  - node_config_file.h
  - node_constants.cc
  - node_constants.h
  - node_context_data.h
  - node_contextify.cc
  - node_contextify.h
  - node_credentials.cc
  - node_crypto.cc
  - node_crypto.h
  - node_debug.cc
  - node_debug.h
  - node_diagnostics_channel.cc
  - node_diagnostics_channel.h
  - node_dir.cc
  - node_dir.h
  - node_dotenv.cc
  - node_dotenv.h
  - node_env_var.cc
  - node_errors.cc
  - node_errors.h
  - node_exit_code.h
  - node_external_reference.cc
  - node_external_reference.h
  - node_ffi.cc
  - node_ffi.h
  - node_file-inl.h
  - node_file.cc
  - node_file.h
  - node_file_utils.cc
  - node_file_utils.h
  - node_hash.h
  - node_http2.cc
  - node_http2.h
  - node_http2_state.h
  - node_http_common-inl.h
  - node_http_common.h
  - node_http_parser.cc
  - node_i18n.cc
  - node_i18n.h
  - node_internals.h
  - node_locks.cc
  - node_locks.h
  - node_main.cc
  - node_main_instance.cc
  - node_main_instance.h
  - node_mem-inl.h
  - node_mem.h
  - node_messaging.cc
  - node_messaging.h
  - node_metadata.cc
  - node_metadata.h
  - node_modules.cc
  - node_modules.h
  - node_mutex.h
  - node_object_wrap.h
  - node_options-inl.h
  - node_options.cc
  - node_options.h
  - node_os.cc
  - node_perf.cc
  - node_perf.h
  - node_perf_common.h
  - node_platform.cc
  - node_platform.h
  - node_postmortem_metadata.cc
  - node_process-inl.h
  - node_process.h
  - node_process_events.cc
  - node_process_methods.cc
  - node_process_object.cc
  - node_profiling.cc
  - node_profiling.h
  - node_realm-inl.h
  - node_realm.cc
  - node_realm.h
  - node_report.cc
  - node_report.h
  - node_report_module.cc
  - node_report_utils.cc
  - node_revert.h
  - node_root_certs.h
  - node_sea.cc
  - node_sea.h
  - node_sea_bin.cc
  - node_serdes.cc
  - node_shadow_realm.cc
  - node_shadow_realm.h
  - node_snapshot_builder.h
  - node_snapshot_stub.cc
  - node_snapshotable.cc
  - node_snapshotable.h
  - node_sockaddr-inl.h
  - node_sockaddr.cc
  - node_sockaddr.h
  - node_sqlite.cc
  - node_sqlite.h
  - node_stat_watcher.cc
  - node_stat_watcher.h
  - node_symbols.cc
  - node_task_queue.cc
  - node_task_runner.cc
  - node_task_runner.h
  - node_threadsafe_cow-inl.h
  - node_threadsafe_cow.h
  - node_trace_events.cc
  - node_types.cc
  - node_union_bytes.h
  - node_url.cc
  - node_url.h
  - node_url_pattern.cc
  - node_url_pattern.h
  - node_util.cc
  - node_v8.cc
  - node_v8.h
  - node_v8_embedder.h
  - node_v8_platform-inl.h
  - node_version.h
  - node_wasi.cc
  - node_wasi.h
  - node_wasm_web_api.cc
  - node_wasm_web_api.h
  - node_watchdog.cc
  - node_watchdog.h
  - node_webstorage.cc
  - node_webstorage.h
  - node_worker.cc
  - node_worker.h
  - node_zlib.cc
  - path.cc
  - path.h
  - permission/
  - pipe_wrap.cc
  - pipe_wrap.h
  - process_wrap.cc
  - quic/
  - req_wrap-inl.h
  - req_wrap.h
  - res/
  - signal_wrap.cc
  - spawn_sync.cc
  - spawn_sync.h
  - stream_base-inl.h
  - stream_base.cc
  - stream_base.h
  - stream_pipe.cc
  - stream_pipe.h
  - stream_wrap.cc
  - stream_wrap.h
  - string_bytes.cc
  - string_bytes.h
  - string_decoder-inl.h
  - string_decoder.cc
  - string_decoder.h
  - tcp_wrap.cc
  - tcp_wrap.h
  - threadpoolwork-inl.h
  - timer_wrap-inl.h
  - timer_wrap.cc
  - timer_wrap.h
  - timers.cc
  - timers.h
  - tracing/
  - tty_wrap.cc
  - tty_wrap.h
  - udp_wrap.cc
  - udp_wrap.h
  - undici_version.h
  - util-inl.h
  - util.cc
  - util.h
  - uv.cc
  - zlib_version.h
- test/
  - README.md
  - abort/
  - addons/
  - async-hooks/
  - benchmark/
  - cctest/
  - client-proxy/
  - common/
  - doctool/
  - embedding/
  - es-module/
  - eslint.config_partial.mjs
  - ffi/
  - fixtures/
  - fuzzers/
  - internet/
  - js-native-api/
  - known_issues/
  - message/
  - module-hooks/
  - node-api/
  - nop/
  - overlapped-checker/
  - parallel/
  - pseudo-tty/
  - pummel/
  - report/
  - root.status
  - sea/
  - sequential/
  - sqlite/
  - system-ca/
  - test-runner/
  - test426/
  - testpy/
  - tick-processor/
  - tools/
  - v8-updates/
  - wasi/
  - wasm-allocation/
  - wpt/
- tools/
  - actions/
  - build_addons.py
  - certdata.txt
  - checkimports.py
  - clang-format/
  - compress_json.py
  - configure.d/
  - copyfile.py
  - cpplint.py
  - create_android_makefiles
  - create_expfile.sh
  - dep_updaters/
  - doc/
  - enable_fips_include.py
  - eslint-rules/
  - eslint/
  - executable_wrapper.h
  - find-inactive-collaborators.mjs
  - find-inactive-tsc.mjs
  - gen_node_def.cc
  - generate_config_gypi.py
  - getmoduleversion.py
  - getnapibuildversion.py
  - getnodeversion.py
  - gyp/
  - gyp_node.py
  - gypi_to_gn.py
  - icu/
  - inspector_protocol/
  - install.py
  - js2c.cc
  - license-builder.sh
  - license2rtf.mjs
  - lint-md/
  - lint-pr-url.mjs
  - lint-readme-lists.mjs
  - lint-sh.mjs
  - lsan_suppressions.txt
  - macos-firewall.sh
  - macos-installer/
  - make-v8.sh
  - merge-wpt-reports.mjs
  - mk-ca-bundle.pl
  - mkssldef.py
  - msvs/
  - nix/
  - osx-codesign.sh
  - osx-entitlements.plist
  - osx-notarize.sh
  - osx-productsign.sh
  - pip/
  - prepare_lief.py
  - pseudo-tty.py
  - release.sh
  - run-valgrind.py
  - run-worker.js
  - search_files.py
  - sign.bat
  - snapshot/
  - specialize_node_d.py
  - test-npm-package.js
  - test-v8.bat
  - test.py
  - utils.py
  - v8-json-to-junit.py
  - v8/
  - v8_gypfiles/
  - valgrind.supp
  - zos/
- tsconfig.json
- typings/
  - globals.d.ts
  - internalBinding/
  - primordials.d.ts
- unofficial.gni
- vcbuild.bat
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[tool.ruff]
exclude = [
  "deps",
  "tools/cpplint.py",
  "tools/gyp",
  "tools/inspector_protocol",
  "tools/eslint/node_modules"
]
line-length = 172
target-version = "py310"

[tool.ruff.lint]
select = [
  "ASYNC",  # flake8-async
  "C90",    # McCabe cyclomatic complexity
  "E",      # pycodestyle
  "F",      # Pyflakes
  "ICN",    # flake8-import-conventions
  "INT",    # flake8-gettext
  "PERF",   # flake8-performance
  "PLC",    # Pylint conventions
  "PLE",    # Pylint errors
  "PLR09",  # Pylint refactoring: max-args, max-branches, max returns, max-statements
  "PYI",    # flake8-pyi
  "RSE",    # flake8-raise
  "RUF",    # Ruff-specific rules
  "T10",    # flake8-debugger
  "TCH",    # flake8-type-checking
  "TID",    # flake8-tidy-imports
  "W",      # pycodestyle
  "YTT",    # flake8-2020
]
ignore = [
  "E401",
  "E402",
  "E7",
  "PLC0415",
  "RUF005",
]

[tool.ruff.lint.mccabe]
max-complexity = 100

[tool.ruff.lint.pylint]
max-args = 12
max-branches = 110
max-returns = 12
max-statements = 289

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Node.js

Contributions to Node.js include code, documentation, answering user questions,
running the project's infrastructure, and advocating for all types of Node.js
users.

The Node.js project welcomes all contributions from anyone willing to work in
good faith with other contributors and the community. No contribution is too
small and all contributions are valued.

The Node.js project has an open governance model.
Individuals making significant and valuable contributions are made
Collaborators and given commit-access to the project. See the
[GOVERNANCE.md](./GOVERNANCE.md) document for more information about how this
works.

## Contents

* [Code of Conduct](#code-of-conduct)
* [Issues](#issues)
* [Pull Requests](#pull-requests)
* [Automation and bots](#automation-and-bots)
* [Developer's Certificate of Origin 1.1](#developers-certificate-of-origin-11)

## [Code of Conduct](./doc/contributing/code-of-conduct.md)

The Node.js project has a
[Code of Conduct](https://github.com/nodejs/admin/blob/HEAD/CODE_OF_CONDUCT.md)
to which all contributors must adhere.

See [details on our policy on Code of Conduct](./doc/contributing/code-of-conduct.md).

## [Issues](./doc/contributing/issues.md)

* [Asking for General Help](./doc/contributing/issues.md#asking-for-general-help)
* [Discussing non-technical topics](./doc/contributing/issues.md#discussing-non-technical-topics)
* [Submitting a Bug Report](./doc/contributing/issues.md#submitting-a-bug-report)
* [Triaging a Bug Report](./doc/contributing/issues.md#triaging-a-bug-report)

## [Pull Requests](./doc/contributing/pull-requests.md)

Pull Requests are the way concrete changes are made to the code, documentation,
dependencies, and tools contained in the `nodejs/node` repository.

* [Dependencies](./doc/contributing/pull-requests.md#dependencies)
* [Setting up your local environment](./doc/contributing/pull-requests.md#setting-up-your-local-environment)
* [The Process of Making Changes](./doc/contributing/pull-requests.md#the-process-of-making-changes)
* [Reviewing Pull Requests](./doc/contributing/pull-requests.md#reviewing-pull-requests)
* [Notes](./doc/contributing/pull-requests.md#notes)

## Automation and bots

An automation tool or bot that is not managed by the Node.js project
must seek explicit authorization by opening an issue with their owner
in [nodejs/admin](https://github.com/nodejs/admin) before interacting
with the project.

Interactions (including Issues, Comments, Pull Requests and Reviews) made
by an automation that was not authorized by Node.js collaborators are
subject to immediate moderation enforcement on the automation and owner
without notice.

## Developer's Certificate of Origin 1.1

```text
By making a contribution to this project, I certify that:

 (a) The contribution was created in whole or in part by me and I
     have the right to submit it under the open source license
     indicated in the file; or

 (b) The contribution is based upon previous work that, to the best
     of my knowledge, is covered under an appropriate open source
     license and I have the right under that license to submit that
     work with modifications, whether created in whole or in part
     by me, under the same open source license (unless I am
     permitted to submit under a different license), as indicated
     in the file; or

 (c) The contribution was provided directly to me by some other
     person who certified (a), (b) or (c) and I have not modified
     it.

 (d) I understand and agree that this project and the contribution
     are public and that a record of the contribution (including all
     personal information I submit with it, including my sign-off) is
     maintained indefinitely and may be redistributed consistent with
     this project or the open source license(s) involved.
```

```

### Source: `README.md`
```markdown
# Node.js

Node.js is an open-source, cross-platform JavaScript runtime environment.

For information on using Node.js, see the [Node.js website][].

The Node.js project uses an [open governance model](./GOVERNANCE.md). The
[OpenJS Foundation][] provides support for the project.

Contributors are expected to act in a collaborative manner to move
the project forward. We encourage the constructive exchange of contrary
opinions and compromise. The [TSC](./GOVERNANCE.md#technical-steering-committee)
reserves the right to limit or block contributors who repeatedly act in ways
that discourage, exhaust, or otherwise negatively affect other participants.

**This project has a [Code of Conduct][].**

## Table of contents

* [Support](#support)
* [Release types](#release-types)
  * [Download](#download)
    * [Current and LTS releases](#current-and-lts-releases)
    * [Nightly releases](#nightly-releases)
    * [API documentation](#api-documentation)
  * [Verifying binaries](#verifying-binaries)
* [Building Node.js](#building-nodejs)
* [Security](#security)
* [Contributing to Node.js](#contributing-to-nodejs)
* [Current project team members](#current-project-team-members)
  * [TSC (Technical Steering Committee)](#tsc-technical-steering-committee)
  * [Collaborators](#collaborators)
  * [Triagers](#triagers)
  * [Release keys](#release-keys)
* [License](#license)

## Support

Looking for help? Check out the
[instructions for getting support](.github/SUPPORT.md).

## Release types

* **Current**: Under active development. Code for the Current release is in the
  branch for its major version number (for example,
  [v22.x](https://github.com/nodejs/node/tree/v22.x)). Node.js releases a new
  major version every 6 months, allowing for breaking changes. This happens in
  April and October every year. Releases appearing each October have a support
  life of 8 months. Releases appearing each April convert to LTS (see below)
  each October.
* **LTS**: Releases that receive Long Term Support, with a focus on stability
  and security. Every even-numbered major version will become an LTS release.
  LTS releases receive 12 months of _Active LTS_ support and a further 18 months
  of _Maintenance_. LTS release lines have alphabetically-ordered code names,
  beginning with v4 Argon. There are no breaking changes or feature additions,
  except in some special circumstances.
* **Nightly**: Code from the Current branch built every 24-hours when there are
  changes. Use with caution.

Current and LTS releases follow [semantic versioning](https://semver.org). A
member of the Release Team [signs](#release-keys) each Current and LTS release.
For more information, see the
[Release README](https://github.com/nodejs/Release#readme).

### Download

Binaries, installers, and source tarballs are available at
<https://nodejs.org/en/download/>.

#### Current and LTS releases

<https://nodejs.org/download/release/>

The [latest](https://nodejs.org/download/release/latest/) directory is an
alias for the latest Current release. The latest-_codename_ directory is an
alias for the latest release from an LTS line. For example, the
[latest-hydrogen](https://nodejs.org/download/release/latest-hydrogen/)
directory contains the latest Hydrogen (Node.js 18) release.

#### Nightly releases

<https://nodejs.org/download/nightly/>

Each directory and filename includes the version (e.g., `v22.0.0`),
followed by the UTC date (e.g., `20240424` for April 24, 2024),
and the short commit SHA of the HEAD of the release (e.g., `ddd0a9e494`).
For instance, a full directory name might look like `v22.0.0-nightly20240424ddd0a9e494`.

#### API documentation

Documentation for the latest Current release is at <https://nodejs.org/api/>.
Version-specific documentation is available in each release directory in the
_docs_ subdirectory. Version-specific documentation is also at
<https://nodejs.org/download/docs/>.

### Verifying binaries

Download directories contain a `SHASUMS256.txt.asc` file with SHA checksums for the
files and the releaser PGP signature.

You can get a trusted keyring from nodejs/release-keys, e.g. using `curl`:

```bash
curl -fsLo "/path/to/nodejs-keyring.kbx" "https://github.com/nodejs/release-keys/raw/HEAD/gpg/pubring.kbx"
```

Alternatively, you can import the releaser keys in your default keyring, see
[Release keys](#release-keys) for commands on how to do that.

Then, you can verify the files you've downloaded locally
(if you're using your default keyring, pass `--keyring="${GNUPGHOME:-~/.gnupg}/pubring.kbx"`):

```bash
curl -fsO "https://nodejs.org/dist/${VERSION}/SHASUMS256.txt.asc" \
&& gpgv --keyring="/path/to/nodejs-keyring.kbx" --output SHASUMS256.txt < SHASUMS256.txt.asc \
&& shasum --check SHASUMS256.txt --ignore-missing
```

## Building Node.js

See [BUILDING.md](BUILDING.md) for instructions on how to build Node.js from
source and a list of supported platforms.

## Security

For information on reporting security vulnerabilities in Node.js, see
[SECURITY.md](./SECURITY.md).

## Contributing to Node.js

* [Contributing to the project][]
* [Working Groups][]
* [Strategic initiatives][]
* [Technical values and prioritization][]

## Current project team members

For information about the governance of the Node.js project, see
[GOVERNANCE.md](./GOVERNANCE.md).

<!-- node-core-utils and find-inactive-tsc.mjs depend on the format of the TSC
     list. If the format changes, those utilities need to be tested and
     updated. -->

### TSC (Technical Steering Committee)

#### TSC voting members

<!--lint disable prohibited-strings-->

* [aduh95](https://github.com/aduh95) -
  **Antoine du Hamel** <<duhamelantoine1995@gmail.com>> (he/him)
* [anonrig](https://github.com/anonrig) -
  **Yagiz Nizipli** <<yagiz@nizipli.com>> (he/him)
* [benjamingr](https://github.com/benjamingr) -
  **Benjamin Gruenbaum** <<benjamingr@gmail.com>>
* [BridgeAR](https://github.com/BridgeAR) -
  **Ruben Bridgewater** <<ruben@bridgewater.de>> (he/him)
* [gireeshpunathil](https://github.com/gireeshpunathil) -
  **Gireesh Punathil** <<gpunathi@in.ibm.com>> (he/him)
* [jasnell](https://github.com/jasnell) -
  **James M Snell** <<jasnell@gmail.com>> (he/him)
* [joyeecheung](https://github.com/joyeecheung) -
  **Joyee Cheung** <<joyeec9h3@gmail.com>> (she/her)
* [legendecas](https://github.com/legendecas) -
  **Chengzhong Wu** <<legendecas@gmail.com>> (he/him)
* [marco-ippolito](https://github.com/marco-ippolito) -
  **Marco Ippolito** <<marcoippolito54@gmail.com>> (he/him)
* [mcollina](https://github.com/mcollina) -
  **Matteo Collina** <<matteo.collina@gmail.com>> (he/him)
* [panva](https://github.com/panva) -
  **Filip Skokan** <<panva.ip@gmail.com>> (he/him)
* [RafaelGSS](https://github.com/RafaelGSS) -
  **Rafael Gonzaga** <<rafael.nunu@hotmail.com>> (he/him)
* [RaisinTen](https://github.com/RaisinTen) -
  **Darshan Sen** <<raisinten@gmail.com>> (he/him)
* [richardlau](https://github.com/richardlau) -
  **Richard Lau** <<richard.lau@ibm.com>>
* [ronag](https://github.com/ronag) -
  **Robert Nagy** <<ronagy@icloud.com>>
* [ruyadorno](https://github.com/ruyadorno) -
  **Ruy Adorno** <<ruy@vlt.sh>> (he/him)
* [ShogunPanda](https://github.com/ShogunPanda) -
  **Paolo Insogna** <<paolo@cowtech.it>> (he/him)
* [targos](https://github.com/targos) -
  **Michaël Zasso** <<targos@protonmail.com>> (he/him)
* [tniessen](https://github.com/tniessen) -
  **Tobias Nießen** <<tniessen@tnie.de>> (he/him)

#### TSC regular members

* [BethGriggs](https://github.com/BethGriggs) -
  **Beth Griggs** <<bethanyngriggs@gmail.com>> (she/her)
* [bnoordhuis](https://github.com/bnoordhuis) -
  **Ben Noordhuis** <<info@bnoordhuis.nl>>
* [cjihrig](https://github.com/cjihrig) -
  **Colin Ihrig** <<cjihrig@gmail.com>> (he/him)
* [codebytere](https://github.com/codebytere) -
  **Shelley Vohr** <<shelley.vohr@gmail.com>> (she/her)
* [GeoffreyBooth](https://github.com/GeoffreyBooth) -
  **Geoffrey Booth** <<webadmin@geoffreybooth.com>> (he/him)
* [MoLow](https://github.com/MoLow) -
  **Moshe Atlow** <<moshe@atlow.co.il>> (he/him)
* [Trott](https://github.com/Trott) -
  **Rich Trott** <<rtrott@gmail.com>> (he/him)

<details>

<summary>TSC emeriti members</summary>

#### TSC emeriti members

* [addaleax](https://github.com/addaleax) -
  **Anna Henningsen** <<anna@addaleax.net>> (she/her)
* [apapirovski](https://github.com/apapirovski) -
  **Anatoli Papirovski** <<apapirovski@mac.com>> (he/him)
* [ChALkeR](https://github.com/ChALkeR) -
  **Сковорода Никита Андреевич** <<chalkerx@gmail.com>> (he/him)
* [chrisdickinson](https://github.com/chrisdickinson) -
  **Chris Dickinson** <<christopher.s.dickinson@gmail.com>>
* [danbev](https://github.com/danbev) -
  **Daniel Bevenius** <<daniel.bevenius@gmail.com>> (he/him)
* [danielleadams](https://github.com/danielleadams) -
  **Danielle Adams** <<adamzdanielle@gmail.com>> (she/her)
* [evanlucas](https://github.com/evanlucas) -
  **Evan Lucas** <<evanlucas@me.com>> (he/him)
* [fhinkel](https://github.com/fhinkel) -
  **Franziska Hinkelmann** <<franziska.hinkelmann@gmail.com>> (she/her)
* [Fishrock123](https://github.com/Fishrock123) -
  **Jeremiah Senkpiel** <<fishrock123@rocketmail.com>> (he/they)
* [gabrielschulhof](https://github.com/gabrielschulhof) -
  **Gabriel Schulhof** <<gabrielschulhof@gmail.com>>
* [gibfahn](https://github.com/gibfahn) -
  **Gibson Fahnestock** <<gibfahn@gmail.com>> (he/him)
* [indutny](https://github.com/indutny) -
  **Fedor Indutny** <<fedor@indutny.com>>
* [isaacs](https://github.com/isaacs) -
  **Isaac Z. Schlueter** <<i@izs.me>>
* [joshgav](https://github.com/joshgav) -
  **Josh Gavant** <<josh.gavant@outlook.com>>
* [mhdawson](https://github.com/mhdawson) -
  **Michael Dawson** <<midawson@redhat.com>> (he/him)
* [mmarchini](https://github.com/mmarchini) -
  **Mary Marchini** <<oss@mmarchini.me>> (she/her)
* [mscdex](https://github.com/mscdex) -
  **Brian White** <<mscdex@mscdex.net>>
* [MylesBorins](https://github.com/MylesBorins) -
  **Myles Borins** <<myles.borins@gmail.com>> (he/him)
* [nebrius](https://github.com/nebrius) -
  **Bryan Hughes** <<bryan@nebri.us>>
* [ofrobots](https://github.com/ofrobots) -
  **Ali Ijaz Sheikh** <<ofrobots@google.com>> (he/him)
* [orangemocha](https://github.com/orangemocha) -
  **Alexis Campailla** <<orangemocha@nodejs.org>>
* [piscisaureus](https://github.com/piscisaureus) -
  **Bert Belder** <<bertbelder@gmail.com>>
* [rvagg](https://github.com/rvagg) -
  **Rod Vagg** <<r@va.gg>>
* [sam-github](https://github.com/sam-github) -
  **Sam Roberts** <<vieuxtech@gmail.com>>
* [shigeki](https://github.com/shigeki) -
  **Shigeki Ohtsu** <<ohtsu@ohtsu.org>> (he/him)
* [thefourtheye](https://github.com/thefourtheye) -
  **Sakthipriyan Vairamani** <<thechargingvolcano@gmail.com>> (he/him)
* [TimothyGu](https://github.com/TimothyGu) -
  **Tiancheng "Timothy" Gu** <<timothygu99@gmail.com>> (he/him)
* [trevnorris](https://github.com/trevnorris) -
  **Trevor Norris** <<trev.norris@gmail.com>>

</details>

<!-- node-core-utils and find-inactive-collaborators.mjs depend on the format
     of the collaborator list. If the format changes, those utilities need to be
     tested and updated. -->

### Collaborators

* [abmusse](https://github.com/abmusse) -
  **Abdirahim Musse** <<abdirahim.musse@ibm.com>>
* [addaleax](https://github.com/addaleax) -
  **Anna Henningsen** <<anna@addaleax.net>> (she/her)
* [Aditi-1400](https://github.com/Aditi-1400) -
  **Aditi Singh** <<aditisingh1400@gmail.com>> (she/her)
* [aduh95](https://github.com/aduh95) -
  **Antoine du Hamel** <<duhamelantoine1995@gmail.com>> (he/him) - [Support me](https://github.com/sponsors/aduh95)
* [anonrig](https://github.com/anonrig) -
  **Yagiz Nizipli** <<yagiz@nizipli.com>> (he/him) - [Support me](https://github.com/sponsors/anonrig)
* [atlowChemi](https://github.com/atlowChemi) -
  **Chemi Atlow** <<chemi@atlow.co.il>> (he/him)
* [avivkeller](https://github.com/avivkeller) -
  **Aviv Keller** <<me@aviv.sh>> (he/him) - [Support me](https://github.com/sponsors/avivkeller)
* [Ayase-252](https://github.com/Ayase-252) -
  **Qingyu Deng** <<i@ayase-lab.com>>
* [bengl](https://github.com/bengl) -
  **Bryan English** <<bryan@bryanenglish.com>> (he/him)
* [benjamingr](https://github.com/benjamingr) -
  **Benjamin Gruenbaum** <<benjamingr@gmail.com>>
* [BethGriggs](https://github.com/BethGriggs) -
  **Beth Griggs** <<bethanyngriggs@gmail.com>> (she/her)
* [bnb](https://github.com/bnb) -
  **Tierney Cyren** <<hello@bnb.im>> (they/them)
* [bnoordhuis](https://github.com/bnoordhuis) -
  **Ben Noordhuis** <<info@bnoordhuis.nl>>
* [BridgeAR](https://github.com/BridgeAR) -
  **Ruben Bridgewater** <<ruben@bridgewater.de>> (he/him)
* [cclauss](https://github.com/cclauss) -
  **Christian Clauss** <<cclauss@me.com>> (he/him)
* [ChALkeR](https://github.com/ChALkeR) -
  **Сковорода Никита Андреевич** <<chalkerx@gmail.com>> (he/him)
* [cjihrig](https://github.com/cjihrig) -
  **Colin Ihrig** <<cjihrig@gmail.com>> (he/him)
* [codebytere](https://github.com/codebytere) -
  **Shelley Vohr** <<shelley.vohr@gmail.com>> (she/her)
* [cola119](https://github.com/cola119) -
  **Kohei Ueno** <<kohei.ueno119@gmail.com>> (he/him)
* [daeyeon](https://github.com/daeyeon) -
  **Daeyeon Jeong** <<daeyeon.dev@gmail.com>> (he/him)
* [dario-piotrowicz](https://github.com/dario-piotrowicz) -
  **Dario Piotrowicz** <<dario.piotrowicz@gmail.com>> (he/him)
* [debadree25](https://github.com/debadree25) -
  **Debadree Chatterjee** <<debadree333@gmail.com>> (he/him)
* [deokjinkim](https://github.com/deokjinkim) -
  **Deokjin Kim** <<deokjin81.kim@gmail.com>> (he/him)
* [edsadr](https://github.com/edsadr) -
  **Adrian Estrada** <<edsadr@gmail.com>> (he/him)
* [ErickWendel](https://github.com/ErickWendel) -
  **Erick Wendel** <<erick.workspace@gmail.com>> (he/him)
* [Ethan-Arrowood](https://github.com/Ethan-Arrowood) -
  **Ethan Arrowood** <<ethan@arrowood.dev>> (he/him)
* [fhinkel](https://github.com/fhinkel) -
  **Franziska Hinkelmann** <<franziska.hinkelmann@gmail.com>> (she/her)
* [Flarna](https://github.com/Flarna) -
  **Gerhard Stöbich** <<deb2001-github@yahoo.de>> (he/they)
* [gabrielschulhof](https://github.com/gabrielschulhof) -
  **Gabriel Schulhof** <<gabrielschulhof@gmail.com>>
* [geeksilva97](https://github.com/geeksilva97) -
  **Edy Silva** <<edigleyssonsilva@gmail.com>> (he/him)
* [gengjiawen](https://github.com/gengjiawen) -
  **Jiawen Geng** <<technicalcute@gmail.com>>
* [GeoffreyBooth](https://github.com/GeoffreyBooth) -
  **Geoffrey Booth** <<webadmin@geoffreybooth.com>> (he/him)
* [gireeshpunathil](https://github.com/gireeshpunathil) -
  **Gireesh Punathil** <<gpunathi@in.ibm.com>> (he/him)
* [gurgunday](https://github.com/gurgunday) -
  **Gürgün Dayıoğlu** <<hey@gurgun.day>> (he/him)
* [guybedford](https://github.com/guybedford) -
  **Guy Bedford** <<guybedford@gmail.com>> (he/him)
* [H4ad](https://github.com/H4ad) -
  **Vinícius Lourenço Claro Cardoso** <<contact@viniciusl.com.br>> (he/him)
*
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
