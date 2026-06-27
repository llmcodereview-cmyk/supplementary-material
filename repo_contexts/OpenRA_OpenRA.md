# Technical System Context: OpenRA/OpenRA

**Repository URL:** https://github.com/OpenRA/OpenRA
**Primary Language:** C#
**Description:** Open Source real-time strategy game engine for early Westwood games such as Command & Conquer: Red Alert written in C# using SDL and OpenGL. Runs on Windows, Linux, *BSD and Mac OS X.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - workflows/
- .gitignore
- .kateproject
- .vscode/
  - extensions.json
  - launch.json
  - tasks.json
- AUTHORS
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- COPYING
- Directory.Build.props
- INSTALL.md
- Makefile
- OpenRA.Game/
  - Activities/
  - Actor.cs
  - CPos.cs
  - CVec.cs
  - CryptoUtil.cs
  - DefaultPlayer.cs
  - DescAttribute.cs
  - Effects/
  - ExternalMods.cs
  - Exts.cs
  - FieldLoader.cs
  - FieldSaver.cs
  - FileFormats/
  - FileSystem/
  - FluentBundle.cs
  - FluentExts.cs
  - FluentProvider.cs
  - Fonts.cs
  - Game.cs
  - GameInformation.cs
  - GameRules/
  - GameSpeed.cs
  - Graphics/
  - HotkeyDefinition.cs
  - HotkeyManager.cs
  - HttpExtension.cs
  - IUtilityCommand.cs
  - Input/
  - InstalledMods.cs
  - LocalPlayerProfile.cs
  - MPos.cs
  - Manifest.cs
  - Map/
  - MiniYaml.cs
  - ModData.cs
  - Network/
  - ObjectCreator.cs
  - OpenRA.Game.csproj
  - Orders/
  - Platform.cs
  - Player.cs
  - PlayerDatabase.cs
  - PlayerProfile.cs
  - Primitives/
  - Renderer.cs
  - Scripting/
  - SelectableExts.cs
  - Server/
  - Settings.cs
  - Sound/
  - StreamExts.cs
  - Support/
  - Sync.cs
  - TextNotification.cs
  - TextNotificationsManager.cs
  - TraitDictionary.cs
  - Traits/
  - UtilityCommands/
  - VoiceExts.cs
  - WAngle.cs
  - WDist.cs
  - WPos.cs
  - WRot.cs
  - WVec.cs
  - Widgets/
  - World.cs
  - WorldUtils.cs
  - WorldViewportSizes.cs
- OpenRA.Launcher/
  - App.config
  - OpenRA.Launcher.csproj
  - Program.cs
  - Properties/
- OpenRA.Mods.Cnc/
  - Activities/
  - AudioLoaders/
  - CncLoadScreen.cs
  - Effects/
  - FileFormats/
  - FileSystem/
  - Graphics/
  - Installer/
  - OpenRA.Mods.Cnc.csproj
  - Projectiles/
  - Scripting/
  - SpriteLoaders/
  - Traits/
  - TraitsInterfaces.cs
  - Util.cs
  - UtilityCommands/
  - VideoLoaders/
  - Widgets/
- OpenRA.Mods.Common/
  - AIUtils.cs
  - Activities/
  - ActorExts.cs
  - ActorIndex.cs
  - ActorInitializer.cs
  - AssetBrowser.cs
  - AudioLoaders/
  - Commands/
  - DiscordService.cs
  - EditorBrushes/
  - Effects/
  - FileFormats/
  - FileSystem/
  - Graphics/
  - HitShapes/
  - Installer/
  - ItchIntegration.cs
  - Lint/
  - LoadScreens/
  - MapGenerator/
  - ModContent.cs
  - ModCredits.cs
  - OpenRA.Mods.Common.csproj
  - Orders/
  - Pathfinder/
  - PlayerExtensions.cs
  - Projectiles/
  - Scripting/
  - ServerTraits/
  - ShroudExts.cs
  - SpriteLoaders/
  - TargetExtensions.cs
  - Terrain/
  - Traits/
  - TraitsInterfaces.cs
  - UpdateRules/
  - Util.cs
  - UtilityCommands/
  - Warheads/
  - WebServices.cs
  - Widgets/
  - WorldExtensions.cs
- OpenRA.Mods.D2k/
  - Activities/
  - Graphics/
  - OpenRA.Mods.D2k.csproj
  - PackageLoaders/
  - Projectiles/
  - SpriteLoaders/
  - Traits/
  - UtilityCommands/
  - Warheads/
  - Widgets/
- OpenRA.Platforms.Default/
  - DefaultPlatform.cs
  - DummySoundEngine.cs
  - FrameBuffer.cs
  - FreeTypeFont.cs
  - ITextureInternal.cs
  - MultiTapDetection.cs
  - OpenAlSoundEngine.cs
  - OpenGL.cs
  - OpenRA.Platforms.Default.csproj
  - OpenRA.Platforms.Default.dll.config
  - Sdl2GraphicsContext.cs
  - Sdl2HardwareCursor.cs
  - Sdl2Input.cs
  - Sdl2PlatformWindow.cs
  - Shader.cs
  - StaticIndexBuffer.cs
  - Texture.cs
  - ThreadAffine.cs
  - ThreadedGraphicsContext.cs
  - VertexBuffer.cs
- OpenRA.Server/
  - OpenRA.Server.csproj
  - Program.cs
- OpenRA.Test/
  - App.config
  - OpenRA.Game/
  - OpenRA.Mods.Common/
  - OpenRA.Test.csproj
- OpenRA.Utility/
  - OpenRA.Utility.csproj
  - Program.cs
  - Properties/
- OpenRA.WindowsLauncher/
  - App.config
  - OpenRA.WindowsLauncher.csproj
  - Program.cs
- OpenRA.sln
- README.md
- VERSION
- configure-system-libraries.sh
- fetch-geoip.sh
- global mix database.dat
- glsl/
  - combined.frag
  - combined.vert
  - model.frag
  - model.vert
  - postprocess.vert
  - postprocess_chronoshift.frag
  - postprocess_flash.frag
  - postprocess_menufade.frag
  - postprocess_textured.vert
  - postprocess_textured_sonic.frag
  - postprocess_textured_vortex.frag
  - postprocess_tint.frag
- launch-dedicated.cmd
- launch-dedicated.sh
- launch-game.cmd
- launch-game.sh
- make.cmd
- make.ps1
- mods/
  - all/
  - cnc-content/
  - cnc/
  - common-content/
  - common/
  - d2k-content/
  - d2k/
  - ra-content/
  - ra/
  - ts-content/
  - ts/
- omnisharp.json
- packaging/
  - .itch.toml
  - artwork/
  - format-docs.py
  - functions.sh
  - linux/
  - macos/
  - package-all.sh
  - source/
  - windows/
- utility.cmd
- utility.sh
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
# OpenRA Contributing Guidelines

## Participating
Help us keep OpenRA open and inclusive. Please read and follow our [Code of Conduct](https://github.com/OpenRA/OpenRA/blob/bleed/CODE_OF_CONDUCT.md).

## Bug reports

* Have you read the [FAQ](https://github.com/OpenRA/OpenRA/wiki/FAQ)?
* Add the appropriate log files on crashes.
* Mention the version you have tested against.
* Please be specific on how to reproduce the problem.
* Do not submit duplicate issues. Search first.
* Avoid including multiple requests/bugs into a single issue.

## Patches

* [Coding standard](https://github.com/OpenRA/OpenRA/wiki/Coding-Standard)
* [Branches and Releases](https://github.com/OpenRA/OpenRA/wiki/Branches-and-Releases)
* [Licensing](https://www.gnu.org/licenses/quick-guide-gplv3.html)

Please `git rebase` to the latest revision of the bleed branch.

Don't forget to add yourself to [AUTHORS](https://github.com/OpenRA/OpenRA/blob/bleed/AUTHORS).

Please propose a [CHANGELOG](https://github.com/OpenRA/OpenRA/wiki/CHANGELOG) entry in the pull-request comments.

While your pull-request is in review it will be helpful if you join [Discord](https://discord.openra.net) or [IRC](ircs://irc.libera.chat:6697/openra) to discuss the changes.

See also the in-depth guide on [contributing](https://github.com/OpenRA/OpenRA/wiki/Contributing) to the OpenRA project.

```

### Source: `README.md`
```markdown
# OpenRA

A Libre/Free Real Time Strategy game engine supporting early Westwood classics.

* Website: [https://www.openra.net](https://www.openra.net)
* Chat: [#openra on Libera](ircs://irc.libera.chat:6697/openra) ([web](https://web.libera.chat/#openra)) or [Discord](https://discord.openra.net) ![Discord Badge](https://discordapp.com/api/guilds/153649279762694144/widget.png)
* Repository: [https://github.com/OpenRA/OpenRA](https://github.com/OpenRA/OpenRA) ![Continuous Integration](https://github.com/OpenRA/OpenRA/workflows/Continuous%20Integration/badge.svg)

Please read the [FAQ](https://github.com/OpenRA/OpenRA/wiki/FAQ) in our [Wiki](https://github.com/OpenRA/OpenRA/wiki) and report problems at [https://github.com/OpenRA/OpenRA/issues](https://github.com/OpenRA/OpenRA/issues).

Join the [Forum](https://forum.openra.net/) for discussion.

## Play

Distributed mods include a reimagining of

* Command & Conquer: Red Alert
* Command & Conquer: Tiberian Dawn
* Dune 2000

EA has not endorsed and does not support this product.

Check our [Playing the Game](https://github.com/OpenRA/OpenRA/wiki/Playing-the-game) Guide to win multiplayer matches.

## Contribute

* Please read [INSTALL.md](https://github.com/OpenRA/OpenRA/blob/bleed/INSTALL.md) and [Compiling](https://github.com/OpenRA/OpenRA/wiki/Compiling) on how to set up an OpenRA development environment.
* See [Hacking](https://github.com/OpenRA/OpenRA/wiki/Hacking) for a (now very outdated) overview of the engine.
* Read and follow our [Code of Conduct](https://github.com/OpenRA/OpenRA/blob/bleed/CODE_OF_CONDUCT.md).
* To get your patches merged, please adhere to the [Contributing](https://github.com/OpenRA/OpenRA/blob/bleed/CONTRIBUTING.md) guidelines.

## Mapping

* We offer a [Mapping](https://github.com/OpenRA/OpenRA/wiki/Mapping) Tutorial as you can change gameplay drastically with custom rules.
* For scripted mission have a look at the [Lua API](https://docs.openra.net/en/release/lua/).
* If you want to share your maps with the community, upload them at the [OpenRA Resource Center](https://resource.openra.net).

## Modding

* Download a copy of the [OpenRA Mod SDK](https://github.com/OpenRA/OpenRAModSDK) to start your own mod.
* Check the [Modding Guide](https://github.com/OpenRA/OpenRA/wiki/Modding-Guide) to create your own classic RTS.
* There exists an auto-generated [Trait documentation](https://docs.openra.net/en/latest/release/traits/) to get started with yaml files.
* Some hints on how to create new OpenRA compatible [Pixelart](https://github.com/OpenRA/OpenRA/wiki/Pixelart).
* Upload total conversions at [our Mod DB profile](https://www.moddb.com/games/openra/mods).

## Support

* Sponsor a [mirror server](https://github.com/OpenRA/OpenRAWebsiteV3/tree/master/packages) if you have some bandwidth to spare.
* You can immediately set up a [Dedicated](https://github.com/OpenRA/OpenRA/wiki/Dedicated-Server) Game Server.

## License
Copyright (c) OpenRA Developers and Contributors
This file is part of OpenRA, which is free software. It is made
available to you under the terms of the GNU General Public License
as published by the Free Software Foundation, either version 3 of
the License, or (at your option) any later version. For more
information, see [COPYING](https://github.com/OpenRA/OpenRA/blob/bleed/COPYING).

# Sponsors
Free code signing on Windows provided by [SignPath.io](https://about.signpath.io/), certificate by [SignPath Foundation](https://signpath.org/).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
