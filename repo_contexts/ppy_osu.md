# Technical System Context: ppy/osu

**Repository URL:** https://github.com/ppy/osu
**Primary Language:** C#
**Description:** rhythm is just a *click* away!

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .config/
  - dotnet-tools.json
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - dependabot.yml
  - workflows/
- .gitignore
- .idea/
  - .gitignore
  - .idea.osu.Android/
  - .idea.osu.Desktop/
  - .idea.osu.iOS/
  - .idea.osu/
- .run/
  - Dual client test.run.xml
  - osu! (Second Client).run.xml
- .vscode/
  - extensions.json
  - launch.json
  - tasks.json
- CONTRIBUTING.md
- CodeAnalysis/
  - BannedSymbols.txt
  - osu.globalconfig
- Directory.Build.props
- FodyWeavers.xml
- InspectCode.ps1
- InspectCode.sh
- LICENCE
- README.md
- Templates/
  - Directory.Build.props
  - README.md
  - Rulesets/
  - osu.Game.Templates.csproj
- UseLocalFramework.ps1
- UseLocalFramework.sh
- UseLocalResources.ps1
- UseLocalResources.sh
- app.manifest
- assets/
  - lazer-nuget.png
  - lazer.png
- global.json
- osu.Android.props
- osu.Android.slnf
- osu.Android/
  - AndroidImportTask.cs
  - AndroidManifest.xml
  - OsuGameActivity.cs
  - OsuGameAndroid.cs
  - Properties/
  - Resources/
  - osu.Android.csproj
- osu.Desktop.slnf
- osu.Desktop/
  - DiscordRichPresence.cs
  - IPC/
  - LegacyIpc/
  - MacOS/
  - NVAPI.cs
  - OsuGameDesktop.cs
  - Performance/
  - Program.cs
  - Properties/
  - SDL2BatteryInfo.cs
  - SDL3BatteryInfo.cs
  - Security/
  - Updater/
  - Windows/
  - beatmap.ico
  - lazer.ico
  - osu.Desktop.csproj
  - osu.nuspec
- osu.Game.Benchmarks/
  - BenchmarkBeatmapParsing.cs
  - BenchmarkCarouselFilter.cs
  - BenchmarkDifficultyCalculation.cs
  - BenchmarkGeometryUtils.cs
  - BenchmarkHitObject.cs
  - BenchmarkMod.cs
  - BenchmarkRealmReads.cs
  - BenchmarkRuleset.cs
  - BenchmarkStringComparison.cs
  - BenchmarkTest.cs
  - BenchmarkUnstableRate.cs
  - Program.cs
  - Properties/
  - osu.Game.Benchmarks.csproj
- osu.Game.Rulesets.Catch.Tests.Android/
  - AndroidManifest.xml
  - MainActivity.cs
  - osu.Game.Rulesets.Catch.Tests.Android.csproj
- osu.Game.Rulesets.Catch.Tests.iOS/
  - AppDelegate.cs
  - Entitlements.plist
  - Info.plist
  - Program.cs
  - osu.Game.Rulesets.Catch.Tests.iOS.csproj
- osu.Game.Rulesets.Catch.Tests/
  - .vscode/
  - CatchBeatmapConversionTest.cs
  - CatchDifficultyCalculatorTest.cs
  - CatchHealthProcessorTest.cs
  - CatchLegacyModConversionTest.cs
  - CatchRateAdjustedDisplayDifficultyTest.cs
  - CatchSkinColourDecodingTest.cs
  - CatchSkinnableTestScene.cs
  - Editor/
  - JuiceStreamPathTest.cs
  - Mods/
  - Resources/
  - TestSceneAutoJuiceStream.cs
  - TestSceneBananaShower.cs
  - TestSceneCatchModHidden.cs
  - TestSceneCatchPlayer.cs
  - TestSceneCatchPlayerLegacySkin.cs
  - TestSceneCatchReplay.cs
  - TestSceneCatchReplayHandling.cs
  - TestSceneCatchStacker.cs
  - TestSceneCatchTouchInput.cs
  - TestSceneCatcher.cs
  - TestSceneCatcherArea.cs
  - TestSceneComboCounter.cs
  - TestSceneDrawableHitObjects.cs
  - TestSceneDrawableHitObjectsHidden.cs
  - TestSceneFruitObjects.cs
  - TestSceneFruitRandomness.cs
  - TestSceneFruitVisualChange.cs
  - TestSceneHyperDash.cs
  - TestSceneHyperDashColouring.cs
  - TestSceneJuiceStream.cs
  - TestSceneLegacyBeatmapSkin.cs
  - TestSceneOutOfBoundsObjects.cs
  - TestSceneReplayRecording.cs
  - TestSceneScoring.cs
  - osu.Game.Rulesets.Catch.Tests.csproj
- osu.Game.Rulesets.Catch/
  - Beatmaps/
  - CatchInputManager.cs
  - CatchRuleset.cs
  - CatchSkinComponentLookup.cs
  - CatchSkinComponents.cs
  - Difficulty/
  - Edit/
  - Judgements/
  - Mods/
  - Objects/
  - Properties/
  - Replays/
  - Scoring/
  - Skinning/
  - UI/
  - osu.Game.Rulesets.Catch.csproj
- osu.Game.Rulesets.Mania.Tests.Android/
  - AndroidManifest.xml
  - MainActivity.cs
  - osu.Game.Rulesets.Mania.Tests.Android.csproj
- osu.Game.Rulesets.Mania.Tests.iOS/
  - AppDelegate.cs
  - Entitlements.plist
  - Info.plist
  - Program.cs
  - osu.Game.Rulesets.Mania.Tests.iOS.csproj
- osu.Game.Rulesets.Mania.Tests/
  - .vscode/
  - Editor/
  - ManiaBeatmapConversionTest.cs
  - ManiaBeatmapSampleConversionTest.cs
  - ManiaDifficultyCalculatorTest.cs
  - ManiaFilterCriteriaTest.cs
  - ManiaHealthProcessorTest.cs
  - ManiaInputTestScene.cs
  - ManiaLegacyBeatmapEncoderTest.cs
  - ManiaLegacyModConversionTest.cs
  - ManiaLegacyReplayTest.cs
  - ManiaScoreProcessorTest.cs
  - ManiaSpecialColumnTest.cs
  - Mods/
  - Resources/
  - Skinning/
  - TestSceneAutoGeneration.cs
  - TestSceneColumn.cs
  - TestSceneDrawableManiaHitObject.cs
  - TestSceneHoldNoteInput.cs
  - TestSceneLegacyReplayPlayback.cs
  - TestSceneManiaHitObjectSamples.cs
  - TestSceneManiaPlayer.cs
  - TestSceneManiaPlayerLegacySkin.cs
  - TestSceneManiaTouchInput.cs
  - TestSceneMaximumScore.cs
  - TestSceneNotes.cs
  - TestSceneOutOfOrderHits.cs
  - TestScenePlayfieldCoveringContainer.cs
  - TestSceneReplayRecording.cs
  - TestSceneReplayRewinding.cs
  - TestSceneReplayStability.cs
  - TestSceneScoring.cs
  - TestSceneStage.cs
  - TestSceneTimingBasedNoteColouring.cs
  - osu.Game.Rulesets.Mania.Tests.csproj
- osu.Game.Rulesets.Mania/
  - Beatmaps/
  - Configuration/
  - Difficulty/
  - DualStageVariantGenerator.cs
  - Edit/
  - Judgements/
  - ManiaFilterCriteria.cs
  - ManiaInputManager.cs
  - ManiaMobileLayout.cs
  - ManiaRuleset.cs
  - ManiaSettingsSubsection.cs
  - ManiaSkinComponentLookup.cs
  - MathUtils/
  - Mods/
  - Objects/
  - Properties/
  - Replays/
  - Scoring/
  - SingleStageVariantGenerator.cs
  - Skinning/
  - UI/
  - VariantMappingGenerator.cs
  - osu.Game.Rulesets.Mania.csproj
- osu.Game.Rulesets.Osu.Tests.Android/
  - AndroidManifest.xml
  - MainActivity.cs
  - osu.Game.Rulesets.Osu.Tests.Android.csproj
- osu.Game.Rulesets.Osu.Tests.iOS/
  - AppDelegate.cs
  - Entitlements.plist
  - Info.plist
  - Program.cs
  - osu.Game.Rulesets.Osu.Tests.iOS.csproj
- osu.Game.Rulesets.Osu.Tests/
  - .vscode/
  - Editor/
  - LegacyMainCirclePieceTest.cs
  - Mods/
  - OsuBeatmapConversionTest.cs
  - OsuDifficultyCalculatorTest.cs
  - OsuHealthProcessorTest.cs
  - OsuHitObjectGenerationUtilsTest.cs
  - OsuLegacyModConversionTest.cs
  - OsuRateAdjustedDisplayDifficultyTest.cs
  - OsuSkinnableTestScene.cs
  - Resources/
  - SpinFramesGenerator.cs
  - SpinnerSpinHistoryTest.cs
  - StackingTest.cs
  - TestPlayfieldBorder.cs
  - TestSceneAccuracyHeatmap.cs
  - TestSceneAimErrorMeter.cs
  - TestSceneAutoGeneration.cs
  - TestSceneCursorParticles.cs
  - TestSceneCursorTrail.cs
  - TestSceneDrawableJudgement.cs
  - TestSceneDrawableJudgementSliderTicks.cs
  - TestSceneFollowPoints.cs
  - TestSceneGameplayCursor.cs
  - TestSceneGameplayCursorSizeChange.cs
  - TestSceneHitCircle.cs
  - TestSceneHitCircleApplication.cs
  - TestSceneHitCircleArea.cs
  - TestSceneHitCircleComboChange.cs
  - TestSceneHitCircleHidden.cs
  - TestSceneHitCircleKiai.cs
  - TestSceneHitCircleLateFade.cs
  - TestSceneHitCircleLongCombo.cs
  - TestSceneLegacyBeatmapSkin.cs
  - TestSceneLegacyHitPolicy.cs
  - TestSceneLegacyReplayPlayback.cs
  - TestSceneMissHitWindowJudgements.cs
  - TestSceneNoSpinnerStacking.cs
  - TestSceneOsuAnalysisContainer.cs
  - TestSceneOsuHitObjectSamples.cs
  - TestSceneOsuLegacyHealthProcessor.cs
  - TestSceneOsuPlayer.cs
  - TestSceneOsuTouchInput.cs
  - TestSceneReplayRecording.cs
  - TestSceneReplayStability.cs
  - TestSceneResume.cs
  - TestSceneResumeOverlay.cs
  - TestSceneScoring.cs
  - TestSceneShaking.cs
  - TestSceneSkinFallbacks.cs
  - TestSceneSlider.cs
  - TestSceneSliderApplication.cs
  - TestSceneSliderComboChange.cs
  - TestSceneSliderEarlyHitJudgement.cs
  - TestSceneSliderFollowCircleInput.cs
  - TestSceneSliderHidden.cs
  - TestSceneSliderInput.cs
  - TestSceneSliderLateHitJudgement.cs
  - TestSceneSliderSnaking.cs
  - TestSceneSmoke.cs
  - TestSceneSpinner.cs
  - TestSceneSpinnerApplication.cs
  - TestSceneSpinnerHidden.cs
  - TestSceneSpinnerInput.cs
  - TestSceneSpinnerJudgement.cs
  - TestSceneSpinnerRotation.cs
  - TestSceneStartTimeOrderedHitPolicy.cs
  - TestSceneTrianglesSpinnerRotation.cs
  - osu.Game.Rulesets.Osu.Tests.csproj
- osu.Game.Rulesets.Osu/
  - Beatmaps/
  - Configuration/
  - Difficulty/
  - Edit/
  - HUD/
  - Judgements/
  - Mods/
  - Objects/
  - OsuInputManager.cs
  - OsuRuleset.cs
  - OsuSkinComponentLookup.cs
  - OsuSkinComponents.cs
  - Properties/
  - Replays/
  - Scoring/
  - Skinning/
  - Statistics/
  - UI/
  - Utils/
  - osu.Game.Rulesets.Osu.csproj
- osu.Game.Rulesets.Taiko.Tests.Android/
  - AndroidManifest.xml
  - MainActivity.cs
  - osu.Game.Rulesets.Taiko.Tests.Android.csproj
- osu.Game.Rulesets.Taiko.Tests.iOS/
  - AppDelegate.cs
  - Entitlements.plist
  - Info.plist
  - Program.cs
  - osu.Game.Rulesets.Taiko.Tests.iOS.csproj
- osu.Game.Rulesets.Taiko.Tests/
  - .vscode/
  - DrawableTaikoRulesetTestScene.cs
  - DrawableTestHit.cs
  - DrawableTestStrongHit.cs
  - Editor/
  - HitObjectApplicationTestScene.cs
  - Judgements/
  - Mods/
  - Resources/
  - Skinning/
  - TaikoBeatmapConversionTest.cs
  - TaikoDifficultyCalculatorTest.cs
  - TaikoHealthProcessorTest.cs
  - TaikoLegacyModConversionTest.cs
  - TaikoRateAdjustedDisplayDifficultyTest.cs
  - TaikoScoreProcessorTest.cs
  - TestSceneBarLineApplication.cs
  - TestSceneBarLineGeneration.cs
  - TestSceneDrumRollApplication.cs
  - TestSceneDrumSampleTriggerSource.cs
  - TestSceneDrumTouchInputArea.cs
  - TestSceneFlyingHits.cs
  - TestSceneHitApplication.cs
  - TestSceneHits.cs
  - TestSceneLegacyReplayPlayback.cs
  - TestSceneReplayRecording.cs
  - TestSceneReplayStability.cs
  - TestSceneSampleOutput.cs
  - TestSceneScoring.cs
  - TestSceneTaikoHitObjectSamples.cs
  - TestSceneTaikoPlayer.cs
  - TestSceneTaikoPlayerLegacySkin.cs
  - TestSceneTaikoPlayerScroller.cs
  - TestSceneTaikoSuddenDeath.cs
  - VolumeAwareHitSampleInfoTest.cs
  - osu.Game.Rulesets.Taiko.Tests.csproj
- osu.Game.Rulesets.Taiko/
  - Beatmaps/
  - Configuration/
  - Difficulty/
  - Edit/
  - Judgements/
  - Mods/
  - Objects/
  - Properties/
  - Replays/
  - Resources/
  - Scoring/
  - Skinning/
  - TaikoInputManager.cs
  - TaikoRuleset.cs
  - TaikoSettingsSubsection.cs
  - TaikoSkinComponentLookup.cs
  - TaikoSkinComponents.cs
  - UI/
  - osu.Game.Rulesets.Taiko.csproj
- osu.Game.Tests.Android/
  - AndroidManifest.xml
  - MainActivity.cs
  - osu.Game.Tests.Android.csproj
- osu.Game.Tests.iOS/
  - AppDelegate.cs
  - Entitlements.plist
  - Info.plist
  - Program.cs
  - osu.Game.Tests.iOS.csproj
- osu.Game.Tests/
  - Audio/
  - Beatmaps/
  - Chat/
  - CodeAnalysis.tests.globalconfig
  - Collections/
  - Database/
  - Editing/
  - Extensions/
  - Gameplay/
  - IPC/
  - ImportTest.cs
  - Input/
  - Localisation/
  - Models/
  - Mods/
  - NonVisual/
  - Online/
  - OnlinePlay/
  - Resources/
  - Rulesets/
  - Scores/
  - ScrollAlgorithms/
  - Skins/
  - Testing/
  - Utils/
  - Visual/
  - WaveformTestBeatmap.cs
  - osu.Game.Tests.csproj
- osu.Game.Tournament.Tests/
  - .vscode/
  - Components/
  - NonVisual/
  - Screens/
  - TestSceneTournamentSceneManager.cs
  - TournamentScreenTestScene.cs
  - TournamentTestBrowser.cs
  - TournamentTestRunner.cs
  - TournamentTestScene.cs
  - osu.Game.Tournament.Tests.csproj
- osu.Game.Tournament/
  - Components/
  - Configuration/
  - CountryExtensions.cs
  - IO/
  - IPC/
  - JsonPointConverter.cs
  - Models/
  - Properties/
  - SaveChangesOverlay.cs
  - Screens/
  - TournamentGame.cs
  - TournamentGameBase.cs
  - TournamentSceneManager.cs
  - TournamentSpriteText.cs
  - TourneyButton.cs
  - WarningBox.cs
  - osu.Game.Tournament.csproj
- osu.Game/
  - .editorconfig
  - .idea/
  - Audio/
  - Beatmaps/
  - Collections/
  - Configuration/
  - Database/
  - Extensions/
  - FodyWeavers.xml
  - Graphics/
  - IO/
  - IPC/
  - Input/
  - Localisation/
  - Models/
  - Online/
  - OsuGame.cs
  - OsuGameBase.Importing.cs
  - OsuGameBase.cs
  - Overlays/
  - PerformFromMenuRunner.cs
  - Performance/
  - Properties/
  - Replays/
  - Rulesets/
  - Scoring/
  - Screens/
  - Seasonal/
  - Skinning/
  - Storyboards/
  - Tests/
  - Updater/
  - Users/
  - Utils/
  - osu!.res
  - osu.Game.csproj
- osu.TestProject.props
- osu.iOS.props
- osu.iOS.slnf
- osu.iOS/
  - AppDelegate.cs
  - AppIcon60x60@2x.png
  - AppIcon76x76@2x~ipad.png
  - Assets.car
  - Entitlements.plist
  - Info.plist
  - LaunchScreen.storyboard
  - OsuGameIOS.cs
  - OsuStorageIOS.cs
  - Program.cs
  - osu.iOS.csproj
- osu.licenseheader
- osu.sln
- osu.sln.DotSettings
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
# Contributing Guidelines

Thank you for showing interest in the development of osu!. We aim to provide a good collaborating environment for everyone involved, and as such have decided to list some of the most important things to keep in mind in the process. The guidelines below have been chosen based on past experience.

## Foreword on AI usage

Our team believes in **human contributions**. Any contribution – be it an issue report or a pull request – which is created by, documented by, or aided by AI/LLM usage will typically be **closed and locked without further discussion**.

## Table of contents

1. [Reporting bugs](#reporting-bugs)
2. [Providing general feedback](#providing-general-feedback)
3. [Issue or discussion?](#issue-or-discussion)
4. [Submitting pull requests](#submitting-pull-requests)
5. [Resources](#resources)

## Reporting bugs

A **bug** is a situation in which there is something clearly *and objectively* wrong with the game. Examples of applicable bug reports are:

- The game crashes to desktop when I start a beatmap
- Friends appear twice in the friend listing
- The game slows down a lot when I play this specific map
- A piece of text is overlapping another piece of text on the screen

To track bug reports, we primarily use GitHub **issues**. When opening an issue, please keep in mind the following:

- Before opening the issue, please search for any similar existing issues using the text search bar and the issue labels. This includes both open and closed issues (we may have already fixed something, but the fix hasn't yet been released).
- When opening the issue, please fill out as much of the issue template as you can. In particular, please make sure to include logs and screenshots as much as possible. The instructions on how to find the log files are included in the issue template.
- We may ask you for follow-up information to reproduce or debug the problem. Please look out for this and provide follow-up info if we request it.

If we cannot reproduce the issue, it is deemed low priority, or it is deemed to be specific to your setup in some way, the issue may be downgraded to a discussion. This will be done by a maintainer for you.

## Providing general feedback

If you wish to:

- provide *subjective* feedback on the game (about how the UI looks, about how the default skin works, about game mechanics, about how the PP and scoring systems work, etc.),
- suggest a new feature to be added to the game,
- report a non-specific problem with the game that you think may be connected to your hardware or operating system specifically,

then it is generally best to start with a **discussion** first. Discussions are a good avenue to group subjective feedback on a single topic, or gauge interest in a particular feature request.

When opening a discussion, please keep in mind the following:

- Use the search function to see if your idea has been proposed before, or if there is already a thread about a particular issue you wish to raise.
- If proposing a feature, please try to explain the feature in as much detail as possible.
- If you're reporting a non-specific problem, please provide applicable logs, screenshots, or video that illustrate the issue.

If a discussion gathers enough traction, then it may be converted into an issue. This will be done by a maintainer for you.

## Issue or discussion?

We realise that the line between an issue and a discussion may be fuzzy, so while we ask you to use your best judgement based on the description above, please don't think about it too hard either. Feedback in a slightly wrong place is better than no feedback at all.

When in doubt, it's probably best to start with a discussion first. We will escalate to issues as needed.

## Submitting pull requests

While pull requests from unaffiliated contributors are welcome, please note that due to significant community interest and limited review throughput, the core team's primary focus is on the issues which are currently [on the roadmap](https://github.com/orgs/ppy/projects/7/views/6). Reviewing PRs that fall outside of the scope of the roadmap is done on a best-effort basis, so please be aware that it may take a while before a core maintainer gets around to review your change.

The [issue tracker](https://github.com/ppy/osu/issues) should provide plenty of issues to start with. In the case of simple issues, a direct PR is okay. However, if you decide to work on an existing issue which doesn't seem trivial, **please ask us first**. This way we can try to estimate if it is a good fit for you and provide the correct direction on how to address it. In addition, note that while we do not rule out external contributors from working on roadmapped issues, we will generally prefer to handle them ourselves unless they're not very time sensitive.

If you'd like to propose a subjective change to one of the visual aspects of the game, or there is a bigger task you'd like to work on, but there is no corresponding issue or discussion thread yet for it, **please open a discussion or issue first** to avoid wasted effort. This in particular applies if you want to work on [one of the available designs from the osu! Figma master library](https://www.figma.com/file/VIkXMYNPMtQem2RJg9k2iQ/Master-Library).

Aside from the above, below is a brief checklist of things to watch out when you're preparing your code changes:

- Make sure you're comfortable with the principles of object-oriented programming, the syntax of C\# and your development environment.
- Make sure you are familiar with [git](https://git-scm.com/) and [the pull request workflow](https://help.github.com/en/github/collaborating-with-issues-and-pull-requests/proposing-changes-to-your-work-with-pull-requests).
- Please do not make code changes via the GitHub web interface.
- Please add tests for your changes. We expect most new features and bugfixes to have test coverage, unless the effort of adding them is prohibitive. The visual testing methodology we use is described in more detail [here](https://github.com/ppy/osu-framework/wiki/Development-and-Testing).
- Please run tests and code style analysis (via `InspectCode.{ps1,sh}` scripts in the root of this repository) before opening the PR. This is particularly important if you're a first-time contributor, as CI will not run for your PR until we allow it to do so.
- **Do not run the game in release configuration at any point during your testing** (the sole exception to this being benchmarks). Using release is an unnecessary and harmful practice, and can even lead to you losing your local realm database if you start making changes to the schema. The debug configuration has a completely separated full-stack environment, including a development website instance at https://dev.ppy.sh/. It is permitted to register an account on that development instance for testing purposes and not worry about multi-accounting infractions.

After you're done with your changes and you wish to open the PR, please observe the following recommendations:

- Please submit the pull request from a [topic branch](https://git-scm.com/book/en/v2/Git-Branching-Branching-Workflows#_topic_branch) (not `master`), and keep the *Allow edits from maintainers* check box selected, so that we can push fixes to your PR if necessary.
- Please pick the following target branch for your pull request:
    - `pp-dev`, if the change impacts star rating or performance points calculations for any of the rulesets,
    - `master`, otherwise.
- Please avoid pushing untested or incomplete code.
- Please do not force-push or rebase unless we ask you to.
- Please do not merge `master` continually if there are no conflicts to resolve. We will do this for you when the change is ready for merge.

We are highly committed to quality when it comes to the osu! project. This means that contributions from less experienced community members can take multiple rounds of review to get to a mergeable state. We try our utmost best to never conflate a person with the code they authored, and to keep the discussion focused on the code at all times. Please consider our comments and requests a learning experience.

If you're uncertain about some part of the codebase or some inner workings of the game and framework, please reach out either by leaving a comment in the relevant issue, discussion, or PR thread, or by posting a message in the [development Discord server](https://discord.gg/ppy). We will try to help you as much as we can.

## Resources

- [Development roadmap](https://github.com/orgs/ppy/projects/7/views/6): What the core team is currently working on
- [`ppy/osu-framework` wiki](https://github.com/ppy/osu-framework/wiki): Contains introductory information about osu!framework, the bespoke 2D game framework we use for the game
- [`ppy/osu` wiki](https://github.com/ppy/osu/wiki): Contains articles about various technical aspects of the game
- [Figma master library](https://www.figma.com/file/VIkXMYNPMtQem2RJg9k2iQ/Master-Library): Contains finished and draft designs for osu!

```

### Source: `README.md`
```markdown
<p align="center">
  <img width="500" alt="osu! logo" src="assets/lazer.png">
</p>

# osu!

[![Build status](https://github.com/ppy/osu/actions/workflows/ci.yml/badge.svg?branch=master&event=push)](https://github.com/ppy/osu/actions/workflows/ci.yml)
[![GitHub release](https://img.shields.io/github/release/ppy/osu.svg)](https://github.com/ppy/osu/releases/latest)
[![CodeFactor](https://www.codefactor.io/repository/github/ppy/osu/badge)](https://www.codefactor.io/repository/github/ppy/osu)
[![dev chat](https://discordapp.com/api/guilds/188630481301012481/widget.png?style=shield)](https://discord.gg/ppy)
[![Crowdin](https://d322cqt584bo4o.cloudfront.net/osu-web/localized.svg)](https://crowdin.com/project/osu-web)

A free-to-win rhythm game. Rhythm is just a *click* away!

This is the future – and final – iteration of the [osu!](https://osu.ppy.sh) game client which marks the beginning of an open era! Currently known by and released under the release codename "*lazer*". As in sharper than cutting-edge.

## Status

This project is under constant development, but we do our best to keep things in a stable state. Players are encouraged to install from a release alongside their stable *osu!* client. This project will continue to evolve until we eventually reach the point where most users prefer it over the previous "osu!stable" release.

A few resources are available as starting points to getting involved and understanding the project:

- Detailed release changelogs are available on the [official osu! site](https://osu.ppy.sh/home/changelog/lazer).
- You can learn more about our approach to [project management](https://github.com/ppy/osu/wiki/Project-management).
- Track our current efforts [towards improving the game](https://github.com/orgs/ppy/projects/7/views/6).

## Running osu!

If you are just looking to give the game a whirl, you can grab the latest release for your platform:

### Latest release:

| [Windows 10+ (x64)](https://github.com/ppy/osu/releases/latest/download/install.exe) | macOS 12+ ([Intel](https://github.com/ppy/osu/releases/latest/download/osu.app.Intel.zip), [Apple Silicon](https://github.com/ppy/osu/releases/latest/download/osu.app.Apple.Silicon.zip)) | [Linux (x64)](https://github.com/ppy/osu/releases/latest/download/osu.AppImage) | [iOS 13.4+](https://osu.ppy.sh/home/testflight) | [Android 5+](https://github.com/ppy/osu/releases/latest/download/sh.ppy.osulazer.apk) |
|--------------------------------------------------------------------------------------|--------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------| ------------- | ------------- | ------------- |

You can also generally download a version for your current device from the [osu! site](https://osu.ppy.sh/home/download).

If your platform is unsupported or not listed above, there is still a chance you can run the release or manually build it by following the instructions below.

**For iOS/iPadOS users**: The iOS testflight link fills up very fast (Apple has a hard limit of 10,000 users). We reset it occasionally. Please do not ask about this. Check back regularly for link resets or follow [peppy](https://twitter.com/ppy) on twitter for announcements. Our goal is to get the game on mobile app stores very soon so we don't have to live with this limitation.

## Developing a custom ruleset

osu! is designed to allow user-created gameplay variations, called "rulesets". Building one of these allows a developer to harness the power of the osu! beatmap library, game engine, and general UX for a new style of gameplay. To get started working on a ruleset, we have some templates available [here](https://github.com/ppy/osu/tree/master/Templates).

You can see some examples of custom rulesets by visiting the [custom ruleset directory](https://github.com/ppy/osu/discussions/13096).

## Developing osu!

### Prerequisites

Please make sure you have the following prerequisites:

- A desktop platform with the [.NET 8.0 SDK](https://dotnet.microsoft.com/download) installed.

When working with the codebase, we recommend using an IDE with intelligent code completion and syntax highlighting, such as the latest version of [Visual Studio](https://visualstudio.microsoft.com/vs/), [JetBrains Rider](https://www.jetbrains.com/rider/), or [Visual Studio Code](https://code.visualstudio.com/) with the [EditorConfig](https://marketplace.visualstudio.com/items?itemName=EditorConfig.EditorConfig) and [C# Dev Kit](https://marketplace.visualstudio.com/items?itemName=ms-dotnettools.csdevkit) plugin installed.

### Downloading the source code

Clone the repository:

```shell
git clone https://github.com/ppy/osu
cd osu
```

To update the source code to the latest commit, run the following command inside the `osu` directory:

```shell
git pull
```

### Building

#### From an IDE

You should load the solution via one of the platform-specific `.slnf` files, rather than the main `.sln`. This will reduce dependencies and hide platforms that you don't care about. Valid `.slnf` files are:

- `osu.Desktop.slnf` (most common)
- `osu.Android.slnf`
- `osu.iOS.slnf`

Run configurations for the recommended IDEs (listed above) are included. You should use the provided Build/Run functionality of your IDE to get things going. When testing or building new components, it's highly encouraged you use the `osu! (Tests)` project/configuration. More information on this is provided [below](#contributing).

To build for mobile platforms, you will likely need to run `sudo dotnet workload restore` if you haven't done so previously. This will install Android/iOS tooling required to complete the build.

#### From CLI

You can also build and run *osu!* from the command-line with a single command:

```shell
dotnet run --project osu.Desktop
```

When running locally to do any kind of performance testing, make sure to add `-c Release` to the build command, as the overhead of running with the default `Debug` configuration can be large (especially when testing with local framework modifications as below).

If the build fails, try to restore NuGet packages with `dotnet restore`.

### Testing with resource/framework modifications

Sometimes it may be necessary to cross-test changes in [osu-resources](https://github.com/ppy/osu-resources) or [osu-framework](https://github.com/ppy/osu-framework). This can be quickly achieved using included commands:

Windows:

```ps
UseLocalFramework.ps1
UseLocalResources.ps1
```

macOS / Linux:

```ps
UseLocalFramework.sh
UseLocalResources.sh
```

Note that these commands assume you have the relevant project(s) checked out in adjacent directories:

```
|- osu            // this repository
|- osu-framework
|- osu-resources
```

### Code analysis

Before committing your code, please run a code formatter. This can be achieved by running `dotnet format` in the command line, or using the `Format code` command in your IDE.

We have adopted some cross-platform, compiler integrated analyzers. They can provide warnings when you are editing, building inside IDE or from command line, as-if they are provided by the compiler itself.

JetBrains ReSharper InspectCode is also used for wider rule sets. You can run it from PowerShell with `.\InspectCode.ps1`. Alternatively, you can install ReSharper or use Rider to get inline support in your IDE of choice.

## Contributing

When it comes to contributing to the project, the two main things you can do to help out are reporting issues and submitting pull requests. Please refer to the [contributing guidelines](CONTRIBUTING.md) to understand how to help in the most effective way possible.

If you wish to help with localisation efforts, head over to [crowdin](https://crowdin.com/project/osu-web).

We love to reward quality contributions. If you have made a large contribution, or are a regular contributor, you are welcome to [submit an expense via opencollective](https://opencollective.com/ppy/expenses/new). If you have any questions, feel free to [reach out to peppy](mailto:pe@ppy.sh) before doing so.

Our team believes in **human contributions**. Any contribution – be it an issue report or a pull request – which is created by, documented by, or aided by AI/LLM usage will typically be **closed and locked without further discussion**.

## Licence

*osu!*'s code and framework are licensed under the [MIT licence](https://opensource.org/licenses/MIT). Please see [the licence file](LICENCE) for more information. [tl;dr](https://tldrlegal.com/license/mit-license) you can do whatever you want as long as you include the original copyright and license notice in any copy of the software/source.

Please note that this *does not cover* the usage of the "osu!" or "ppy" branding in any software, resources, advertising or promotion, as this is protected by trademark law.

Please also note that game resources are covered by a separate licence. Please see the [ppy/osu-resources](https://github.com/ppy/osu-resources) repository for clarifications.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
