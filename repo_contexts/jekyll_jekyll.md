# Technical System Context: jekyll/jekyll

**Repository URL:** https://github.com/jekyll/jekyll
**Primary Language:** Ruby
**Description:** :globe_with_meridians: Jekyll is a blog-aware static site generator in Ruby

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .codeclimate.yml
- .devcontainer/
  - Dockerfile
  - devcontainer.json
- .editorconfig
- .gitattributes
- .github/
  - CODEOWNERS
  - CODE_OF_CONDUCT.markdown
  - CONTRIBUTING.markdown
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - SECURITY.markdown
  - SUPPORT.markdown
  - actions/
  - config.yml
  - dependabot.yml
  - first-timers-issue-template.md
  - first-timers.yml
  - release-please-config.json
  - release-please-manifest.json
  - workflows/
- .gitignore
- .jrubyrc
- .rubocop.yml
- .rubocop_todo.yml
- Earthfile
- Gemfile
- History.markdown
- LICENSE
- README.markdown
- Rakefile
- benchmark/
  - capture-assign.rb
  - conditional_liquid.rb
  - end-with-vs-regexp
  - file-dir-ensure-trailing-slash
  - find-filter-vs-where-first-filters.rb
  - flat-map
  - hash-fetch
  - jekyll-sanitize-path
  - local-require
  - native-vs-pathutil-relative
  - parse-date
  - parse-include-tag-params.rb
  - path-manager.rb
  - proc-call-vs-yield
  - regexp-vs-include.rb
  - sanitize-url.rb
  - schwartzian_transform.rb
  - sequential-assignment
  - static-drop-vs-forwarded.rb
  - string-concat
  - string-replacement
  - symbol-to-proc
- docs/
  - .gitignore
  - CNAME
  - _config.yml
  - _data/
  - _docs/
  - _includes/
  - _layouts/
  - _posts/
  - _sass/
  - _tutorials/
  - css/
  - favicon.ico
  - fonts/
  - icomoon-selection.json
  - img/
  - js/
  - latest_version.txt
  - pages/
  - readme.md
- exe/
  - jekyll
- features/
  - cache.feature
  - collections.feature
  - collections_dir.feature
  - create_sites.feature
  - data.feature
  - drafts.feature
  - embed_filters.feature
  - frontmatter_defaults.feature
  - highlighting.feature
  - hooks.feature
  - include_relative_tag.feature
  - include_tag.feature
  - incremental_rebuild.feature
  - layout_data.feature
  - link_tag.feature
  - markdown.feature
  - pagination.feature
  - permalinks.feature
  - plugins.feature
  - post_data.feature
  - post_excerpts.feature
  - post_url_tag.feature
  - rendering.feature
  - site_configuration.feature
  - site_data.feature
  - step_definitions.rb
  - support/
  - theme.feature
  - theme_configuration.feature
  - theme_gem.feature
- jekyll.gemspec
- lib/
  - blank_template/
  - jekyll.rb
  - jekyll/
  - site_template/
  - theme_template/
- rake/
  - profile.rake
  - rubocop.rake
  - site.rake
  - task_utils/
- rubocop/
  - jekyll.rb
  - jekyll/
- script/
  - backport-pr
  - bootstrap
  - branding
  - cibuild
  - console
  - cucumber
  - default-site
  - fmt
  - memprof
  - profile-docs
  - proof
  - rubies
  - rubyprof
  - stackprof
  - test
  - travis
  - vendor-mimes
- test/
  - fixtures/
  - helper.rb
  - safe_glob_test[/
  - simplecov_custom_profile.rb
  - source/
  - test_ansi.rb
  - test_cleaner.rb
  - test_coffeescript.rb
  - test_collections.rb
  - test_command.rb
  - test_commands_serve.rb
  - test_commands_serve_servlet.rb
  - test_configuration.rb
  - test_convertible.rb
  - test_data_reader.rb
  - test_doctor_command.rb
  - test_document.rb
  - test_drop.rb
  - test_entry_filter.rb
  - test_excerpt.rb
  - test_excerpt_drop.rb
  - test_filters.rb
  - test_front_matter_defaults.rb
  - test_generated_site.rb
  - test_kramdown.rb
  - test_layout_reader.rb
  - test_liquid_extensions.rb
  - test_liquid_renderer.rb
  - test_log_adapter.rb
  - test_new_command.rb
  - test_page.rb
  - test_page_without_a_file.rb
  - test_path_manager.rb
  - test_path_sanitization.rb
  - test_plugin_manager.rb
  - test_post_reader.rb
  - test_publisher.rb
  - test_regenerator.rb
  - test_related_posts.rb
  - test_sass.rb
  - test_site.rb
  - test_site_drop.rb
  - test_static_file.rb
  - test_tag_highlight.rb
  - test_tag_include.rb
  - test_tag_include_relative.rb
  - test_tag_link.rb
  - test_tag_post_url.rb
  - test_theme.rb
  - test_theme_assets_reader.rb
  - test_theme_data_reader.rb
  - test_theme_drop.rb
  - test_url.rb
  - test_utils.rb
  - test_win_tz.rb
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*

No specific architecture or contributing docs found.

---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
