# Technical System Context: bevyengine/bevy

**Repository URL:** https://github.com/bevyengine/bevy
**Primary Language:** Rust
**Description:** A refreshingly simple data-driven game engine built in Rust

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .cargo/
  - config_aliases.toml
  - config_fast_builds.toml
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - actions/
  - dependabot.yml
  - example-run/
  - linters/
  - pull_request_template.md
  - start-mobile-example/
  - start-wasm-example/
  - workflows/
- .gitignore
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- CREDITS.md
- Cargo.toml
- LICENSE-APACHE
- LICENSE-MIT
- README.md
- SECURITY.md
- _release-content/
  - README.md
  - migration-guides/
  - migration_guides.md
  - migration_guides_template.md
  - release-notes/
  - release_notes.md
  - release_notes_template.md
- assets/
  - android-res/
  - animation_graphs/
  - branding/
  - cursors/
  - data/
  - docs/
  - environment_maps/
  - external/
  - fonts/
  - irradiance_volumes/
  - lightmaps/
  - models/
  - pixel/
  - serialized_worlds/
  - shaders/
  - sounds/
  - textures/
  - volumes/
- benches/
  - Cargo.toml
  - README.md
  - benches/
  - src/
- clippy.toml
- crates/
  - bevy_a11y/
  - bevy_android/
  - bevy_animation/
  - bevy_anti_alias/
  - bevy_app/
  - bevy_asset/
  - bevy_audio/
  - bevy_camera/
  - bevy_camera_controller/
  - bevy_clipboard/
  - bevy_color/
  - bevy_core_pipeline/
  - bevy_derive/
  - bevy_dev_tools/
  - bevy_diagnostic/
  - bevy_dylib/
  - bevy_ecs/
  - bevy_encase_derive/
  - bevy_feathers/
  - bevy_gilrs/
  - bevy_gizmos/
  - bevy_gizmos_render/
  - bevy_gltf/
  - bevy_image/
  - bevy_input/
  - bevy_input_focus/
  - bevy_internal/
  - bevy_light/
  - bevy_log/
  - bevy_macro_utils/
  - bevy_material/
  - bevy_math/
  - bevy_mesh/
  - bevy_pbr/
  - bevy_picking/
  - bevy_platform/
  - bevy_post_process/
  - bevy_ptr/
  - bevy_reflect/
  - bevy_remote/
  - bevy_render/
  - bevy_scene/
  - bevy_settings/
  - bevy_shader/
  - bevy_solari/
  - bevy_sprite/
  - bevy_sprite_render/
  - bevy_state/
  - bevy_tasks/
  - bevy_text/
  - bevy_time/
  - bevy_transform/
  - bevy_ui/
  - bevy_ui_render/
  - bevy_ui_widgets/
  - bevy_utils/
  - bevy_window/
  - bevy_winit/
  - bevy_world_serialization/
- deny.toml
- docs-rs/
  - README.md
  - trait-tags.html
- docs-template/
  - EXAMPLE_README.md.tpl
  - features.md.tpl
- docs/
  - cargo_features.md
  - debugging.md
  - linters.md
  - linux_dependencies.md
  - profiling.md
- errors/
  - B0001.md
  - B0002.md
  - B0003.md
  - B0004.md
  - B0005.md
  - B0006.md
  - Cargo.toml
  - README.md
  - src/
- examples/
  - 2d/
  - 3d/
  - README.md
  - animation/
  - app/
  - asset/
  - async_tasks/
  - audio/
  - camera/
  - dev_tools/
  - diagnostics/
  - ecs/
  - gizmos/
  - gltf/
  - hello_world.rs
  - helpers/
  - input/
  - large_scenes/
  - math/
  - mobile/
  - movement/
  - no_std/
  - picking/
  - reflection/
  - remote/
  - scene/
  - shader/
  - shader_advanced/
  - showcase/
  - state/
  - stress_tests/
  - testbed/
  - time/
  - tools/
  - transforms/
  - ui/
  - usage/
  - wasm/
  - window/
- rustfmt.toml
- src/
  - lib.rs
- tests-integration/
  - simple-ecs-test/
- tests/
  - 3d/
  - ecs/
  - how_to_test_apps.rs
  - how_to_test_systems.rs
  - window/
- tools/
  - build-easefunction-graphs/
  - build-templated-pages/
  - build-wasm-example/
  - ci/
  - compile_fail_utils/
  - example-showcase/
  - export-content/
- typos.toml
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `Cargo.toml`
```toml
[package]
name = "bevy"
version = "0.19.0-dev"
edition = "2024"
categories = ["game-engines", "graphics", "gui", "rendering"]
description = "A refreshingly simple data-driven game engine and app framework"
exclude = ["assets/", "tools/", ".github/", "crates/", "examples/wasm/assets/"]
homepage = "https://bevy.org"
keywords = ["game", "engine", "gamedev", "graphics", "bevy"]
license = "MIT OR Apache-2.0"
repository = "https://github.com/bevyengine/bevy"
documentation = "https://docs.rs/bevy"
rust-version = "1.95.0"

[workspace]
resolver = "3"
members = [
  # All of Bevy's official crates are within the `crates` folder!
  "crates/*",
  # Several crates with macros have "compile fail" tests nested inside them, also known as UI
  # tests, that verify diagnostic output does not accidentally change.
  # TODO: Use a glob pattern once they are fixed in `dependabot-core`
  # TODO: See https://github.com/bevyengine/bevy/issues/17876 for context.
  "crates/bevy_derive/compile_fail",
  "crates/bevy_ecs/compile_fail",
  "crates/bevy_reflect/compile_fail",
  # Examples of compiling Bevy for mobile platforms.
  "examples/mobile",
  # Examples of using Bevy on no_std platforms.
  "examples/no_std/*",
  # Examples of compiling Bevy with automatic reflect type registration for platforms without `inventory` support.
  "examples/reflection/auto_register_static",
  # Examples of large bevy scenes.
  "examples/large_scenes/bistro",
  "examples/large_scenes/caldera_hotel",
  "examples/large_scenes/bevy_city",
  # Mipmap generator for testing large bevy scenes with mips and texture compression.
  "examples/large_scenes/mipmap_generator",
  # Benchmarks
  "benches",
  # Internal tools that are not published.
  "tools/*",
  # Bevy's error codes. This is a crate so we can automatically check all of the code blocks.
  "errors",
]
exclude = [
  # Integration tests are not part of the workspace
  "tests-integration",
]

[workspace.lints.clippy]
doc_markdown = "warn"
manual_let_else = "warn"
match_same_arms = "warn"
redundant_closure_for_method_calls = "warn"
redundant_else = "warn"
semicolon_if_nothing_returned = "warn"
type_complexity = "allow"
undocumented_unsafe_blocks = "warn"
unwrap_or_default = "warn"
needless_lifetimes = "allow"
too_many_arguments = "allow"
nonstandard_macro_braces = "warn"
print_stdout = "warn"
print_stderr = "warn"

ptr_as_ptr = "warn"
ptr_cast_constness = "warn"
ref_as_ptr = "warn"

# see: https://github.com/bevyengine/bevy/pull/15375#issuecomment-2366966219
too_long_first_doc_paragraph = "allow"

std_instead_of_core = "warn"
std_instead_of_alloc = "warn"
alloc_instead_of_core = "warn"

allow_attributes = "warn"
allow_attributes_without_reason = "warn"

[workspace.lints.rust]
missing_docs = "warn"
unexpected_cfgs = { level = "warn", check-cfg = ['cfg(docsrs_dep)'] }
unsafe_code = "deny"
unsafe_op_in_unsafe_fn = "warn"
unused_qualifications = "warn"

# Unfortunately, cargo does not currently support overriding workspace lints
# inside a particular crate. See https://github.com/rust-lang/cargo/issues/13157
#
# We require an override for cases like `std_instead_of_core`, which are intended
# for the library contributors and not for how users should consume Bevy.
# To ensure examples aren't subject to these lints, below is a duplication of the
# workspace lints, with the "overrides" applied.
#
# [lints]
# workspace = true

[lints.clippy]
doc_markdown = "warn"
manual_let_else = "warn"
match_same_arms = "warn"
redundant_closure_for_method_calls = "warn"
redundant_else = "warn"
semicolon_if_nothing_returned = "warn"
type_complexity = "allow"
undocumented_unsafe_blocks = "warn"
unwrap_or_default = "warn"
needless_lifetimes = "allow"
too_many_arguments = "allow"
nonstandard_macro_braces = "warn"

ptr_as_ptr = "warn"
ptr_cast_constness = "warn"
ref_as_ptr = "warn"

too_long_first_doc_paragraph = "allow"

std_instead_of_core = "allow"
std_instead_of_alloc = "allow"
alloc_instead_of_core = "allow"

allow_attributes = "warn"
allow_attributes_without_reason = "warn"

[lints.rust]
missing_docs = "warn"
unexpected_cfgs = { level = "warn", check-cfg = ['cfg(docsrs_dep)'] }
unsafe_code = "deny"
unsafe_op_in_unsafe_fn = "warn"
unused_qualifications = "warn"

[features]
default = ["2d", "3d", "ui", "audio"]

# PROFILE: The default 2D Bevy experience. This includes the core Bevy framework, 2D functionality, scenes and picking.
2d = ["default_app", "default_platform", "2d_bevy_render", "scene", "picking"]

# PROFILE: The default 3D Bevy experience. This includes the core Bevy framework, 3D functionality, scenes and picking.
3d = ["default_app", "default_platform", "3d_bevy_render", "scene", "picking"]

# PROFILE: The default Bevy UI experience. This includes the core Bevy framework, Bevy UI, scenes, and picking.
ui = [
  "default_app",
  "default_platform",
  "ui_api",
  "ui_bevy_render",
  "scene",
  "picking",
  "bevy_ui_widgets",
]

# COLLECTION: Enable this feature during development to improve the development experience. This adds features like asset hot-reloading and debugging tools. This should not be enabled for published apps!
dev = [
  "debug",          # TODO: rename this to something more specific ... this is a "debug ECS names" feature
  "bevy_dev_tools",
  "file_watcher",
]

# COLLECTION: Features used to build audio Bevy apps.
audio = ["bevy_audio", "vorbis"]

# COLLECTION: Enables audio features and all supported formats.
audio-all-formats = ["bevy_audio", "aac", "flac", "mp3", "mp4", "vorbis", "wav"]

# COLLECTION: Features used to compose Bevy scenes.
scene = ["bevy_world_serialization", "bevy_scene"]

# COLLECTION: Enables picking with all backends.
picking = ["bevy_picking", "mesh_picking", "sprite_picking", "ui_picking"]

# COLLECTION: The core pieces that most apps need. This serves as a baseline feature set for other higher level feature collections (such as "2d" and "3d"). It is also useful as a baseline feature set for scenarios like headless apps that require no rendering (ex: command l
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Bevy

If you'd like to help build Bevy, start by reading this
[introduction](https://bevy.org/learn/contribute/introduction), as well as our [policy regarding AI usage](https://bevy.org/learn/contribute/policies/ai/). Thanks for contributing!

```

### Source: `README.md`
```markdown
# [![Bevy](https://bevy.org/assets/bevy_logo_light_dark_and_dimmed.svg)](https://bevy.org)

[![License](https://img.shields.io/badge/license-MIT%2FApache-blue.svg)](https://github.com/bevyengine/bevy#license)
[![Crates.io](https://img.shields.io/crates/v/bevy.svg)](https://crates.io/crates/bevy)
[![Downloads](https://img.shields.io/crates/d/bevy.svg)](https://crates.io/crates/bevy)
[![Docs](https://docs.rs/bevy/badge.svg)](https://docs.rs/bevy/latest/bevy/)
[![CI](https://github.com/bevyengine/bevy/workflows/CI/badge.svg)](https://github.com/bevyengine/bevy/actions)
[![Discord](https://img.shields.io/discord/691052431525675048.svg?label=&logo=discord&logoColor=ffffff&color=7389D8&labelColor=6A7EC2)](https://discord.gg/bevy)

## What is Bevy?

Bevy is a refreshingly simple data-driven game engine built in Rust. It is free and open-source forever!

## WARNING

Bevy is still in the early stages of development. Important features are missing. Documentation is sparse. A new version of Bevy containing breaking changes to the API is released [approximately once every 3 months](https://bevy.org/news/bevy-0-6/#the-train-release-schedule). We provide [migration guides](https://bevy.org/learn/migration-guides/), but we can't guarantee migrations will always be easy. Use only if you are willing to work in this environment.

**MSRV:** Bevy relies heavily on improvements in the Rust language and compiler.
As a result, the Minimum Supported Rust Version (MSRV) is generally close to "the latest stable release" of Rust.

## Design Goals

* **Capable**: Offer a complete 2D and 3D feature set
* **Simple**: Easy for newbies to pick up, but infinitely flexible for power users
* **Data Focused**: Data-oriented architecture using the Entity Component System paradigm
* **Modular**: Use only what you need. Replace what you don't like
* **Fast**: App logic should run quickly, and when possible, in parallel
* **Productive**: Changes should compile quickly ... waiting isn't fun

## About

* **[Features](https://bevy.org):** A quick overview of Bevy's features.
* **[News](https://bevy.org/news/)**: A development blog that covers our progress, plans and shiny new features.

## Docs

* **[Quick Start Guide](https://bevy.org/learn/quick-start/introduction):** Bevy's official Quick Start Guide. The best place to start learning Bevy.
* **[Bevy Rust API Docs](https://docs.rs/bevy):** Bevy's Rust API docs, which are automatically generated from the doc comments in this repo.
* **[Official Examples](https://github.com/bevyengine/bevy/tree/latest/examples):** Bevy's dedicated, runnable examples, which are great for digging into specific concepts.
* **[Community-Made Learning Resources](https://bevy.org/assets/#learning)**: More tutorials, documentation, and examples made by the Bevy community.

## Community

Before contributing or participating in discussions with the community, you should familiarize yourself with our [**Code of Conduct**](./CODE_OF_CONDUCT.md).

* **[Discord](https://discord.gg/bevy):** Bevy's official discord server.
* **[Reddit](https://reddit.com/r/bevy):** Bevy's official subreddit.
* **[GitHub Discussions](https://github.com/bevyengine/bevy/discussions):** The best place for questions about Bevy, answered right here!
* **[Bevy Assets](https://bevy.org/assets/):** A collection of awesome Bevy projects, tools, plugins and learning materials.

### Contributing

If you'd like to help build Bevy, check out the **[Contributor's Guide](https://bevy.org/learn/contribute/introduction)**.
For simple problems, feel free to [open an issue](https://github.com/bevyengine/bevy/issues) or
[PR](https://github.com/bevyengine/bevy/pulls) and tackle it yourself!

For more complex architecture decisions and experimental mad science, please open an [RFC](https://github.com/bevyengine/rfcs) (Request For Comments) so we can brainstorm together effectively!

## Getting Started

We recommend checking out the [Quick Start Guide](https://bevy.org/learn/quick-start/introduction) for a brief introduction.

Follow the [Setup guide](https://bevy.org/learn/quick-start/getting-started/setup) to ensure your development environment is set up correctly.
Once set up, you can quickly try out the [examples](https://github.com/bevyengine/bevy/tree/latest/examples) by cloning this repo and running the following commands:

```sh
# Switch to the correct version (latest release, default is main development branch)
git checkout latest
# Runs the "breakout" example
cargo run --example breakout
```

To draw a window with standard functionality enabled, use:

```rust
use bevy::prelude::*;

fn main() {
    App::new()
        .add_plugins(DefaultPlugins)
        .run();
}
```

### Fast Compiles

Bevy can be built just fine using default configuration on stable Rust. However for really fast iterative compiles, you should enable the "fast compiles" setup by [following the instructions here](https://bevy.org/learn/quick-start/getting-started/setup).

## [Bevy Cargo Features][cargo_features]

This [list][cargo_features] outlines the different cargo features supported by Bevy. These allow you to customize the Bevy feature set for your use-case.

[cargo_features]: docs/cargo_features.md

## Thanks

Bevy is the result of the hard work of many people. A huge thanks to all Bevy contributors, the many open source projects that have come before us, the [Rust gamedev ecosystem](https://arewegameyet.rs/), and the many libraries we build on.

A huge thanks to Bevy's [generous sponsors](https://bevy.org). Bevy will always be free and open source, but it isn't free to make. Please consider [sponsoring our work](https://bevy.org/donate/) if you like what we're building.

<!-- This next line need to stay exactly as is. It is required for BrowserStack sponsorship. -->
This project is tested with BrowserStack.

## License

Bevy is free, open source and permissively licensed!
Except where noted (below and/or in individual files), all code in this repository is dual-licensed under either:

* MIT License ([LICENSE-MIT](LICENSE-MIT) or [http://opensource.org/licenses/MIT](http://opensource.org/licenses/MIT))
* Apache License, Version 2.0 ([LICENSE-APACHE](LICENSE-APACHE) or [http://www.apache.org/licenses/LICENSE-2.0](http://www.apache.org/licenses/LICENSE-2.0))

at your option.
This means you can select the license you prefer!
This dual-licensing approach is the de-facto standard in the Rust ecosystem and there are [very good reasons](https://github.com/bevyengine/bevy/issues/2373) to include both.

Some of the engine's code carries additional copyright notices and license terms due to their external origins.
These are generally BSD-like, but exact details vary by crate:
If the README of a crate contains a 'License' header (or similar), the additional copyright notices and license terms applicable to that crate will be listed.
The above licensing requirement still applies to contributions to those crates, and sections of those crates will carry those license terms.
The [license](https://doc.rust-lang.org/cargo/reference/manifest.html#the-license-and-license-file-fields) field of each crate will also reflect this.

The [assets](assets) included in this repository (for our [examples](./examples/README.md)) typically fall under different open licenses.
These will not be included in your game (unless copied in by you), and they are not distributed in the published bevy crates.
See [CREDITS.md](CREDITS.md) for the details of the licenses of those files.

### Your contributions

Unless you explicitly state otherwise,
any contribution intentionally submitted for inclusion in the work by you,
as defined in the Apache-2.0 license,
shall be dual licensed as above,
without any additional terms or conditions.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
