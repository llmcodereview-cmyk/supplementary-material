# Technical System Context: PowerShell/PowerShell

**Repository URL:** https://github.com/PowerShell/PowerShell
**Primary Language:** C#
**Description:** PowerShell for every system!

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .config/
  - suppress.json
  - tsaoptions.json
- .devcontainer/
  - Dockerfile
  - devcontainer.json
- .editorconfig
- .gitattributes
- .github/
  - CODEOWNERS
  - CONTRIBUTING.md
  - ISSUE_TEMPLATE/
  - Images/
  - PULL_REQUEST_TEMPLATE.md
  - SECURITY.md
  - SUPPORT.md
  - action-filters.yml
  - actions/
  - agents/
  - chatmodes/
  - dependabot.yml
  - instructions/
  - issue_label_bot.yaml
  - policies/
  - prompts/
  - prquantifier.yaml
  - skills/
  - workflows/
- .gitignore
- .globalconfig
- .mailmap
- .markdownlint.json
- .markdownlintignore
- .pipelines/
  - EV2Specs/
  - MSIXBundle-vPack-Official.yml
  - NonOfficial/
  - PowerShell-Coordinated_Packages-Official.yml
  - PowerShell-Packages-Official.yml
  - PowerShell-Release-Official-Azure.yml
  - PowerShell-Release-Official.yml
  - PowerShell-vPack-Official.yml
  - apiscan-gen-notice.yml
  - store/
  - templates/
- .prettierrc
- .spelling
- .vscode/
  - extensions.json
  - launch.json
  - settings.json
  - tasks.json
- .vsts-ci/
  - install-ps.yml
  - linux-daily.yml
  - linux-internal.yml
  - linux.yml
  - linux/
  - mac.yml
  - misc-analysis/
  - psresourceget-acr.yml
  - sshremoting-tests.yml
  - templates/
  - windows-arm64.yml
  - windows.yml
  - windows/
- ADOPTERS.md
- Analyzers.props
- CHANGELOG.md
- CHANGELOG/
  - 6.0.md
  - 6.1.md
  - 6.2.md
  - 7.0.md
  - 7.1.md
  - 7.2.md
  - 7.3.md
  - 7.4.md
  - 7.5.md
  - 7.6.md
  - README.md
  - preview.md
  - v7.7/
- CODE_OF_CONDUCT.md
- DotnetRuntimeMetadata.json
- LICENSE.txt
- PowerShell.Common.props
- PowerShell.sln
- README.md
- Settings.StyleCop
- ThirdPartyNotices.txt
- assets/
  - AppxManifest.xml
  - Avatar.svg
  - Chibi_Avatar.png
  - Chibi_Avatar.svg
  - GroupPolicy/
  - Powershell-preview.icns
  - Powershell.icns
  - Powershell_256.png
  - Powershell_64.png
  - Powershell_av_colors.ico
  - Powershell_avatar.ico
  - Powershell_black.ico
  - Powershell_black_64.png
  - README.md
  - Square150x150Logo-Preview.png
  - Square150x150Logo.png
  - Square44x44Logo-Preview.png
  - Square44x44Logo.png
  - Square44x44Logo.targetsize-48-Preview.png
  - Square44x44Logo.targetsize-48.png
  - Square44x44Logo.targetsize-48_altform-unplated-Preview.png
  - Square44x44Logo.targetsize-48_altform-unplated.png
  - StoreLogo-Preview.png
  - StoreLogo.png
  - additionalAttributions.txt
  - av_colors_128.svg
  - avatar_128.svg
  - default.help.txt
  - macDialog.png
  - macos-entitlements.plist
  - manpage/
  - powershell_128.svg
  - ps_black_128.svg
  - ps_black_32x32.ico
  - ps_black_64.svg
  - ps_fluent_design_384.svg
  - pwsh.manifest
- build.psm1
- codecov.yml
- docker/
  - InstallTarballPackage.sh
  - README.md
- docs/
  - DOCSMIGRATION.md
  - FAQ.md
  - building/
  - cmdlet-example/
  - community/
  - debugging/
  - dev-process/
  - git/
  - host-powershell/
  - maintainers/
  - testing-guidelines/
- dsc/
  - pwsh.profile.dsc.resource.json
  - pwsh.profile.resource.ps1
- es-metadata.yml
- experimental-feature-linux.json
- experimental-feature-windows.json
- global.json
- nuget.config
- src/
  - GlobalTools/
  - Microsoft.Management.Infrastructure.CimCmdlets/
  - Microsoft.Management.UI.Internal/
  - Microsoft.PowerShell.Commands.Diagnostics/
  - Microsoft.PowerShell.Commands.Management/
  - Microsoft.PowerShell.Commands.Utility/
  - Microsoft.PowerShell.ConsoleHost/
  - Microsoft.PowerShell.CoreCLR.Eventing/
  - Microsoft.PowerShell.GlobalTool.Shim/
  - Microsoft.PowerShell.LocalAccounts/
  - Microsoft.PowerShell.SDK/
  - Microsoft.PowerShell.Security/
  - Microsoft.WSMan.Management/
  - Microsoft.WSMan.Runtime/
  - Modules/
  - PowerShell.Core.Instrumentation/
  - ResGen/
  - Schemas/
  - System.Management.Automation/
  - TypeCatalogGen/
  - libpsl-native/
  - powershell-native/
  - powershell-unix/
  - powershell-win-core/
  - powershell/
  - signing/
- stylecop.json
- test/
  - README.md
  - SSHRemoting/
  - Test.Common.props
  - fuzzing/
  - hosting/
  - infrastructure/
  - nanoserver/
  - packaging/
  - perf/
  - powershell/
  - releaseTools/
  - shebang/
  - tools/
  - xUnit/
- tools/
  - .gitignore
  - AttackSurfaceAnalyzer/
  - ComponentGovernance/
  - ResxGen/
  - Sign-Package.ps1
  - UpdateDotnetRuntime.ps1
  - WindowsCI.psm1
  - Xml/
  - buildCommon/
  - cgmanifest/
  - ci.psm1
  - clearlyDefined/
  - credScan/
  - debug.sh
  - download.sh
  - failingTests/
  - findMissingNotices.ps1
  - findMissingNotices.targets.json
  - generate-icns.sh
  - guardian/
  - install-powershell.ps1
  - install-powershell.ps1-README.md
  - install-powershell.sh
  - install-powershell.sh-README.md
  - installpsh-amazonlinux.sh
  - installpsh-debian.sh
  - installpsh-gentoo.sh
  - installpsh-mariner.sh
  - installpsh-osx.sh
  - installpsh-redhat.sh
  - installpsh-suse.sh
  - metadata.json
  - packages.microsoft.com/
  - packaging/
  - performance/
  - releaseBuild/
  - releaseTools.psm1
  - super-linter/
  - terms/
  - windows/
  - wix/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
# ![logo][] PowerShell

Welcome to the PowerShell GitHub Community!
[PowerShell](https://learn.microsoft.com/powershell/scripting/overview) is a cross-platform (Windows, Linux, and macOS) automation and configuration tool/framework that works well with your existing tools and is optimized
for dealing with structured data (e.g. JSON, CSV, XML, etc.), REST APIs, and object models.
It includes a command-line shell, an associated scripting language, and a framework for processing cmdlets.

[logo]: assets/ps_black_64.svg?sanitize=true

## Windows PowerShell vs. PowerShell 7+

Although this repository started as a fork of the Windows PowerShell codebase, changes made in this repository are not ported back to Windows PowerShell 5.1.
This also means that [issues tracked here][issues] are only for PowerShell 7.x and higher.
Windows PowerShell specific issues should be reported with the [Feedback Hub app][feedback-hub], by choosing "Apps > PowerShell" in the category.

[issues]: https://github.com/PowerShell/PowerShell/issues
[feedback-hub]: https://support.microsoft.com/windows/send-feedback-to-microsoft-with-the-feedback-hub-app-f59187f8-8739-22d6-ba93-f66612949332

## New to PowerShell?

If you are new to PowerShell and want to learn more, we recommend reviewing the [getting started][] documentation.

[getting started]: https://learn.microsoft.com/powershell/scripting/learn/more-powershell-learning

## Get PowerShell

PowerShell is supported on Windows, macOS, and a variety of Linux platforms. For
more information, see [Installing PowerShell](https://learn.microsoft.com/powershell/scripting/install/installing-powershell).

## Upgrading PowerShell

For best results when upgrading, you should use the same install method you used when you first
installed PowerShell. The update method is different for each platform and install method.

## Community Dashboard

[Dashboard](https://aka.ms/PSPublicDashboard) with visualizations for community contributions and project status using PowerShell, Azure, and PowerBI.

For more information on how and why we built this dashboard, check out this [blog post](https://devblogs.microsoft.com/powershell/powershell-open-source-community-dashboard/).

## Discussions

[GitHub Discussions](https://docs.github.com/discussions/quickstart) is a feature to enable free and open discussions within the community
for topics that are not related to code, unlike issues.

This is an experiment we are trying in our repositories, to see if it helps move discussions out of issues so that issues remain actionable by the team or members of the community.
There should be no expectation that PowerShell team members are regular participants in these discussions.
Individual PowerShell team members may choose to participate in discussions, but the expectation is that community members help drive discussions so that team members
can focus on issues.

Create or join a [discussion](https://github.com/PowerShell/PowerShell/discussions).

## Chat

Want to chat with other members of the PowerShell community?

There are dozens of topic-specific channels on our community-driven PowerShell Virtual User Group, which you can join on:

* [Discord](https://discord.gg/PowerShell)
* [IRC](https://web.libera.chat/#powershell) on Libera.Chat
* [Slack](https://aka.ms/psslack)

## Developing and Contributing

Want to contribute to PowerShell? Please start with the [Contribution Guide][] to learn how to develop and contribute.

If you are developing .NET Core C# applications targeting PowerShell Core, [check out our FAQ][] to learn more about the PowerShell SDK NuGet package.

Also, make sure to check out our [PowerShell-RFC repository](https://github.com/powershell/powershell-rfc) for request-for-comments (RFC) documents to submit and give comments on proposed and future designs.

[Contribution Guide]: .github/CONTRIBUTING.md
[check out our FAQ]: docs/FAQ.md#where-do-i-get-the-powershell-core-sdk-package

## Building PowerShell

| Linux                    | Windows                    | macOS                   |
|--------------------------|----------------------------|------------------------|
| [Instructions][bd-linux] | [Instructions][bd-windows] | [Instructions][bd-macOS] |

If you have any problems building PowerShell, please start by consulting the developer [FAQ].

[bd-linux]: docs/building/linux.md
[bd-windows]: docs/building/windows-core.md
[bd-macOS]: docs/building/macos.md
[FAQ]: docs/FAQ.md

## Downloading the Source Code

You can clone the repository:

```sh
git clone https://github.com/PowerShell/PowerShell.git
```

For more information, see [working with the PowerShell repository](https://github.com/PowerShell/PowerShell/tree/master/docs/git).

## Support

For support, see the [Support Section][].

[Support Section]: https://github.com/PowerShell/PowerShell/tree/master/.github/SUPPORT.md

## Legal and Licensing

PowerShell is licensed under the [MIT license][].

[MIT license]: https://github.com/PowerShell/PowerShell/tree/master/LICENSE.txt

### Docker Containers

> [!Important]
> The PowerShell container images are now [maintained by the .NET team](https://github.com/PowerShell/Announcements/issues/75). The containers at `mcr.microsoft.com/powershell` are currently not maintained.

License: By requesting and using the Container OS Image for Windows containers, you acknowledge, understand, and consent to the Supplemental License Terms available on [Microsoft Artifact Registry][mcr].

[mcr]: https://mcr.microsoft.com/en-us/product/powershell/tags

### Telemetry

Please visit our [about_Telemetry](https://learn.microsoft.com/powershell/module/microsoft.powershell.core/about/about_telemetry)
topic to read details about telemetry gathered by PowerShell.

## Governance

The governance policy for the PowerShell project is described the [PowerShell Governance][gov] document.

[gov]: https://github.com/PowerShell/PowerShell/blob/master/docs/community/governance.md

## [Code of Conduct](CODE_OF_CONDUCT.md)

Please see our [Code of Conduct](CODE_OF_CONDUCT.md) before participating in this project.

## [Security Policy](.github/SECURITY.md)

For any security issues, please see our [Security Policy](.github/SECURITY.md).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
