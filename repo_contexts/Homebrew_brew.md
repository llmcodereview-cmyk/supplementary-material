# Technical System Context: Homebrew/brew

**Repository URL:** https://github.com/Homebrew/brew
**Primary Language:** Ruby
**Description:** 🍺 The missing package manager for macOS (or Linux)

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .claude/
  - settings.json
- .cursor/
  - hooks.json
- .devcontainer/
  - devcontainer.json
  - on-create-command.sh
- .dockerignore
- .editorconfig
- .github/
  - ISSUE_TEMPLATE.md
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actionlint-matcher.json
  - actionlint.yaml
  - codecov.yml
  - codeql/
  - dependabot.yml
  - release.yml
  - workflows/
  - zizmor.yml
- .gitignore
- .shellcheckrc
- .sublime/
  - homebrew.sublime-project
- .vale.ini
- .vscode/
  - extensions.json
  - launch.json
  - mcp.json
  - ruby-lsp-activate.sh
  - settings.json
- AGENTS.md
- CHANGELOG.md
- CLAUDE.md
- CODEOWNERS
- CONTRIBUTING.md
- Dockerfile
- LICENSE.txt
- Library/
  - .rubocop.yml
  - Homebrew/
  - README.md
- README.md
- bin/
  - brew
- completions/
  - README.md
  - bash/
  - fish/
  - internal_commands_list.txt
  - zsh/
- docs/
  - .mdl_ruleset.rb
  - .mdl_style.rb
  - .mdlrc
  - .rubocop.yml
  - .ruby-version
  - AGENTS.md
  - Acceptable-Casks.md
  - Acceptable-Formulae.md
  - Adding-Software-to-Homebrew.md
  - Analytics.md
  - Autobump.md
  - Bottles.md
  - Brew-Bundle-and-Brewfile.md
  - Brew-Livecheck.md
  - BrewTestBot-For-Maintainers.md
  - BrewTestBot.md
  - Brewfile
  - Building-Against-Non-Homebrew-Dependencies.md
  - C++-Standard-Libraries.md
  - CNAME
  - Cask-Cookbook.md
  - Checksum_Deprecation.md
  - Command-Not-Found.md
  - Common-Issues-for-Core-Contributors.md
  - Common-Issues.md
  - Creating-a-Homebrew-Issue.md
  - Custom-GCC-and-cross-compilers.md
  - Deprecating-Disabling-and-Removing.md
  - Expense-and-Reimbursement-Policy.md
  - External-Commands.md
  - FAQ.md
  - Formula-Cookbook.md
  - Gemfile
  - Gemfile.lock
  - Gems,-Eggs-and-Perl-Modules.md
  - Homebrew-Governance-Archives.md
  - Homebrew-Governance.md
  - Homebrew-Leadership-Responsibilities.md
  - Homebrew-and-Java.md
  - Homebrew-and-Python.md
  - Homebrew-brew-Maintainer-Guide.md
  - Homebrew-homebrew-cask-Maintainer-Guide.md
  - Homebrew-homebrew-core-Maintainer-Guide.md
  - Homebrew-on-Linux.md
  - How-To-Open-a-Homebrew-Pull-Request.md
  - How-To-Organise-the-AGM.md
  - How-to-Build-Software-Outside-Homebrew-with-Homebrew-keg-only-Dependencies.md
  - How-to-Create-and-Maintain-a-Tap.md
  - Installation.md
  - Interesting-Taps-and-Forks.md
  - Kickstarter-Supporters.md
  - License-Guidelines.md
  - Linux-CI.md
  - MCP-Server.md
  - Maintainer-Guidelines.md
  - Maintainer-Stipends-and-Grants.md
  - Maintainers-Avoiding-Burnout.md
  - Manpage.md
  - Migrating-A-Formula-To-A-Tap.md
  - New-Maintainer-Checklist.md
  - Node-for-Formula-Authors.md
  - Prose-Style-Guidelines.md
  - Python-for-Formula-Authors.md
  - Querying-Brew.md
  - README.md
  - Rakefile
  - Releases.md
  - Rename-A-Formula.md
  - Reproducible-Builds.md
  - Shell-Completion.md
  - Support-Tiers.md
  - Taps.md
  - Tips-and-Tricks.md
  - Troubleshooting.md
  - Typechecking.md
  - Updating-Software-in-Homebrew.md
  - Versions.md
  - Working-with-Homebrew-as-an-Upstream-Project.md
  - Xcode.md
  - _config.yml
  - assets/
  - bin/
  - docs_rubocop_style.yml
  - governance/
  - index.md
  - robots.txt
  - vale-styles/
- manpages/
  - README.md
  - brew.1
- package/
  - Distribution.xml
  - resources/
  - scripts/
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
# Contributing to Homebrew

First time contributing to Homebrew? Read our [Code of Conduct](https://github.com/Homebrew/.github/blob/HEAD/CODE_OF_CONDUCT.md#code-of-conduct) and review [How to Open a Homebrew Pull Request](https://docs.brew.sh/How-To-Open-a-Homebrew-Pull-Request).

### Discuss, ask questions about or disagree with changes in Homebrew

* [Homebrew/discussions](https://github.com/orgs/Homebrew/discussions) is the place for community discussions around Homebrew.
* Our issues and pull requests are for maintainers and contributors to discuss work to be done, not users or contributors asking questions about Homebrew usage or disagreeing with changes already made.

### Report a bug

* Run `brew update` (twice).
* Run and read `brew doctor`.
* Read the [Troubleshooting checklist](https://docs.brew.sh/Troubleshooting).
* Ideally, open a pull request to fix it, describing both your problem and your proposed solution.
* If not, open an issue on the formula's repository or on Homebrew/brew if it's not a formula-specific issue, but do not open both an issue and a pull request.

### Propose a feature

* Ideally, open a pull request to implement it, describing both the problem it solves for you and your proposed solution.
* If not, open an issue with a detailed description of your proposed feature, the motivation for it and alternatives considered.
* Please note we may close this issue or ask you to create a pull request if this is not something we see as sufficiently high priority.
* Any pull request claiming performance improvements (e.g. "this is faster") must include [Hyperfine](https://github.com/sharkdp/hyperfine) benchmark results demonstrating the improvement.

### "Artificial Intelligence"/Large Language Model (AI/LLM) usage

We allow you to create issues and pull requests with AI/LLM with the following requirements:

* You must disclose in the initial issue or pull request that you used AI/LLM and what tool/model/etc. you used.
* You must review all AI/LLM generated code, prose, etc. content before you ask anyone in Homebrew to review it for you.
* You must be able to address all pull request review comments, manually if the AI/LLM cannot do so for you.
* Unless you are a maintainer, you may only have one AI-assisted/generated pull request open at a time.
* If you reach the point where you feel unwilling or unable to do the above, please close your issue or pull request.

Thanks!

```

### Source: `README.md`
```markdown
# Homebrew

[![GitHub release](https://img.shields.io/github/release/Homebrew/brew.svg)](https://github.com/Homebrew/brew/releases)
[![License](https://img.shields.io/github/license/Homebrew/brew)](https://github.com/Homebrew/brew/blob/HEAD/LICENSE.txt)

Features, usage and installation instructions are [summarised on the homepage](https://brew.sh). Terminology (e.g. the difference between a Cellar, Tap, Cask and so forth) is [explained here](https://docs.brew.sh/Formula-Cookbook#homebrew-terminology).

## What Packages Are Available?

1. Type `brew formulae` for a list.
2. Or visit [formulae.brew.sh](https://formulae.brew.sh) to browse packages online.

## More Documentation

`brew help`, `man brew` or check [our documentation](https://docs.brew.sh/).

## Troubleshooting

First, please run `brew update` and `brew doctor`.

Second, read the [Troubleshooting Checklist](https://docs.brew.sh/Troubleshooting).

**If you don't read these it will take us far longer to help you with your problem.**

## Donations

Homebrew is a non-profit project run entirely by unpaid volunteers. We need your funds to pay for software, hardware and hosting around continuous integration and future improvements to the project. Every donation will be spent on making Homebrew better for our users.

Please consider a regular donation through [GitHub Sponsors](https://github.com/sponsors/Homebrew), [Open Collective](https://opencollective.com/homebrew) or [Patreon](https://www.patreon.com/homebrew). Homebrew is fiscally hosted by the [Open Source Collective](https://opencollective.com/opensource).

For questions about donations, including corporate giving, please email the Homebrew PLC at [plc@brew.sh](mailto:plc@brew.sh).

## Community

- [Homebrew/discussions (forum)](https://github.com/orgs/Homebrew/discussions)
- [@homebrew@fosstodon.org (Mastodon)](https://fosstodon.org/@homebrew)
- [@brew.sh (Bluesky)](https://bsky.app/profile/brew.sh)
- [@MacHomebrew (𝕏 (formerly known as Twitter))](https://x.com/MacHomebrew)

## Contributing

We'd love you to contribute to Homebrew. First, please read our [Contribution Guide](CONTRIBUTING.md) and [Code of Conduct](https://github.com/Homebrew/.github/blob/HEAD/CODE_OF_CONDUCT.md#code-of-conduct).

We explicitly welcome contributions from people who have never contributed to open-source before: we were all beginners once! We can help build on a partially working pull request with the aim of getting it merged. We are also actively seeking to diversify our contributors and especially welcome contributions from women from all backgrounds and people of colour.

A good starting point for contributing is to first [tap `homebrew/core`](https://docs.brew.sh/FAQ#can-i-edit-formulae-myself), then run `brew audit --strict` with some of the packages you use (e.g. `brew audit --strict wget` if you use `wget`) and read through the warnings. Try to fix them until `brew audit --strict` shows no results and [submit a pull request](https://docs.brew.sh/How-To-Open-a-Homebrew-Pull-Request). If no formulae you use have warnings you can run `brew audit --strict` without arguments to have it run on all packages and pick one.

Alternatively, for something more substantial, check out one of the issues labelled `help wanted` in [Homebrew/brew](https://github.com/homebrew/brew/issues?q=is%3Aopen+is%3Aissue+label%3A%22help+wanted%22) or [Homebrew/homebrew-core](https://github.com/homebrew/homebrew-core/issues?q=is%3Aopen+is%3Aissue+label%3A%22help+wanted%22).

Good luck!

## Security

Please report security issues by filling in [the security advisory form](https://github.com/homebrew/brew/security/advisories/new).

## Who We Are

Homebrew's [Project Leader](https://docs.brew.sh/Homebrew-Governance#project-leader) is [Mike McQuaid](https://github.com/MikeMcQuaid).

Homebrew's [Lead Maintainers](https://docs.brew.sh/Homebrew-Governance#lead-maintainer) are [Bevan Kay](https://github.com/bevanjkay), [Bo Anderson](https://github.com/Bo98), [Branch Vincent](https://github.com/branchv), [Carlo Cabrera](https://github.com/carlocab), [Dustin Rodrigues](https://github.com/dtrodrigues), [FX Coudert](https://github.com/fxcoudert), [Issy Long](https://github.com/issyl0), [Justin Krehel](https://github.com/krehel), [Michael Cho](https://github.com/cho-m), [Michka Popoff](https://github.com/iMichka), [Mike McQuaid](https://github.com/MikeMcQuaid), [Nanda H Krishna](https://github.com/nandahkrishna), [Patrick Linnane](https://github.com/p-linnane), [Rui Chen](https://github.com/chenrui333), [Ruoyu Zhong](https://github.com/ZhongRuoyu), [Sam Ford](https://github.com/samford), [Sean Molenaar](https://github.com/SMillerDev) and [Thierry Moisan](https://github.com/Moisan).

Homebrew's other Maintainers are [Anton Melnikov](https://github.com/botantony), [Caleb Xu](https://github.com/alebcay), [Daeho Ro](https://github.com/daeho-ro), [Douglas Eichelberger](https://github.com/dduugg), [Eric Knibbe](https://github.com/EricFromCanada), [Klaus Hipp](https://github.com/khipp), [Markus Reiter](https://github.com/reitermarkus), [Rylan Polster](https://github.com/Rylan12), [Štefan Baebler](https://github.com/stefanb) and [William Woodruff](https://github.com/woodruffw).

Former Maintainers with significant contributions include [Alexander Bayandin](https://github.com/bayandin), [Miccal Matthews](https://github.com/miccal), [Misty De Méo](https://github.com/mistydemeo), [Shaun Jackman](https://github.com/sjackman), [Vítor Galvão](https://github.com/vitorgalvao), [Claudia Pellegrino](https://github.com/claui), [Seeker](https://github.com/SeekingMeaning), [Jan Viljanen](https://github.com/javian), [JCount](https://github.com/jcount), [commitay](https://github.com/commitay), [Dominyk Tiller](https://github.com/DomT4), [Tim Smith](https://github.com/tdsmith), [Baptiste Fontaine](https://github.com/bfontaine), [Xu Cheng](https://github.com/xu-cheng), [Martin Afanasjew](https://github.com/UniqMartin), [Brett Koonce](https://github.com/asparagui), [Charlie Sharpsteen](https://github.com/Sharpie), [Jack Nagel](https://github.com/jacknagel), [Adam Vandenberg](https://github.com/adamv), [Andrew Janke](https://github.com/apjanke), [Alex Dunn](https://github.com/dunn), [neutric](https://github.com/neutric), [Tomasz Pajor](https://github.com/nijikon), [Uladzislau Shablinski](https://github.com/vladshablinsky), [Alyssa Ross](https://github.com/alyssais), [ilovezfs](https://github.com/ilovezfs), [Chongyu Zhu](https://github.com/lembacon) and Homebrew's creator: [Max Howell](https://github.com/mxcl).

## License

Code is under the [BSD 2-clause "Simplified" License](LICENSE.txt).
Documentation is under the [Creative Commons Attribution license](https://creativecommons.org/licenses/by/4.0/).

## Sponsors

Our macOS continuous integration infrastructure is hosted by [MacStadium's Orka](https://www.macstadium.com/customers/homebrew).

[![Powered by MacStadium](https://cloud.githubusercontent.com/assets/125011/22776032/097557ac-eea6-11e6-8ba8-eff22dfd58f1.png)](https://www.macstadium.com)

Secure password storage and syncing is provided by [1Password for Teams](https://1password.com/teams/).

[<img src="https://i.1password.com/akb/featured/1password-icon.svg" alt="1Password" height="64">](https://1password.com)

<https://brew.sh>'s DNS is [resolving with DNSimple](https://dnsimple.com/resolving/homebrew).

[![DNSimple](https://cdn.dnsimple.com/assets/resolving-with-us/logo-light.png)](https://dnsimple.com/resolving/homebrew#gh-light-mode-only)
[![DNSimple](https://cdn.dnsimple.com/assets/resolving-with-us/logo-dark.png)](https://dnsimple.com/resolving/homebrew#gh-dark-mode-only)

Homebrew is generously supported by [GitHub](https://github.com/github), [Joshua Baer](https://github.com/joshuabaer), [Custom Ink](https://github.com/customink), [Randy Reddig](https://github.com/ydnar), [Codecademy](https://github.com/Codecademy), [SAP](https://github.com/SAP), [b.well](https://github.com/icanbwell), [awppatel](https://github.com/awppatel), [EbbetG](https://github.com/EbbetG), [Workbrew](https://github.com/Workbrew) and many other users and organisations via [GitHub Sponsors](https://github.com/sponsors/Homebrew).

[![GitHub](https://github.com/github.png?size=64)](https://github.com/github)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
