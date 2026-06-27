# Technical System Context: zed-industries/zed

**Repository URL:** https://github.com/zed-industries/zed
**Primary Language:** Rust
**Description:** Code at the speed of thought – Zed is a high-performance, multiplayer code editor from the creators of Atom and Tree-sitter.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .cargo/
  - ci-config.toml
  - collab-config.toml
  - config.toml
- .cloudflare/
  - README.md
  - docs-proxy/
  - open-source-website-assets/
- .config/
  - nextest.toml
- .factory/
  - prompts/
  - skills/
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS.hold
  - DISCUSSION_TEMPLATE/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - actionlint.yml
  - actions/
  - cherry-pick-bot.yml
  - pull_request_template.md
  - workflows/
- .gitignore
- .mailmap
- .prettierrc
- .rules
- .zed/
  - debug.json
  - settings.json
  - tasks.json
- AGENTS.md
- CLAUDE.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Cargo.lock
- Cargo.toml
- Dockerfile-collab
- Dockerfile-collab.dockerignore
- Dockerfile-cross.dockerignore
- Dockerfile-distros
- Dockerfile-distros.dockerignore
- GEMINI.md
- LICENSE-AGPL
- LICENSE-APACHE
- LICENSE-GPL
- Procfile
- Procfile.all
- Procfile.web
- README.md
- REVIEWERS.conl
- assets/
  - badge/
  - fonts/
  - icons/
  - images/
  - keymaps/
  - prompts/
  - settings/
  - sounds/
  - themes/
- ci/
  - Dockerfile.namespace
- clippy.toml
- compose.yml
- crates/
  - acp_thread/
  - acp_tools/
  - action_log/
  - activity_indicator/
  - agent/
  - agent_servers/
  - agent_settings/
  - agent_ui/
  - ai_onboarding/
  - anthropic/
  - askpass/
  - assets/
  - audio/
  - auto_update/
  - auto_update_helper/
  - auto_update_ui/
  - aws_http_client/
  - bedrock/
  - breadcrumbs/
  - buffer_diff/
  - call/
  - channel/
  - cli/
  - client/
  - clock/
  - cloud_api_client/
  - cloud_api_types/
  - cloud_llm_client/
  - codestral/
  - collab/
  - collab_ui/
  - collections/
  - command_palette/
  - command_palette_hooks/
  - component/
  - component_preview/
  - context_server/
  - copilot/
  - copilot_chat/
  - copilot_ui/
  - crashes/
  - credentials_provider/
  - csv_preview/
  - dap/
  - dap_adapters/
  - db/
  - debug_adapter_extension/
  - debugger_tools/
  - debugger_ui/
  - deepseek/
  - denoise/
  - dev_container/
  - diagnostics/
  - docs_preprocessor/
  - edit_prediction/
  - edit_prediction_cli/
  - edit_prediction_context/
  - edit_prediction_metrics/
  - edit_prediction_types/
  - edit_prediction_ui/
  - editor/
  - encoding_selector/
  - env_var/
  - etw_tracing/
  - eval_cli/
  - eval_utils/
  - explorer_command_injector/
  - extension/
  - extension_api/
  - extension_cli/
  - extension_host/
  - extensions_ui/
  - feature_flags/
  - feature_flags_macros/
  - feedback/
  - file_finder/
  - file_icons/
  - fs/
  - fs_benchmarks/
  - fuzzy/
  - fuzzy_nucleo/
  - git/
  - git_graph/
  - git_hosting_providers/
  - git_ui/
  - go_to_line/
  - google_ai/
  - gpui/
  - gpui_linux/
  - gpui_macos/
  - gpui_macros/
  - gpui_platform/
  - gpui_shared_string/
  - gpui_tokio/
  - gpui_util/
  - gpui_web/
  - gpui_wgpu/
  - gpui_windows/
  - grammars/
  - html_to_markdown/
  - http_client/
  - http_client_tls/
  - icons/
  - image_viewer/
  - input_latency_ui/
  - inspector_ui/
  - install_cli/
  - journal/
  - json_schema_store/
  - keymap_editor/
  - language/
  - language_core/
  - language_extension/
  - language_model/
  - language_model_core/
  - language_models/
  - language_models_cloud/
  - language_onboarding/
  - language_selector/
  - language_tools/
  - languages/
  - line_ending_selector/
  - livekit_api/
  - livekit_client/
  - lmstudio/
  - lsp/
  - markdown/
  - markdown_preview/
  - media/
  - menu/
  - migrator/
  - miniprofiler_ui/
  - mistral/
  - multi_buffer/
  - nc/
  - net/
  - node_runtime/
  - notifications/
  - ollama/
  - onboarding/
  - open_ai/
  - open_path_prompt/
  - open_router/
  - opencode/
  - outline/
  - outline_panel/
  - panel/
  - paths/
  - picker/
  - platform_title_bar/
  - prettier/
  - project/
  - project_benchmarks/
  - project_panel/
  - project_symbols/
  - prompt_store/
  - proto/
  - recent_projects/
  - refineable/
  - release_channel/
  - remote/
  - remote_connection/
  - remote_server/
  - repl/
  - reqwest_client/
  - rope/
  - rpc/
  - rules_library/
  - scheduler/
  - schema_generator/
  - search/
  - session/
  - settings/
  - settings_content/
  - settings_json/
  - settings_macros/
  - settings_profile_selector/
  - settings_ui/
  - shell_command_parser/
  - sidebar/
  - snippet/
  - snippet_provider/
  - snippets_ui/
  - sqlez/
  - sqlez_macros/
  - streaming_diff/
  - sum_tree/
  - svg_preview/
  - syntax_theme/
  - system_specs/
  - tab_switcher/
  - task/
  - tasks_ui/
  - telemetry/
  - telemetry_events/
  - terminal/
  - terminal_view/
  - text/
  - theme/
  - theme_extension/
  - theme_importer/
  - theme_selector/
  - theme_settings/
  - time_format/
  - title_bar/
  - toolchain_selector/
  - ui/
  - ui_input/
  - ui_macros/
  - ui_prompt/
  - util/
  - util_macros/
  - vim/
  - vim_mode_setting/
  - watch/
  - web_search/
  - web_search_providers/
  - which_key/
  - windows_resources/
  - workspace/
  - worktree/
  - worktree_benchmarks/
  - x_ai/
  - zed/
  - zed_actions/
  - zed_credentials_provider/
  - zed_env_vars/
  - zeta_prompt/
  - zlog/
  - zlog_settings/
  - ztracing/
  - ztracing_macro/
- debug.plist
- default.nix
- docs/
  - .conventions/
  - .doc-examples/
  - .gitignore
  - .prettierignore
  - .prettierrc
  - .rules
  - AGENTS.md
  - README.md
  - book.toml
  - src/
  - theme/
- extensions/
  - .gitignore
  - EXTRACTION.md
  - README.md
  - glsl/
  - html/
  - proto/
  - test-extension/
  - workflows/
- flake.lock
- flake.nix
- legal/
  - privacy-policy.md
  - subprocessors.md
  - terms.md
  - third-party-terms.md
- livekit.yaml
- lychee.toml
- nix/
  - build.nix
  - dev/
  - livekit-libwebrtc/
  - modules/
  - toolchain.nix
- renovate.json
- rust-toolchain.toml
- rustfmt.toml
- script/
  - analyze_highlights.py
  - bootstrap
  - bootstrap.ps1
  - build-docker
  - bump-extension-cli
  - bump-gpui-version
  - bump-nightly
  - bump-zed-version
  - bundle-freebsd
  - bundle-linux
  - bundle-mac
  - bundle-windows.ps1
  - cargo
  - cargo-timing-info.js
  - check-keymaps
  - check-licenses
  - check-links
  - check-todos
  - cherry-pick
  - clear-target-dir-if-larger-than
  - clear-target-dir-if-larger-than.ps1
  - clippy
  - clippy.ps1
  - collab-flamegraph
  - crate-dep-graph
  - create-draft-release
  - danger/
  - debug-cli
  - deploy-collab
  - determine-release-channel
  - determine-release-channel.ps1
  - digital-ocean-db.sh
  - docs-strip-preview-callouts
  - docs-suggest
  - docs-suggest-publish
  - download-wasi-sdk
  - draft-release-notes
  - drop-test-dbs
  - exit-ci-if-dev-drive-is-full.ps1
  - flatpak/
  - freebsd
  - generate-action-metadata
  - generate-licenses
  - generate-licenses-csv
  - generate-licenses.ps1
  - generate-terms-rtf
  - get-crate-version
  - get-crate-version.ps1
  - get-pull-requests-since
  - get-release-notes-since
  - get-released-version
  - github-assign-contributor-issue.py
  - github-check-new-issue-for-duplicates.py
  - github-clean-issue-types.py
  - github-find-top-duplicated-bugs.py
  - github-label-issues-to-triage.py
  - github-pr-status
  - github-track-duplicate-bot-effectiveness.py
  - histogram
  - import-themes
  - install-cmake
  - install-linux
  - install-rustup.ps1
  - install.sh
  - kube-shell
  - lib/
  - licenses/
  - linux
  - metal-debug
  - mitm-proxy.sh
  - new-crate
  - prettier
  - prompts
  - randomized-test-ci
  - randomized-test-minimize
  - redeploy-vercel
  - remote-server
  - reset_db
  - run-background-agent-mvp-local
  - run-local-minio
  - run-unit-evals
  - seed-db
  - select-sentry-crash-candidates
  - sentry-fetch
  - setup-dev-driver.ps1
  - setup-sccache
  - setup-sccache.ps1
  - shellcheck-scripts
  - snap-build
  - snap-try
  - squawk
  - storybook
  - terms/
  - test-docs-suggest-batch
  - triage_watcher.jl
  - trigger-release
  - uninstall.sh
  - update-json-schemas
  - update_top_ranking_issues/
  - upload-extension-cli
  - upload-nightly
  - upload-nightly.ps1
  - verify-macos-document-icon
  - what-is-deployed
  - zed-local
- shell.nix
- tooling/
  - compliance/
  - perf/
  - xtask/
- typos.toml
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `Cargo.toml`
```toml
[workspace]
resolver = "2"
members = [
    "crates/acp_thread",
    "crates/acp_tools",
    "crates/action_log",
    "crates/activity_indicator",
    "crates/agent",
    "crates/agent_servers",
    "crates/agent_settings",
    "crates/agent_ui",
    "crates/ai_onboarding",
    "crates/anthropic",
    "crates/askpass",
    "crates/assets",
    "crates/audio",
    "crates/auto_update",
    "crates/auto_update_helper",
    "crates/auto_update_ui",
    "crates/aws_http_client",
    "crates/bedrock",
    "crates/breadcrumbs",
    "crates/buffer_diff",
    "crates/call",
    "crates/channel",
    "crates/cli",
    "crates/client",
    "crates/clock",
    "crates/cloud_api_client",
    "crates/cloud_api_types",
    "crates/cloud_llm_client",
    "crates/codestral",
    "crates/collab",
    "crates/collab_ui",
    "crates/collections",
    "crates/command_palette",
    "crates/command_palette_hooks",
    "crates/component",
    "crates/component_preview",
    "crates/context_server",
    "crates/copilot",
    "crates/copilot_chat",
    "crates/crashes",
    "crates/credentials_provider",
    "crates/csv_preview",
    "crates/dap",
    "crates/dap_adapters",
    "crates/db",
    "crates/debug_adapter_extension",
    "crates/debugger_tools",
    "crates/debugger_ui",
    "crates/deepseek",
    "crates/denoise",
    "crates/dev_container",
    "crates/diagnostics",
    "crates/docs_preprocessor",
    "crates/edit_prediction",
    "crates/edit_prediction_cli",
    "crates/edit_prediction_context",
    "crates/edit_prediction_metrics",
    "crates/edit_prediction_types",
    "crates/edit_prediction_ui",
    "crates/editor",
    "crates/encoding_selector",
    "crates/env_var",
    "crates/etw_tracing",
    "crates/eval_cli",
    "crates/eval_utils",
    "crates/explorer_command_injector",
    "crates/extension",
    "crates/extension_api",
    "crates/extension_cli",
    "crates/extension_host",
    "crates/extensions_ui",
    "crates/feature_flags",
    "crates/feature_flags_macros",
    "crates/feedback",
    "crates/file_finder",
    "crates/file_icons",
    "crates/fs",
    "crates/fs_benchmarks",
    "crates/fuzzy",
    "crates/fuzzy_nucleo",
    "crates/git",
    "crates/git_graph",
    "crates/git_hosting_providers",
    "crates/git_ui",
    "crates/go_to_line",
    "crates/google_ai",
    "crates/grammars",
    "crates/gpui",
    "crates/gpui_shared_string",
    "crates/gpui_linux",
    "crates/gpui_macos",
    "crates/gpui_macros",
    "crates/gpui_platform",
    "crates/gpui_tokio",
    "crates/gpui_util",
    "crates/gpui_web",
    "crates/gpui_wgpu",
    "crates/gpui_windows",
    "crates/html_to_markdown",
    "crates/http_client",
    "crates/http_client_tls",
    "crates/icons",
    "crates/image_viewer",
    "crates/input_latency_ui",
    "crates/inspector_ui",
    "crates/install_cli",
    "crates/journal",
    "crates/json_schema_store",
    "crates/keymap_editor",
    "crates/language",
    "crates/language_core",
    "crates/language_extension",
    "crates/language_model",
    "crates/language_model_core",
    "crates/language_models",
    "crates/language_models_cloud",
    "crates/language_onboarding",
    "crates/language_selector",
    "crates/language_tools",
    "crates/languages",
    "crates/line_ending_selector",
    "crates/livekit_api",
    "crates/livekit_client",
    "crates/lmstudio",
    "crates/lsp",
    "crates/markdown",
    "crates/markdown_preview",
    "crates/media",
    "crates/menu",
    "crates/migrator",
    "crates/miniprofiler_ui",
    "crates/mistral",
    "crates/multi_buffer",
    "crates/nc",
    "crates/net",
    "crates/node_runtime",
    "crates/notifications",
    "crates/ollama",
    "crates/onboarding",
    "crates/opencode",
    "crates/open_ai",
    "crates/open_path_prompt",
    "crates/open_router",
    "crates/outline",
    "crates/outline_panel",
    "crates/panel",
    "crates/paths",
    "crates/picker",
    "crates/platform_title_bar",
    "crates/prettier",
    "crates/project",
    "crates/project_benchmarks",
    "crates/project_panel",
    "crates/project_symbols",
    "crates/prompt_store",
    "crates/proto",
    "crates/recent_projects",
    "crates/refineable",
    "crates/refineable/derive_refineable",
    "crates/release_channel",
    "crates/remote",
    "crates/remote_connection",
    "crates/remote_server",
    "crates/repl",
    "crates/reqwest_client",
    "crates/rope",
    "crates/rpc",
    "crates/rules_library",
    "crates/scheduler",
    "crates/schema_generator",
    "crates/search",
    "crates/session",
    "crates/settings",
    "crates/settings_content",
    "crates/settings_json",
    "crates/settings_macros",
    "crates/settings_profile_selector",
    "crates/settings_ui",
    "crates/shell_command_parser",
    "crates/sidebar",
    "crates/snippet",
    "crates/snippet_provider",
    "crates/snippets_ui",
    "crates/sqlez",
    "crates/sqlez_macros",
    "crates/streaming_diff",
    "crates/sum_tree",
    "crates/svg_preview",
    "crates/system_specs",
    "crates/syntax_theme",
    "crates/tab_switcher",
    "crates/task",
    "crates/tasks_ui",
    "crates/telemetry",
    "crates/telemetry_events",
    "crates/terminal",
    "crates/terminal_view",
    "crates/text",
    "crates/theme",
    "crates/theme_extension",
    "crates/theme_settings",
    "crates/theme_importer",
    "crates/theme_selector",
    "crates/time_format",
    "crates/title_bar",
    "crates/toolchain_selector",
    "crates/ui",
    "crates/ui_input",
    "crates/ui_macros",
    "crates/ui_prompt",
    "crates/util",
    "crates/util_macros",
    "crates/vim",
    "crates/vim_mode_setting",
    "crates/watch",
    "crates/web_search",
    "crates/web_search_providers",
    "crates/which_key",
    "crates/workspace",
    "crates/worktree",
    "crates/worktree_benchmarks",
    "crates/x_ai",
    "crates/zed",
    "crates/zed_actions",
    "crates/windows_resources",
    "crates/zed_credentials_provider",
    "crates/zed_env_vars",
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to Zed

Thank you for helping us make Zed better!

All activity in Zed forums is subject to our [Code of
Conduct](https://zed.dev/code-of-conduct). Additionally, contributors must sign
our [Contributor License Agreement](https://zed.dev/cla) before their
contributions can be merged.

## Contribution ideas

Zed is a large project with a number of priorities. We spend most of
our time working on what we believe the product needs, but we also love working
with the community to improve the product in ways we haven't thought of (or had time to get to yet!)

In particular we love PRs that are:

- Fixing or extending the docs.
- Fixing bugs.
- Small enhancements to existing features to make them work for more people (making things work on more platforms/modes/whatever).
- Small extra features, like keybindings or actions you miss from other editors or extensions.
- Part of a Community Program like [Let's Git Together](https://github.com/zed-industries/zed/issues/41541).

If you're looking for concrete ideas:

- [Triaged bugs with confirmed steps to reproduce](https://github.com/zed-industries/zed/issues?q=is%3Aissue%20state%3Aopen%20type%3ABug%20label%3Astate%3Areproducible).
- [Area labels](https://github.com/zed-industries/zed/labels?q=area%3A*) to browse bugs in a specific part of the product you care about (after clicking on an area label, add type:Bug to the search).

If you're thinking about proposing or building a larger feature, read the [Zed Feature Process](./docs/src/development/feature-process.md) for how we think about feature design — what context to provide, what integration points to consider, and how to put together a strong proposal.

## Sending changes

The Zed culture values working code and synchronous conversations over long
discussion threads.

The best way to get us to take a look at a proposed change is to send a pull
request. We will get back to you (though this sometimes takes longer than we'd
like, sorry).

Although we will take a look, we tend to only merge about half the PRs that are
submitted. If you'd like your PR to have the best chance of being merged:

- Make sure the change is **desired**: we're always happy to accept bugfixes,
  but features should be confirmed with us first if you aim to avoid wasted
  effort. If there isn't already a GitHub issue for your feature with staff
  confirmation that we want it, start with a GitHub discussion rather than a PR.
- Include a clear description of **what you're solving**, and why it's important.
- Include **tests**. For UI changes, consider updating visual regression tests (see [Building Zed for macOS](./docs/src/development/macos.md#visual-regression-tests)).
- If it changes the UI, attach **screenshots** or screen recordings.
- Make the PR about **one thing only**, e.g. if it's a bugfix, don't add two
  features and a refactoring on top of that.
- Keep AI assistance under your judgement and responsibility: it's unlikely
  we'll merge a vibe-coded PR that the author doesn't understand.

The internal advice for reviewers is as follows:

- If the fix/feature is obviously great, and the code is great. Hit merge.
- If the fix/feature is obviously great, and the code is nearly great. Send PR comments, or offer to pair to get things perfect.
- If the fix/feature is not obviously great, or the code needs rewriting from scratch. Close the PR with a thank you and some explanation.

If you need more feedback from us: the best way is to be responsive to
Github comments, or to offer up time to pair with us.

If you need help deciding how to fix a bug, or finish implementing a feature
that we've agreed we want, please open a PR early so we can discuss how to make
the change with code in hand.

### UI/UX checklist

When your changes affect UI, consult this checklist:

**Accessibility / Ergonomics**
- Do all keyboard shortcuts work as intended?
- Are shortcuts discoverable (tooltips, menus, docs)?
- Do all mouse actions work (drag, context menus, resizing, scrolling)?
- Does the feature look great in light mode and dark mode?
- Are hover states, focus rings, and active states clear and consistent?
- Is it usable without a mouse (keyboard-only navigation)?

**Responsiveness**
- Does the UI scale gracefully on:
    - Narrow panes (e.g., side-by-side split views)?
    - Short panes (e.g., laptops with 13" displays)?
    - High-DPI / Retina displays?
- Does resizing panes or windows keep the UI usable and attractive?
- Do dialogs or modals stay centered and within viewport bounds?

**Platform Consistency**
- Is the feature fully usable on Windows, Linux, and Mac?
- Does it respect system-level settings (fonts, scaling, input methods)?

**Performance**
- All user interactions must have instant feedback.
    - If the user requests something slow (e.g. an LLM generation) there should be some indication of the work in progress.
- Does it handle large files, big projects, or heavy workloads without degrading?
- Frames must take no more than 8ms (120fps)

**Consistency**
- Does it match Zed’s design language (spacing, typography, icons)?
- Are terminology, labels, and tone consistent with the rest of Zed?
- Are interactions consistent (e.g., how tabs close, how modals dismiss, how errors show)?

**Internationalization & Text**
- Are strings concise, clear, and unambiguous?
- Do we avoid internal Zed jargon that only insiders would know?

**User Paths & Edge Cases**
- What does the happy path look like?
- What does the unhappy path look like? (errors, rejections, invalid states)
- How does it work in offline vs. online states?
- How does it work in unauthenticated vs. authenticated states?
- How does it behave if data is missing, corrupted, or delayed?
- Are error messages actionable and consistent with Zed’s voice?

**Discoverability & Learning**
- Can a first-time user figure it out without docs?
- Is there an intuitive way to undo/redo actions?
- Are power features discoverable but not intrusive?
- Is there a path from beginner → expert usage (progressive disclosure)?


## Things we will (probably) not merge

Although there are few hard and fast rules, typically we don't merge:

- Anything that can be provided by an extension. For example a new language, or theme. For adding themes or support for a new language to Zed, check out our [docs on developing extensions](https://zed.dev/docs/extensions/developing-extensions).
- New file icons. Zed's default icon theme consists of icons that are hand-designed to fit together in a cohesive manner, please don't submit PRs with off-the-shelf SVGs.
- Features where (in our subjective opinion) the extra complexity isn't worth it for the number of people who will benefit.
- Giant refactorings.
- Non-trivial changes with no tests.
- Stylistic code changes that do not alter any app logic. Reducing allocations, removing `.unwrap()`s, fixing typos is great; making code "more readable" — maybe not so much.
- Anything that seems AI-generated without understanding the output.

## Bird's-eye view of Zed

We suggest you keep the [Zed glossary](docs/src/development/glossary.md) at your side when starting out. It lists and explains some of the structures and terms you will see throughout the codebase.

Zed is made up of several smaller crates - let's go over those you're most likely to interact with:

- [`gpui`](/crates/gpui) is a GPU-accelerated UI framework which provides all of the building blocks for Zed. **We recommend familiarizing yourself with the root level GPUI documentation.**
- [`editor`](/crates/editor) contains the core `Editor` type that drives both the code editor and all various input fields within Zed. It also handles a display layer for LSP features such as Inlay Hints or code completions.
- [`project`](/crates/project) manages files and navigation within the filetree. It is also Zed's side of communication with LSP.
- [`workspace`](/crates/workspace) handles local state serialization and groups projects together.
- [`vim`](/crates/vim) is a thin implementation of Vim workflow over `editor`.
- [`lsp`](/crates/lsp) handles communication with external LSP server.
- [`language`](/crates/language) drives `editor`'s understanding of language - from providing a list of symbols to the syntax map.
- [`collab`](/crates/collab) is the collaboration server itself, driving the collaboration features such as project sharing.
- [`rpc`](/crates/rpc) defines messages to be exchanged with collaboration server.
- [`theme`](/crates/theme) defines the theme system and provides a default theme.
- [`ui`](/crates/ui) is a collection of UI components and common patterns used throughout Zed.
- [`cli`](/crates/cli) is the CLI crate which invokes the Zed binary.
- [`zed`](/crates/zed) is where all things come together, and the `main` entry point for Zed.

## Packaging Zed

Check our [notes for packaging Zed](https://zed.dev/docs/development/linux#notes-for-packaging-zed).

```

### Source: `README.md`
```markdown
# Zed

[![Zed](https://img.shields.io/endpoint?url=https://raw.githubusercontent.com/zed-industries/zed/main/assets/badge/v0.json)](https://zed.dev)
[![CI](https://github.com/zed-industries/zed/actions/workflows/run_tests.yml/badge.svg)](https://github.com/zed-industries/zed/actions/workflows/run_tests.yml)

Welcome to Zed, a high-performance, multiplayer code editor from the creators of [Atom](https://github.com/atom/atom) and [Tree-sitter](https://github.com/tree-sitter/tree-sitter).

---

### Installation

On macOS, Linux, and Windows you can [download Zed directly](https://zed.dev/download) or install Zed via your local package manager ([macOS](https://zed.dev/docs/installation#macos)/[Linux](https://zed.dev/docs/linux#installing-via-a-package-manager)/[Windows](https://zed.dev/docs/windows#package-managers)).

Other platforms are not yet available:

- Web ([tracking issue](https://github.com/zed-industries/zed/issues/5396))

### Developing Zed

- [Building Zed for macOS](./docs/src/development/macos.md)
- [Building Zed for Linux](./docs/src/development/linux.md)
- [Building Zed for Windows](./docs/src/development/windows.md)

### Contributing

See [CONTRIBUTING.md](./CONTRIBUTING.md) for ways you can contribute to Zed.

Also... we're hiring! Check out our [jobs](https://zed.dev/jobs) page for open roles.

### Licensing

License information for third party dependencies must be correctly provided for CI to pass.

We use [`cargo-about`](https://github.com/EmbarkStudios/cargo-about) to automatically comply with open source licenses. If CI is failing, check the following:

- Is it showing a `no license specified` error for a crate you've created? If so, add `publish = false` under `[package]` in your crate's Cargo.toml.
- Is the error `failed to satisfy license requirements` for a dependency? If so, first determine what license the project has and whether this system is sufficient to comply with this license's requirements. If you're unsure, ask a lawyer. Once you've verified that this system is acceptable add the license's SPDX identifier to the `accepted` array in `script/licenses/zed-licenses.toml`.
- Is `cargo-about` unable to find the license for a dependency? If so, add a clarification field at the end of `script/licenses/zed-licenses.toml`, as specified in the [cargo-about book](https://embarkstudios.github.io/cargo-about/cli/generate/config.html#crate-configuration).

## Sponsorship

Zed is developed by **Zed Industries, Inc.**, a for-profit company.

If you’d like to financially support the project, you can do so via GitHub Sponsors.
Sponsorships go directly to Zed Industries and are used as general company revenue.
There are no perks or entitlements associated with sponsorship.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
