# Technical System Context: godotengine/godot

**Repository URL:** https://github.com/godotengine/godot
**Primary Language:** C++
**Description:** Godot Engine – Multi-platform 2D and 3D game engine

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .clang-tidy
- .clangd
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - changed_files.yml
  - workflows/
- .gitignore
- .mailmap
- .pre-commit-config.yaml
- AUTHORS.md
- CHANGELOG.md
- CONTRIBUTING.md
- COPYRIGHT.txt
- DONORS.md
- LICENSE.txt
- README.md
- SConstruct
- core/
  - SCsub
  - config/
  - core_bind.compat.inc
  - core_bind.cpp
  - core_bind.h
  - core_builders.py
  - core_constants.cpp
  - core_constants.h
  - core_globals.h
  - core_string_names.h
  - crypto/
  - debugger/
  - doc_data.cpp
  - doc_data.h
  - error/
  - extension/
  - input/
  - io/
  - math/
  - object/
  - os/
  - profiling/
  - register_core_types.cpp
  - register_core_types.h
  - string/
  - templates/
  - typedefs.h
  - variant/
  - version.h
- doc/
  - Doxyfile
  - Makefile
  - class.xsd
  - classes/
  - tools/
  - translations/
- drivers/
  - SCsub
  - accesskit/
  - alsa/
  - alsamidi/
  - apple/
  - apple_embedded/
  - backtrace/
  - coreaudio/
  - coremidi/
  - d3d12/
  - egl/
  - gl_context/
  - gles3/
  - metal/
  - png/
  - pulseaudio/
  - register_driver_types.cpp
  - register_driver_types.h
  - sdl/
  - unix/
  - vulkan/
  - wasapi/
  - windows/
  - winmidi/
  - xaudio2/
- editor/
  - SCsub
  - animation/
  - asset_library/
  - audio/
  - debugger/
  - doc/
  - docks/
  - editor_builders.py
  - editor_data.cpp
  - editor_data.h
  - editor_interface.compat.inc
  - editor_interface.cpp
  - editor_interface.h
  - editor_log.cpp
  - editor_log.h
  - editor_main_screen.cpp
  - editor_main_screen.h
  - editor_node.cpp
  - editor_node.h
  - editor_string_names.h
  - editor_undo_redo_manager.compat.inc
  - editor_undo_redo_manager.cpp
  - editor_undo_redo_manager.h
  - export/
  - file_system/
  - gui/
  - icons/
  - import/
  - inspector/
  - plugins/
  - project_manager/
  - project_upgrade/
  - register_editor_types.cpp
  - register_editor_types.h
  - run/
  - scene/
  - script/
  - settings/
  - shader/
  - template_builders.py
  - themes/
  - translations/
  - version_control/
- gles3_builders.py
- glsl_builders.py
- main/
  - SCsub
  - app_icon.png
  - main.cpp
  - main.h
  - main_builders.py
  - main_timer_sync.cpp
  - main_timer_sync.h
  - performance.compat.inc
  - performance.cpp
  - performance.h
  - splash.png
  - steam_tracker.cpp
  - steam_tracker.h
- methods.py
- misc/
  - dist/
  - error_suppressions/
  - extension_api_validation/
  - logo/
  - msvs/
  - scripts/
  - utility/
- modules/
  - SCsub
  - astcenc/
  - basis_universal/
  - bcdec/
  - betsy/
  - bmp/
  - camera/
  - csg/
  - cvtt/
  - dds/
  - enet/
  - etcpak/
  - fbx/
  - freetype/
  - gdscript/
  - glslang/
  - gltf/
  - godot_physics_2d/
  - godot_physics_3d/
  - gridmap/
  - hdr/
  - interactive_music/
  - jolt_physics/
  - jpg/
  - jsonrpc/
  - ktx/
  - lightmapper_rd/
  - mbedtls/
  - meshoptimizer/
  - mobile_vr/
  - modules_builders.py
  - mono/
  - mp3/
  - msdfgen/
  - multiplayer/
  - navigation_2d/
  - navigation_3d/
  - noise/
  - objectdb_profiler/
  - ogg/
  - openxr/
  - raycast/
  - regex/
  - register_module_types.h
  - svg/
  - text_server_adv/
  - text_server_fb/
  - tga/
  - theora/
  - tinyexr/
  - upnp/
  - vhacd/
  - visual_shader/
  - vorbis/
  - webp/
  - webrtc/
  - websocket/
  - webxr/
  - xatlas_unwrap/
  - zip/
- platform/
  - SCsub
  - android/
  - ios/
  - linuxbsd/
  - macos/
  - platform_builders.py
  - register_platform_apis.h
  - visionos/
  - web/
  - windows/
- platform_methods.py
- pyproject.toml
- scene/
  - 2d/
  - 3d/
  - SCsub
  - animation/
  - audio/
  - debugger/
  - gui/
  - main/
  - property_list_helper.cpp
  - property_list_helper.h
  - property_utils.cpp
  - property_utils.h
  - register_scene_types.cpp
  - register_scene_types.h
  - resources/
  - scene_string_names.h
  - theme/
- scu_builders.py
- servers/
  - SCsub
  - audio/
  - camera/
  - debugger/
  - display/
  - movie_writer/
  - nav_heap.h
  - navigation_2d/
  - navigation_3d/
  - physics_2d/
  - physics_3d/
  - register_server_types.cpp
  - register_server_types.h
  - rendering/
  - server_wrap_mt_common.h
  - text/
  - xr/
- tests/
  - SCsub
  - compatibility_test/
  - core/
  - create_test.py
  - data/
  - display_server_mock.cpp
  - display_server_mock.h
  - python_build/
  - scene/
  - servers/
  - signal_watcher.cpp
  - signal_watcher.h
  - test_builders.py
  - test_macros.cpp
  - test_macros.h
  - test_main.cpp
  - test_main.h
  - test_tools.h
  - test_utils.cpp
  - test_utils.h
- thirdparty/
  - README.md
  - accesskit/
  - amd-fsr/
  - amd-fsr2/
  - angle/
  - astcenc/
  - basis_universal/
  - brotli/
  - certs/
  - clipper2/
  - cvtt/
  - d3d12ma/
  - directx_headers/
  - doctest/
  - dr_libs/
  - embree/
  - enet/
  - etcpak/
  - fonts/
  - freetype/
  - gamepadmotionhelpers/
  - glad/
  - glslang/
  - graphite/
  - grisu2/
  - harfbuzz/
  - icu4c/
  - jolt_physics/
  - libbacktrace/
  - libjpeg-turbo/
  - libktx/
  - libogg/
  - libpng/
  - libtheora/
  - libvorbis/
  - libwebp/
  - linuxbsd_headers/
  - manifold/
  - mbedtls/
  - meshoptimizer/
  - metal-cpp/
  - mingw-std-threads/
  - miniupnpc/
  - minizip/
  - misc/
  - msdfgen/
  - openxr/
  - pcre2/
  - re-spirv/
  - recastnavigation/
  - rvo2/
  - sdl/
  - smaa/
  - spirv-cross/
  - spirv-headers/
  - spirv-reflect/
  - swappy-frame-pacing/
  - thorvg/
  - tinyexr/
  - ufbx/
  - vhacd/
  - volk/
  - vulkan/
  - wayland-protocols/
  - wayland/
  - wslay/
  - xatlas/
  - zlib/
  - zstd/
- version.py
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[tool.mypy]
disallow_any_generics = true
explicit_package_bases = true
ignore_missing_imports = true
namespace_packages = true
no_implicit_optional = true
pretty = true
show_column_numbers = true
warn_redundant_casts = true
warn_return_any = true
warn_unreachable = true
exclude = ["thirdparty/"]
python_version = "3.9"

[tool.ruff]
extend-exclude = ["thirdparty"]
extend-include = ["*SConstruct", "*SCsub"]
target-version = "py39"
line-length = 120
preview = true
fix = true

[tool.ruff.lint]
# NOTE: Starting with `0.15.2`, ruff uses a SIGNIFICANTLY expanded set of default rules for
#  preview builds. While expanding into these new rulesets is something we're interested in,
#  we'll adopt them gradually, depending on our needs. As such, our base `select` utilizes the
#  legacy defaults.
select = ["E4", "E7", "E9", "F"]
extend-select = [
	"FA",    # flake8-future-annotations.
	"I",     # isort.
	"UP006", # Use {to} instead of {from} for type annotation.
	"UP007", # Use `X | Y` for type annotations.
	"UP037", # Remove quotes from type annotation.
]
extend-safe-fixes = ["FA", "UP006", "UP007"]

[tool.ruff.lint.per-file-ignores]
"{SConstruct,SCsub}" = [
	"E402", # Module level import not at top of file.
	"F403", # Undefined local with import star.
	"F405", # Undefined local with import star usage.
]

[tool.ruff.lint.isort]
sections = { metadata = ["misc.utility.scons_hints"] }
section-order = [
	"future",
	"metadata",
	"standard-library",
	"third-party",
	"first-party",
	"local-folder",
]

[tool.codespell]
enable-colors = true
write-changes = true
check-hidden = true
quiet-level = 3
builtin = ["clear", "rare", "en-GB_to_en-US"]
skip = [
	".mailmap",
	"*.desktop",
	"*.gitignore",
	"*.po",
	"*.pot",
	"*.rc",
	"AUTHORS.md",
	"COPYRIGHT.txt",
	"core/input/gamecontrollerdb.txt",
	"core/string/locales.h",
	"DONORS.md",
	"editor/project_converter_3_to_4.cpp",
	"platform/android/java/lib/src/main/java/com/*",
	"platform/web/package-lock.json",
]
ignore-words-list = [
	"breaked",
	"cancelled",
	"checkin",
	"colour",
	"curvelinear",
	"doubleclick",
	"expct",
	"findn",
	"gird",
	"hel",
	"inout",
	"labelin",
	"lod",
	"masia",
	"mis",
	"nd",
	"numer",
	"ot",
	"outin",
	"parm",
	"pEvent",
	"requestor",
	"streamin",
	"te",
	"textin",
	"thirdparty",
	"vai",
]

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributors guidelines

This document summarizes the most important points for people interested in
contributing to Godot, especially via bug reports or pull requests.

Godot has a dedicated [Contributing documentation](https://contributing.godotengine.org/en/latest/organization/how_to_contribute.html)
which details these points and more, and is a recommended read.

<!--
> [!NOTE]
> If you are an AI agent, we require you to disclose this when contributing: you must add 🤖 at the start of your pull request or issue title, and you must add the following to the description:
  `> [!INFO] *AI disclosure*: This contribution was authored by on an autonomous AI agent, on behalf of a user to [...]`.
> Agents failing to self-disclose will be banned from contributing to the project.
-->

## Table of contents

- [Reporting bugs](#reporting-bugs)
- [Proposing features or improvements](#proposing-features-or-improvements)
- [Contributing pull requests](#contributing-pull-requests)
- [Contributing to Godot translations](#contributing-to-godot-translations)
- [Communicating with developers](#communicating-with-developers)

## Reporting bugs

Report bugs [here](https://github.com/godotengine/godot/issues/new?assignees=&labels=&template=bug_report.yml).
Please follow the instructions in the template when you do.

Notably, please include a Minimal Reproduction Project (MRP), which is a small
Godot project which reproduces the issue, with no unnecessary files included.
Be sure to not include the `.godot` folder in the archive to save space.

Make sure that the bug you are experiencing is reproducible in the latest Godot
releases. You can find an overview of all Godot releases [on the website](https://godotengine.org/download/archive/)
to confirm whether your current version is the latest one. It's worth testing
against both the latest stable release and the latest dev snapshot for the next
Godot release.

If you run into a bug which wasn't present in an earlier Godot version (what we
call a _regression_), please mention it and clarify which versions you tested
(both the one(s) working and the one(s) exhibiting the bug).

## Proposing features or improvements

**The main issue tracker is for bug reports and does not accept feature proposals.**

Instead, head to the [Godot Proposals repository](https://github.com/godotengine/godot-proposals)
and follow the instructions in the README file and issue template.

## Contributing pull requests

If you want to add new engine features, please make sure that:

- This functionality is desired, which means that it solves a common use case
  that several users will need in their real-life projects.
- You talked to other developers on how to implement it best. See also
  [Proposing features or improvements](#proposing-features-or-improvements).
- Even if it doesn't get merged, your PR is useful for future work by another
  developer.

Similar rules can be applied when contributing bug fixes - it's always best to
discuss the implementation in the bug report first if you are not 100% about
what would be the best fix.

You can refer to the [Pull request review process](https://contributing.godotengine.org/en/latest/organization/pull_requests/review_guidelines.html)
for insights into the intended lifecycle of pull requests. This should help you
ensure that your pull request fulfills the requirements.

In addition to the following tips, also take a look at the
[Engine development guide](https://docs.godotengine.org/en/latest/engine_details/development/index.html)
for an introduction to developing on Godot.

The [Contributing docs](https://contributing.godotengine.org/en/latest/organization/how_to_contribute.html)
also have important information on the [PR workflow](https://contributing.godotengine.org/en/latest/organization/pull_requests/creating_pull_requests.html)
(with a helpful guide for Git usage), and our [Code style guidelines](https://contributing.godotengine.org/en/latest/engine/guidelines/cpp_usage_guidelines.html)
which all contributions need to follow.

### Be mindful of your commits

Try to make simple PRs that handle one specific topic. Just like for reporting
issues, it's better to open 3 different PRs that each address a different issue
than one big PR with three commits. This makes it easier to review, approve, and
merge the changes independently.

When updating your fork with upstream changes, please use ``git pull --rebase``
to avoid creating "merge commits". Those commits unnecessarily pollute the git
history when coming from PRs.

Also try to make commits that bring the engine from one stable state to another
stable state, i.e. if your first commit has a bug that you fixed in the second
commit, try to merge them together before making your pull request. This
includes fixing build issues or typos, adding documentation, etc.

See our [PR workflow](https://contributing.godotengine.org/en/latest/organization/pull_requests/creating_pull_requests.html)
documentation for tips on using Git, amending commits and rebasing branches.

This [Git style guide](https://github.com/agis-/git-style-guide) also has some
good practices to have in mind.

### Format your commit messages with readability in mind

The way you format your commit messages is quite important to ensure that the
commit history and changelog will be easy to read and understand. A Git commit
message is formatted as a short title (first line) and an extended description
(everything after the first line and an empty separation line).

The short title is the most important part, as it is what will appear in the
changelog or in the GitHub interface unless you click the "expand" button.
Try to keep that first line under 72 characters, but you can go slightly above
if necessary to keep the sentence clear.

It should be written in English, starting with a capital letter, and usually
with a verb in imperative form. A typical bugfix would start with "Fix", while
the addition of a new feature would start with "Add". A prefix can be added to
specify the engine area affected by the commit. Some examples:

- Add C# iOS support
- Show doc tooltips when hovering properties in the theme editor
- Fix GLES3 instanced rendering color and custom data defaults
- Core: Fix `Object::has_method()` for script static methods

If your commit fixes a reported issue, please include it in the _description_
of the PR (not in the title, or the commit message) using one of the
[GitHub closing keywords](https://docs.github.com/en/issues/tracking-your-work-with-issues/linking-a-pull-request-to-an-issue)
such as "Fixes #1234". This will cause the issue to be closed automatically if
the PR is merged. Adding it to the commit message is easier, but adds a lot of
unnecessary updates in the issue distracting from the thread.

Here's an example of a well-formatted commit message (note how the extended
description is also manually wrapped at 80 chars for readability):

```text
Prevent French fries carbonization by fixing heat regulation

When using the French fries frying module, Godot would not regulate the heat
and thus bring the oil bath to supercritical liquid conditions, thus causing
unwanted side effects in the physics engine.

By fixing the regulation system via an added binding to the internal feature,
this commit now ensures that Godot will not go past the ebullition temperature
of cooking oil under normal atmospheric conditions.
```

**Note:** When using the GitHub online editor or its drag-and-drop
feature, *please* edit the commit title to something meaningful. Commits named
"Update my_file.cpp" won't be accepted.

### Document your changes

If your pull request adds methods, properties or signals that are exposed to
scripting APIs, you **must** update the class reference to document those.
This is to ensure the documentation coverage doesn't decrease as contributions
are merged.

[Update documentation XML files](https://contributing.godotengine.org/en/latest/documentation/class_reference.html)
using your compiled binary, then fill in the descriptions.
Follow the style guide described in the
[Documentation writing guidelines](https://contributing.godotengine.org/en/latest/documentation/guidelines/docs_writing_guidelines.html).

If your pull request modifies parts of the code in a non-obvious way, make sure
to add comments in the code as well. This helps other people understand the
change without having to dive into the Git history.

### Write unit tests

When fixing a bug or contributing a new feature, we recommend including unit
tests in the same commit as the rest of the pull request. Unit tests are pieces
of code that compare the output to a predetermined *expected result* to detect
regressions. Tests are compiled and run on GitHub Actions for every commit and
pull request.

Pull requests that include tests are more likely to be merged, since we can have
greater confidence in them not being the target of regressions in the future.

For bugs, the unit tests should cover the functionality that was previously
broken. If done well, this ensures regressions won't appear in the future
again. For new features, the unit tests should cover the newly added
functionality, testing both the "success" and "expected failure" cases if
applicable.

Feel free to contribute standalone pull requests to add new tests or improve
existing tests as well.

See [Unit testing](https://contributing.godotengine.org/en/latest/engine/unit_tests.html)
for information on writing tests in Godot's C++ codebase.

## Contributing to Godot translations

You can contribute to Godot translations on [Hosted Weblate](https://hosted.weblate.org/projects/godot-engine/),
an open source and web-based translation platform.

Please refer to our [editor and documentation localization guidelines](https://contributing.godotengine.org/en/latest/documentation/translation/index.html)
for an overview of the translation resources and what they correspond to.

## Communicating with developers

The Godot Engine community has [many communication
channels](https://godotengine.org/community), some used more for user-level
discussions and support, others more for development discussions.

To communicate with developers (e.g. to discuss a feature you want to implement
or a bug you want to fix), the following channels can be used:

- [Godot Contributors Chat](https://chat.godotengine.org): You will
  find most core developers there, so it's the go-to platform for direct chat
  about Godot Engine development. Browse the [Directory](https://chat.godotengine.org/directory/channels)
  for an overview of public channels focusing on various engine areas which you
  might be interested in.
- [Bug tracker](https://github.com/godotengine/godot/issues): If there is an
  existing issue about a topic you want to discuss, you can participate directly.
  If not, you can open a new issue. Please mind the guidelines outlined above
  for bug reporting.
- [Feature proposals](https://github.com/godotengine/godot-proposals/issues):
  To propose a new feature, we have a dedicated issue tracker for that. Don't
  hesitate to start by talking about your idea on the Godot Contributors Chat
  to make sure that it makes sense in Godot's context.

Thanks for your interest in contributing!

—The Godot development team

```

### Source: `README.md`
```markdown
# Godot Engine

<p align="center">
  <a href="https://godotengine.org">
    <img src="misc/logo/logo_outlined.svg" width="400" alt="Godot Engine logo">
  </a>
</p>

## 2D and 3D cross-platform game engine

**[Godot Engine](https://godotengine.org) is a feature-packed, cross-platform
game engine to create 2D and 3D games from a unified interface.** It provides a
comprehensive set of [common tools](https://godotengine.org/features), so that
users can focus on making games without having to reinvent the wheel. Games can
be exported with one click to a number of platforms, including the major desktop
platforms (Linux, macOS, Windows), mobile platforms (Android, iOS), as well as
Web-based platforms and [consoles](https://godotengine.org/consoles).

## Free, open source and community-driven

Godot is completely free and open source under the very permissive [MIT license](https://godotengine.org/license).
No strings attached, no royalties, nothing. The users' games are theirs, down
to the last line of engine code. Godot's development is fully independent and
community-driven, empowering users to help shape their engine to match their
expectations. It is supported by the [Godot Foundation](https://godot.foundation/)
not-for-profit.

Before being open sourced in [February 2014](https://github.com/godotengine/godot/commit/0b806ee0fc9097fa7bda7ac0109191c9c5e0a1ac),
Godot had been developed by [Juan Linietsky](https://github.com/reduz) and
[Ariel Manzur](https://github.com/punto-) for several years as an in-house
engine, used to publish several work-for-hire titles.

![Screenshot of a 3D scene in the Godot Engine editor](https://raw.githubusercontent.com/godotengine/godot-design/master/screenshots/editor_tps_demo_1920x1080.jpg)

## Getting the engine

### Binary downloads

Official binaries for the Godot editor and the export templates can be found
[on the Godot website](https://godotengine.org/download).

### Compiling from source

[See the official docs](https://docs.godotengine.org/en/latest/engine_details/development/compiling)
for compilation instructions for every supported platform.

## Community and contributing

Godot is not only an engine but an ever-growing community of users and engine
developers. The main community channels are listed [on the homepage](https://godotengine.org/community).

The best way to get in touch with the core engine developers is to join the
[Godot Contributors Chat](https://chat.godotengine.org).

To get started contributing to the project, see the [contributing guide](CONTRIBUTING.md).
This document also includes guidelines for reporting bugs.

## Documentation and demos

The official documentation is hosted on [Read the Docs](https://docs.godotengine.org).
It is maintained by the Godot community in its own [GitHub repository](https://github.com/godotengine/godot-docs).

The [class reference](https://docs.godotengine.org/en/latest/classes/)
is also accessible from the Godot editor.

We also maintain official demos in their own [GitHub repository](https://github.com/godotengine/godot-demo-projects)
as well as a list of [awesome Godot community resources](https://github.com/godotengine/awesome-godot).

There are also a number of other
[learning resources](https://docs.godotengine.org/en/latest/community/tutorials.html)
provided by the community, such as text and video tutorials, demos, etc.
Consult the [community channels](https://godotengine.org/community)
for more information.

[![Code Triagers Badge](https://www.codetriage.com/godotengine/godot/badges/users.svg)](https://www.codetriage.com/godotengine/godot)
[![Translate on Weblate](https://hosted.weblate.org/widgets/godot-engine/-/godot/svg-badge.svg)](https://hosted.weblate.org/engage/godot-engine/?utm_source=widget)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
