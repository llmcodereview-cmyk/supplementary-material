# Technical System Context: rubocop/rubocop

**Repository URL:** https://github.com/rubocop/rubocop
**Primary Language:** Ruby
**Description:** A Ruby static code analyzer and formatter, based on the community Ruby style guide.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .codespellrc
- .dir-locals.el
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - workflows/
- .gitignore
- .pre-commit-hooks.yaml
- .rspec
- .rubocop.yml
- .rubocop_todo.yml
- .simplecov
- .yamllint.yml
- .yardopts
- AGENTS.md
- CHANGELOG.md
- CLAUDE.md
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Gemfile
- LICENSE.txt
- README.md
- Rakefile
- assets/
  - logo.png
  - output.css.erb
  - output.html.erb
- bin/
  - console
  - setup
- changelog/
  - .gitkeep
  - fix_false_positive_in_lint_require_relative_self_path.md
  - fix_false_positive_warning_for_layout_closing_parenthesis_indentation_and_layout_comment_indentation.md
  - fix_false_positives_in_style_document_dynamic_eval_definition.md
  - fix_fix_target_finder_to_work_correctly_inside_hidden_20260414225805.md
  - fix_frozen-error_in_formatter_disabled_config_formatter.md
  - fix_layout_multiline_method_call_indentation_hash_pair_dot_alignment.md
  - fix_lint_missing_cop_enable_directive_with_push_pop.md
  - fix_regexp_literal_autocorrect_breaks_syntax_with_curly_braces.md
  - fix_style_copyright_autocorrect_with_or_without_hash_prefix.md
  - fix_style_if_inside_else_comment_autocorrect.md
  - fix_template_extractor_autocorrect_20260225231906.md
  - fix_while_until_modifier_conditional_body.md
  - new_implement_true_runner_parallelism_20260415120345.md
  - new_run_auto_gen_config_in_parallel_20260310234345.md
- config/
  - default.yml
  - internal_affairs.yml
  - obsoletion.yml
- docs/
  - antora.yml
  - modules/
- exe/
  - rubocop
- lib/
  - rubocop.rb
  - rubocop/
  - ruby_lsp/
- logo/
  - rubo-logo-horizontal-white.png
  - rubo-logo-horizontal.png
  - rubo-logo-square-white.png
  - rubo-logo-square.png
  - rubo-logo-symbol-white.png
  - rubo-logo-symbol.png
  - rubocop-final-logo.eps
- relnotes/
  - CHANGELOG_v0.md
  - v0.19.0.md
  - v0.19.1.md
  - v0.20.0.md
  - v0.20.1.md
  - v0.21.0.md
  - v0.22.0.md
  - v0.23.0.md
  - v0.24.0.md
  - v0.24.1.md
  - v0.25.0.md
  - v0.26.0.md
  - v0.26.1.md
  - v0.27.0.md
  - v0.27.1.md
  - v0.28.0.md
  - v0.29.0.md
  - v0.29.1.md
  - v0.30.0.md
  - v0.30.1.md
  - v0.31.0.md
  - v0.32.0.md
  - v0.32.1.md
  - v0.33.0.md
  - v0.34.0.md
  - v0.34.1.md
  - v0.34.2.md
  - v0.35.0.md
  - v0.36.0.md
  - v0.37.0.md
  - v0.37.1.md
  - v0.37.2.md
  - v0.38.0.md
  - v0.39.0.md
  - v0.40.0.md
  - v0.41.0.md
  - v0.41.2.md
  - v0.42.0.md
  - v0.43.0.md
  - v0.44.0.md
  - v0.45.0.md
  - v0.46.0.md
  - v0.47.0.md
  - v0.47.1.md
  - v0.48.0.md
  - v0.48.1.md
  - v0.49.0.md
  - v0.49.1.md
  - v0.50.0.md
  - v0.51.0.md
  - v0.52.0.md
  - v0.52.1.md
  - v0.53.0.md
  - v0.54.0.md
  - v0.55.0.md
  - v0.56.0.md
  - v0.57.0.md
  - v0.57.1.md
  - v0.57.2.md
  - v0.58.0.md
  - v0.58.1.md
  - v0.58.2.md
  - v0.59.0.md
  - v0.59.1.md
  - v0.59.2.md
  - v0.60.0.md
  - v0.61.0.md
  - v0.61.1.md
  - v0.62.0.md
  - v0.63.0.md
  - v0.63.1.md
  - v0.64.0.md
  - v0.65.0.md
  - v0.66.0.md
  - v0.67.0.md
  - v0.67.1.md
  - v0.67.2.md
  - v0.68.0.md
  - v0.68.1.md
  - v0.69.0.md
  - v0.70.0.md
  - v0.71.0.md
  - v0.72.0.md
  - v0.73.0.md
  - v0.74.0.md
  - v0.75.0.md
  - v0.75.1.md
  - v0.76.0.md
  - v0.77.0.md
  - v0.78.0.md
  - v0.79.0.md
  - v0.80.0.md
  - v0.80.1.md
  - v0.81.0.md
  - v0.82.0.md
  - v0.83.0.md
  - v0.84.0.md
  - v0.85.0.md
  - v0.85.1.md
  - v0.86.0.md
  - v0.87.0.md
  - v0.87.1.md
  - v0.88.0.md
  - v0.89.0.md
  - v0.89.1.md
  - v0.90.0.md
  - v0.91.0.md
  - v0.91.1.md
  - v0.92.0.md
  - v0.93.0.md
  - v0.93.1.md
  - v1.0.0.md
  - v1.1.0.md
  - v1.10.0.md
  - v1.11.0.md
  - v1.12.0.md
  - v1.12.1.md
  - v1.13.0.md
  - v1.14.0.md
  - v1.15.0.md
  - v1.16.0.md
  - v1.16.1.md
  - v1.17.0.md
  - v1.18.0.md
  - v1.18.1.md
  - v1.18.2.md
  - v1.18.3.md
  - v1.18.4.md
  - v1.19.0.md
  - v1.19.1.md
  - v1.2.0.md
  - v1.20.0.md
  - v1.21.0.md
  - v1.22.0.md
  - v1.22.1.md
  - v1.22.2.md
  - v1.22.3.md
  - v1.23.0.md
  - v1.24.0.md
  - v1.24.1.md
  - v1.25.0.md
  - v1.25.1.md
  - v1.26.0.md
  - v1.26.1.md
  - v1.27.0.md
  - v1.28.0.md
  - v1.28.1.md
  - v1.28.2.md
  - v1.29.0.md
  - v1.29.1.md
  - v1.3.0.md
  - v1.3.1.md
  - v1.30.0.md
  - v1.30.1.md
  - v1.31.0.md
  - v1.31.1.md
  - v1.31.2.md
  - v1.32.0.md
  - v1.33.0.md
  - v1.34.0.md
  - v1.34.1.md
  - v1.35.0.md
  - v1.35.1.md
  - v1.36.0.md
  - v1.37.0.md
  - v1.37.1.md
  - v1.38.0.md
  - v1.39.0.md
  - v1.4.0.md
  - v1.4.1.md
  - v1.4.2.md
  - v1.40.0.md
  - v1.41.0.md
  - v1.41.1.md
  - v1.42.0.md
  - v1.43.0.md
  - v1.44.0.md
  - v1.44.1.md
  - v1.45.0.md
  - v1.45.1.md
  - v1.46.0.md
  - v1.47.0.md
  - v1.48.0.md
  - v1.48.1.md
  - v1.49.0.md
  - v1.5.0.md
  - v1.5.1.md
  - v1.5.2.md
  - v1.50.0.md
  - v1.50.1.md
  - v1.50.2.md
  - v1.51.0.md
  - v1.52.0.md
  - v1.52.1.md
  - v1.53.0.md
  - v1.53.1.md
  - v1.54.0.md
  - v1.54.1.md
  - v1.54.2.md
  - v1.55.0.md
  - v1.55.1.md
  - v1.56.0.md
  - v1.56.1.md
  - v1.56.2.md
  - v1.56.3.md
  - v1.56.4.md
  - v1.57.0.md
  - v1.57.1.md
  - v1.57.2.md
  - v1.58.0.md
  - v1.59.0.md
  - v1.6.0.md
  - v1.6.1.md
  - v1.60.0.md
  - v1.60.1.md
  - v1.60.2.md
  - v1.61.0.md
  - v1.62.0.md
  - v1.62.1.md
  - v1.63.0.md
  - v1.63.1.md
  - v1.63.2.md
  - v1.63.3.md
  - v1.63.4.md
  - v1.63.5.md
  - v1.64.0.md
  - v1.64.1.md
  - v1.65.0.md
  - v1.65.1.md
  - v1.66.0.md
  - v1.66.1.md
  - v1.67.0.md
  - v1.68.0.md
  - v1.69.0.md
  - v1.69.1.md
  - v1.69.2.md
  - v1.7.0.md
  - v1.70.0.md
  - v1.71.0.md
  - v1.71.1.md
  - v1.71.2.md
  - v1.72.0.md
  - v1.72.1.md
  - v1.72.2.md
  - v1.73.0.md
  - v1.73.1.md
  - v1.73.2.md
  - v1.74.0.md
  - v1.75.0.md
  - v1.75.1.md
  - v1.75.2.md
  - v1.75.3.md
  - v1.75.4.md
  - v1.75.5.md
  - v1.75.6.md
  - v1.75.7.md
  - v1.75.8.md
  - v1.76.0.md
  - v1.76.1.md
  - v1.76.2.md
  - v1.77.0.md
  - v1.78.0.md
  - v1.79.0.md
  - v1.79.1.md
  - v1.79.2.md
  - v1.8.0.md
  - v1.8.1.md
  - v1.80.0.md
  - v1.80.1.md
  - v1.80.2.md
  - v1.81.0.md
  - v1.81.1.md
  - v1.81.6.md
  - v1.81.7.md
  - v1.82.0.md
  - v1.82.1.md
  - v1.84.0.md
  - v1.84.1.md
  - v1.84.2.md
  - v1.85.0.md
  - v1.85.1.md
  - v1.86.0.md
  - v1.86.1.md
  - v1.9.0.md
  - v1.9.1.md
- rubocop.gemspec
- spec/
  - core_ext/
  - fixtures/
  - isolated_environment_spec.rb
  - project_spec.rb
  - rubocop/
  - ruby_lsp/
  - spec_helper.rb
  - support/
  - tasks/
- tasks/
  - changelog.rake
  - changelog.rb
  - check_commit.rake
  - codespell.rake
  - cops_documentation.rake
  - cut_release.rake
  - new_cop.rake
  - prof.rake
  - references.rake
  - spec_runner.rake
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing

If you discover issues, have ideas for improvements or new features,
please report them to the [issue tracker][1] of the repository or
submit a pull request. Please, try to follow these guidelines when you
do so.

## Issue reporting

* Check that the issue has not already been reported.
* Check that the issue has not already been fixed in the latest code
  (a.k.a. `master`).
* Be clear, concise and precise in your description of the problem.
* Open an issue with a descriptive title and a summary in grammatically correct,
  complete sentences.
* Include the output of `rubocop -V`:

```console
$ rubocop -V
1.86.1 (using Parser 3.3.7.2, rubocop-ast 1.49.0, analyzing as Ruby 3.4, running on ruby 3.4.8) [x86_64-linux]
  - rubocop-performance 1.26.1
  - rubocop-rspec 3.9.0
```

* Include any relevant code to the issue summary.

## Pull requests

* Fork the project.
* If you're adding or making changes to cops, read the [Development docs](https://docs.rubocop.org/rubocop/development.html)
* Use a topic/feature branch to easily amend a pull request later, if necessary.
* Write [good commit messages][3].
* Use the same coding conventions as the rest of the project.
* Commit and push until you are happy with your contribution.
* If your change has a corresponding open GitHub issue, prefix the commit message with `[Fix #github-issue-number]`.
* Make sure to add tests for it. This is important so I don't break it
  in a future version unintentionally.
* Add a changelog entry by creating a file `changelog/{type}_{some_description}.md`. See [changelog entry format](#changelog-entry-format) for details.
* Please try not to mess with the Rakefile, version, or history. If
  you want to have your own version, or is otherwise necessary, that
  is fine, but please isolate to its own commit so I can cherry-pick
  around it.
* Make sure the test suite is passing and the code you wrote doesn't produce
  RuboCop offenses (usually this is as simple as running `bundle exec rake`).
* Squash related commits together.
* Open a [pull request][4] that relates to *only* one subject with a clear title
  and description in grammatically correct, complete sentences.

### Spell Checking

We are running [codespell](https://github.com/codespell-project/codespell) with GitHub Actions to check spelling and
[codespell](https://pypi.org/project/codespell/) runs against a [small custom dictionary](https://github.com/rubocop/rubocop/blob/master/.codespellrc).

If you have `codespell` locally available in your `$PATH`, `bundle exec rake` will run it for you.

### Linting YAML files

We are running [yamllint](https://github.com/adrienverge/yamllint) for linting YAML files. This is also run by [GitHub Actions](https://github.com/rubocop/rubocop/blob/master/.github/workflows/linting.yml).
`yamllint` is written in [Python](https://www.python.org/) and you can run it with:

```console
$ yamllint .
```

### Creating changelog entries

Changelog entries are just files under the `changelog/` folder that will be merged
into `CHANGELOG.md` at release time. You can create new changelog entries like this:

```console
$ bundle exec rake changelog:new
$ bundle exec rake changelog:fix
$ bundle exec rake changelog:change
```

Those commands correspond to "new feature", "bug-fix" and "changed" entries in the changelog.

Of course, you can also create the changelog entries files manually as well.
Just make sure they are properly named.

### Changelog entry format

Here are a few examples:

```markdown
* [#716](https://github.com/rubocop/rubocop/issues/716): Fixed a regression in the autocorrection logic of `MethodDefParentheses`. ([@bbatsov][])
* [#7542](https://github.com/rubocop/rubocop/pull/7542): **(Breaking)** Move `LineLength` cop from `Metrics` department to `Layout` department. ([@koic][])
```

* Create one file `changelog/{type}_{some_description}.md`, where `type` is `new` (New feature), `fix` or `change`, and `some_description` is unique to avoid conflicts. Task `changelog:fix` (or `:new` or `:change`) can help you.
* Mark it up in [Markdown syntax][6].
* The entry should be a single line, starting with `* ` (an asterisk and a space).
* If the change has a related GitHub issue (e.g. a bug fix for a reported issue), put a link to the issue as `[#123](https://github.com/rubocop/rubocop/issues/123): `.
* Describe the brief of the change. The sentence should end with a punctuation.
* If this is a breaking change, mark it with `**(Breaking)**`.
* At the end of the entry, add an implicit link to your GitHub user page as `([@username][])`.

[1]: https://github.com/rubocop/rubocop/issues
[3]: https://tbaggery.com/2008/04/19/a-note-about-git-commit-messages.html
[4]: https://help.github.com/articles/about-pull-requests
[6]: https://daringfireball.net/projects/markdown/syntax

```

### Source: `README.md`
```markdown
<p align="center">
  <img src="https://raw.githubusercontent.com/rubocop/rubocop/master/logo/rubo-logo-horizontal-white.png" alt="RuboCop Logo"/>
</p>

----------
[![Ruby Style Guide](https://img.shields.io/badge/code_style-rubocop-brightgreen.svg)](https://github.com/rubocop/rubocop)
[![Gem Version](https://badge.fury.io/rb/rubocop.svg)](https://badge.fury.io/rb/rubocop)
[![CI](https://github.com/rubocop/rubocop/actions/workflows/rubocop.yml/badge.svg)](https://github.com/rubocop/rubocop/actions/workflows/rubocop.yml)
[![Discord](https://img.shields.io/badge/chat-on%20discord-7289da.svg?sanitize=true)](https://discord.gg/wJjWvGRDmm)

> Role models are important. <br/>
> -- Officer Alex J. Murphy / RoboCop

**RuboCop** is a Ruby static code analyzer (a.k.a. `linter`) and code formatter. Out of the box it
will enforce many of the guidelines outlined in the community [Ruby Style
Guide](https://rubystyle.guide). Apart from reporting the problems discovered in your code,
RuboCop can also automatically fix many of them for you.

RuboCop is extremely flexible and most aspects of its behavior can be tweaked via various
[configuration options](https://github.com/rubocop/rubocop/blob/master/config/default.yml).

----------
[![Patreon](https://img.shields.io/badge/patreon-donate-orange.svg)](https://www.patreon.com/bbatsov)
[![OpenCollective](https://opencollective.com/rubocop/backers/badge.svg)](#open-collective-for-individuals)
[![OpenCollective](https://opencollective.com/rubocop/sponsors/badge.svg)](#open-collective-for-organizations)
[![Tidelift](https://tidelift.com/badges/package/rubygems/rubocop)](https://tidelift.com/subscription/pkg/rubygems-rubocop?utm_source=rubygems-rubocop&utm_medium=referral&utm_campaign=readme)

Working on RuboCop is often fun, but it also requires a great deal of time and energy.

**Please consider [financially supporting its ongoing development](#funding).**

## Installation

**RuboCop**'s installation is pretty standard:

```sh
gem install rubocop
```

If you'd rather install RuboCop using `bundler`, add a line for it in your
`Gemfile` (but set the `require` option to `false`, as it is a standalone tool):

```rb
gem 'rubocop', require: false
```

RuboCop is stable between minor versions, both in terms of API and cop configuration.
We aim to ease the maintenance of RuboCop extensions and the upgrades between RuboCop
releases. All big changes are reserved for major releases.
To prevent an unwanted RuboCop update you might want to use a conservative version lock
in your `Gemfile`:

```rb
gem 'rubocop', '~> 1.82', require: false
```

See [our versioning policy](https://docs.rubocop.org/rubocop/versioning.html) for further details.

## Quickstart

Just type `rubocop` in a Ruby project's folder and watch the magic happen.

```sh
cd my/cool/ruby/project
rubocop
```

> [!TIP]
>
> You can also use this magic in your favorite editor with RuboCop's
> [built-in LSP server](https://docs.rubocop.org/rubocop/usage/lsp.html).

## Documentation

You can read a lot more about RuboCop in its [official docs](https://docs.rubocop.org).

## Compatibility

RuboCop officially supports the following runtime Ruby implementations:

* MRI 2.7+
* JRuby 9.4+

It targets Ruby 2.0+ for code analysis.

See the [compatibility documentation](https://docs.rubocop.org/rubocop/compatibility.html) for further details.

## Readme Badge

If you use RuboCop in your project, you can include one of these badges in your readme to let people know that your code is written following the community Ruby Style Guide.

[![Ruby Style Guide](https://img.shields.io/badge/code_style-rubocop-brightgreen.svg)](https://github.com/rubocop/rubocop)

[![Ruby Style Guide](https://img.shields.io/badge/code_style-community-brightgreen.svg)](https://rubystyle.guide)

Here are the Markdown snippets for the two badges:

``` markdown
[![Ruby Style Guide](https://img.shields.io/badge/code_style-rubocop-brightgreen.svg)](https://github.com/rubocop/rubocop)

[![Ruby Style Guide](https://img.shields.io/badge/code_style-community-brightgreen.svg)](https://rubystyle.guide)
```

## Team

Here's a list of RuboCop's core developers:

* [Bozhidar Batsov](https://github.com/bbatsov) (author & head maintainer)
* [Jonas Arvidsson](https://github.com/jonas054)
* [Yuji Nakayama](https://github.com/yujinakayama) (retired)
* [Evgeni Dzhelyov](https://github.com/edzhelyov) (retired)
* [Ted Johansson](https://github.com/drenmi)
* [Masataka Kuwabara](https://github.com/pocke) (retired)
* [Koichi Ito](https://github.com/koic)
* [Maxim Krizhanovski](https://github.com/darhazer)
* [Benjamin Quorning](https://github.com/bquorning)
* [Marc-André Lafortune](https://github.com/marcandre)
* [Daniel Vandersluis](https://github.com/dvandersluis)

See the [team page](https://docs.rubocop.org/rubocop/about/team.html) for more details.

## Logo

RuboCop's logo was created by [Dimiter Petrov](https://www.chadomoto.com/). You can find the logo in various
formats [here](https://github.com/rubocop/rubocop/tree/master/logo).

The logo is licensed under a
[Creative Commons Attribution-NonCommercial 4.0 International License](https://creativecommons.org/licenses/by-nc/4.0/deed.en_GB).

## Contributors

Here's a [list](https://github.com/rubocop/rubocop/graphs/contributors) of
all the people who have contributed to the development of RuboCop.

I'm extremely grateful to each and every one of them!

If you'd like to contribute to RuboCop, please take the time to go
through our short
[contribution guidelines](CONTRIBUTING.md).

Converting more of the Ruby Style Guide into RuboCop cops is our top
priority right now. Writing a new cop is a great way to dive into RuboCop!

Of course, bug reports and suggestions for improvements are always
welcome. GitHub pull requests are even better! :-)

## Funding

While RuboCop is free software and will always be, the project would benefit immensely from some funding.
Raising a monthly budget of a couple of thousand dollars would make it possible to pay people to work on
certain complex features, fund other development related stuff (e.g. hardware, conference trips) and so on.
Raising a monthly budget of over $5000 would open the possibility of someone working full-time on the project
which would speed up the pace of development significantly.

We welcome both individual and corporate sponsors! We also offer a
wide array of funding channels to account for your preferences
(although
currently [Open Collective](https://opencollective.com/rubocop) is our
preferred funding platform).

**If you're working in a company that's making significant use of RuboCop we'd
appreciate it if you suggest to your company to become a RuboCop sponsor.**

You can support the development of RuboCop via
[GitHub Sponsors](https://github.com/sponsors/bbatsov),
[Patreon](https://www.patreon.com/bbatsov),
[PayPal](https://paypal.me/bbatsov),
[Open Collective](https://opencollective.com/rubocop)
and [Tidelift](https://tidelift.com/subscription/pkg/rubygems-rubocop?utm_source=rubygems-rubocop&utm_medium=referral&utm_campaign=readme)
.

> [!NOTE]
>
> If doing a sponsorship in the form of donation is problematic for your company
> from an accounting standpoint, we'd recommend the use of Tidelift, where you
> can get a support-like subscription instead.

### Open Collective for Individuals

Support us with a monthly donation and help us continue our activities. [[Become a backer](https://opencollective.com/rubocop#backer)]

<a href="https://opencollective.com/rubocop/individual/0/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/0/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/1/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/1/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/2/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/2/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/3/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/3/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/4/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/4/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/5/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/5/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/6/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/6/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/7/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/7/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/8/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/8/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/9/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/9/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/10/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/10/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/11/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/11/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/12/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/12/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/13/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/13/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/14/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/14/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/15/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/15/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/16/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/16/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/17/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/17/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/18/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/18/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/19/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/19/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/20/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/20/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/21/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/21/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/22/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/22/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/23/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/23/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/24/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/24/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/25/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/25/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/26/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/26/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/27/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/27/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/28/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/28/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/individual/29/website" target="_blank"><img src="https://opencollective.com/rubocop/individual/29/avatar.svg"></a>

### Open Collective for Organizations

Become a sponsor and get your logo on our README on GitHub with a link to your site. [[Become a sponsor](https://opencollective.com/rubocop#sponsor)]

<a href="https://opencollective.com/rubocop/organization/0/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/0/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/1/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/1/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/2/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/2/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/3/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/3/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/4/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/4/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/5/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/5/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/6/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/6/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/7/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/7/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/8/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/8/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/9/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/9/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/10/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/10/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/11/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/11/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/12/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/12/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/13/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/13/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/14/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/14/avatar.svg"></a>
<a href="https://opencollective.com/rubocop/organization/15/website" target="_blank"><img src="https://opencollective.com/rubocop/organization/15/avat
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
