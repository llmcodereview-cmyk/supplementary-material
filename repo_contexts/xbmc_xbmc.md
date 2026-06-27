# Technical System Context: xbmc/xbmc

**Repository URL:** https://github.com/xbmc/xbmc
**Primary Language:** C++
**Description:** Kodi is an award-winning free and open source home theater/media center software and entertainment hub for digital media. With its beautiful interface and powerful skinning engine, it's available for Android, BSD, Linux, macOS, iOS, tvOS and Windows.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .clang-tidy
- .git-blame-ignore-revs
- .github/
  - CODEOWNERS
  - FUNDING.yml
  - ISSUE_TEMPLATE.md
  - ISSUE_TEMPLATE/
  - mergeable.yml
  - workflows/
- .gitignore
- .kodiai.yml
- CMakeLists.txt
- LICENSE.md
- LICENSES/
  - BSD-3-Clause
  - BSD-4-Clause
  - GPL-2.0-only
  - GPL-2.0-or-later
  - LGPL-2.1-or-later
  - MIT
  - README.md
  - Unlicense
- README.md
- addons/
  - audioencoder.kodi.builtin.aac/
  - audioencoder.kodi.builtin.wma/
  - game.controller.default/
  - game.controller.keyboard/
  - game.controller.mouse/
  - game.controller.snes/
  - kodi.binary.global.audioengine/
  - kodi.binary.global.filesystem/
  - kodi.binary.global.general/
  - kodi.binary.global.gui/
  - kodi.binary.global.main/
  - kodi.binary.global.network/
  - kodi.binary.global.tools/
  - kodi.binary.instance.audiodecoder/
  - kodi.binary.instance.audioencoder/
  - kodi.binary.instance.game/
  - kodi.binary.instance.imagedecoder/
  - kodi.binary.instance.inputstream/
  - kodi.binary.instance.peripheral/
  - kodi.binary.instance.pvr/
  - kodi.binary.instance.screensaver/
  - kodi.binary.instance.shaderpreset/
  - kodi.binary.instance.vfs/
  - kodi.binary.instance.videocodec/
  - kodi.binary.instance.visualization/
  - kodi.resource/
  - metadata.album.universal/
  - metadata.artists.universal/
  - metadata.common.allmusic.com/
  - metadata.common.fanart.tv/
  - metadata.common.musicbrainz.org/
  - metadata.common.theaudiodb.com/
  - metadata.demo.movies/
  - metadata.demo.tv/
  - metadata.generic.albums/
  - metadata.generic.artists/
  - metadata.local/
  - metadata.themoviedb.org.python/
  - metadata.tvshows.themoviedb.org.python/
  - repository.xbmc.org/
  - resource.images.weathericons.default/
  - resource.language.en_gb/
  - resource.uisounds.kodi/
  - screensaver.xbmc.builtin.black/
  - screensaver.xbmc.builtin.dim/
  - script.module.pil/
  - script.module.pycryptodome/
  - service.xbmc.versioncheck/
  - skin.estuary/
  - webinterface.default/
  - xbmc.addon/
  - xbmc.core/
  - xbmc.gui/
  - xbmc.json/
  - xbmc.metadata/
  - xbmc.python/
  - xbmc.webinterface/
- cmake/
  - KodiConfig.cmake.in
  - README.md
  - addons/
  - cpack/
  - installdata/
  - messages/
  - modules/
  - platform/
  - scripts/
  - treedata/
- docs/
  - CODE_GUIDELINES.md
  - CONTRIBUTING.md
  - GIT-FU.md
  - HOWTO.CleanUpLogic.md
  - HOWTO.KillAGlobal.md
  - MANIFESTO.md
  - PULL_REQUEST_TEMPLATE.md
  - README.Android.md
  - README.Fedora.md
  - README.FreeBSD.md
  - README.Linux.md
  - README.RaspberryPi.md
  - README.Ubuntu.md
  - README.WASM.md
  - README.Windows.md
  - README.iOS.md
  - README.macOS.md
  - README.md
  - README.openSUSE.md
  - README.tvOS.md
  - README.webOS.md
  - codeofconduct/
  - doxygen/
  - manpages/
  - resources/
- lib/
  - .clang-format
  - libUPnP/
- media/
  - Fonts/
  - applaunch_screen.png
  - banner.png
  - icon120x120.png
  - icon16x16.png
  - icon256x256.png
  - icon32x32.png
  - icon48x48.png
  - icon80x80.png
  - qr/
  - splash.jpg
  - vendor_icon.png
  - vendor_logo.png
- privacy-policy.txt
- project/
  - BuildDependencies/
  - Win32BuildSetup/
- sonar-project.properties
- system/
  - IRSSmap.xml
  - Lircmap.xml
  - X10-Lola-IRSSmap.xml
  - addon-manifest.xml
  - certs/
  - colors.xml
  - dialogcolors.xml
  - keyboardlayouts/
  - keymaps/
  - language-subtag-registry.txt
  - library/
  - peripherals.xml
  - playercorefactory.xml
  - players/
  - settings/
  - shaders/
- tools/
  - EventClients/
  - Linux/
  - android/
  - buildsteps/
  - codegenerator/
  - darwin/
  - depends/
  - static-analysis/
  - webOS/
  - windows/
- userdata/
  - ModeLines_template.xml
  - RssFeeds.xml
  - iOS/
- version.txt
- xbmc-xrandr.c
- xbmc/
  - AutoSwitch.cpp
  - AutoSwitch.h
  - Autorun.cpp
  - Autorun.h
  - BackgroundInfoLoader.cpp
  - BackgroundInfoLoader.h
  - CMakeLists.txt
  - CompileInfo.cpp.in
  - CompileInfo.h
  - ContextMenuItem.cpp
  - ContextMenuItem.h
  - ContextMenuManager.cpp
  - ContextMenuManager.h
  - ContextMenus.cpp
  - ContextMenus.h
  - CueDocument.cpp
  - CueDocument.h
  - DatabaseManager.cpp
  - DatabaseManager.h
  - DbUrl.cpp
  - DbUrl.h
  - DllPaths.h
  - DllPaths_generated.h.in
  - DllPaths_generated_android.h.in
  - DllPaths_win32.h
  - DynamicDll.cpp
  - DynamicDll.h
  - FileItem.cpp
  - FileItem.h
  - FileItemList.cpp
  - FileItemList.h
  - FileItemListModification.cpp
  - FileItemListModification.h
  - GUIInfoManager.cpp
  - GUIInfoManager.h
  - GUILargeTextureManager.cpp
  - GUILargeTextureManager.h
  - GUIPassword.cpp
  - GUIPassword.h
  - GUIUserMessages.h
  - HDRStatus.h
  - IFileItemListModifier.h
  - IProgressCallback.h
  - InfoScanner.cpp
  - InfoScanner.h
  - LangInfo.cpp
  - LangInfo.h
  - LockMode.h
  - MediaSource.cpp
  - MediaSource.h
  - NfoFile.cpp
  - NfoFile.h
  - PartyModeManager.cpp
  - PartyModeManager.h
  - PasswordManager.cpp
  - PasswordManager.h
  - PlayListPlayer.cpp
  - PlayListPlayer.h
  - SectionLoader.cpp
  - SectionLoader.h
  - SeekHandler.cpp
  - SeekHandler.h
  - ServiceBroker.cpp
  - ServiceBroker.h
  - ServiceManager.cpp
  - ServiceManager.h
  - SettingsLock.h
  - SortFileItem.h
  - SourceType.h
  - SystemGlobals.cpp
  - TextureCache.cpp
  - TextureCache.h
  - TextureCacheJob.cpp
  - TextureCacheJob.h
  - TextureDatabase.cpp
  - TextureDatabase.h
  - ThumbLoader.cpp
  - ThumbLoader.h
  - URL.cpp
  - URL.h
  - Util.cpp
  - Util.h
  - XBDateTime.cpp
  - XBDateTime.h
  - addons/
  - application/
  - cdrip/
  - commons/
  - cores/
  - dbwrappers/
  - dialogs/
  - events/
  - favourites/
  - filesystem/
  - games/
  - guilib/
  - imagefiles/
  - input/
  - interfaces/
  - jobs/
  - media/
  - messaging/
  - music/
  - network/
  - peripherals/
  - pictures/
  - platform/
  - playlists/
  - powermanagement/
  - profiles/
  - programs/
  - pvr/
  - rendering/
  - resources/
  - settings/
  - speech/
  - storage/
  - system_egl.h
  - system_gl.h
  - test/
  - threads/
  - utils/
  - video/
  - view/
  - weather/
  - windowing/
  - windows/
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
![Kodi Logo](docs/resources/banner.png)

<p align="center">
  <strong>
    <a href="https://kodi.tv/">website</a>
    •
    <a href="https://kodi.wiki/view/Main_Page">docs</a>
    •
    <a href="https://forum.kodi.tv/">community</a>
    •
    <a href="https://kodi.tv/addons">add-ons</a>
  </strong>
</p>

<p align="center">
  <a href="LICENSE.md"><img alt="License" src="https://img.shields.io/badge/license-GPLv2-blue.svg?style=flat-square"></a>
  <a href="https://docs.kodi.tv/"><img alt="Documentation" src="https://img.shields.io/badge/code-documented-brightgreen.svg?style=flat-square"></a>
  <a href="https://github.com/xbmc/xbmc/pulls"><img alt="PRs Welcome" src="https://img.shields.io/badge/PRs-welcome-brightgreen.svg?style=flat-square"></a>
  <a href="#how-to-contribute"><img alt="Contributions Welcome" src="https://img.shields.io/badge/contributions-welcome-brightgreen.svg?style=flat-square"></a>
  <a href="http://jenkins.kodi.tv/"><img alt="Build" src="https://img.shields.io/badge/CI-jenkins-brightgreen.svg?style=flat-square"></a>
  <a href="https://github.com/xbmc/xbmc/commits/master"><img alt="Commits" src="https://img.shields.io/github/commits-since/xbmc/xbmc/latest.svg?style=flat-square"></a>
</p>

<a href="https://play.google.com/store/apps/details?id=org.xbmc.kodi" target="_blank">
  <img src="https://play.google.com/intl/en_us/badges/images/generic/en-play-badge.png" height="80"/>
</a>

<h1 align="center">
  Welcome to Kodi Home Theater Software!
</h1>

Kodi is an award-winning **free and open source** software media player and entertainment hub for digital media. Available as a native application for **Android, Linux, BSD, macOS, iOS, tvOS and Windows operating systems**, Kodi runs on most common processor architectures.

Created in 2003 by a group of like minded programmers, Kodi is a non-profit project run by the XBMC Foundation and developed by volunteers located around the world. More than 500 software developers have contributed to Kodi to date, and 100-plus translators have worked to expand its reach, making it available in more than 70 languages.

While Kodi functions very well as a standard media player application for your computer, it has been designed to be the perfect companion for your HTPC. With its **beautiful interface and powerful skinning engine**, Kodi feels very natural to use from the couch with a remote control and is the ideal solution for your home theater.

## Give your media the love it deserves
Kodi can be used to play almost all popular audio and video formats around. It was designed for network playback, so you can stream your multimedia from anywhere in the house or directly from the internet using practically any protocol available.

Point Kodi to your media and watch it **scan and automagically create a personalized library** complete with box covers, descriptions, and fanart. There are playlist and slideshow functions, a weather forecast feature and many audio visualizations. Once installed, your computer or HTPC will become a fully functional multimedia jukebox.

<p align="center">
  <img src="docs/resources/kodi.gif" alt="Kodi">
</p>

## Getting Started
Kodi's developers work hard to make it support a large range of devices and operating systems. We provide final as well as development builds. To get started, head over to the **[downloads section](https://kodi.tv/download)** and simply select the platform that you want to install it on. A **[quick start guide](https://kodi.wiki/view/quick_start_guide)** to help you get acquainted with Kodi is available in our wiki.

## How to Contribute
Kodi is created by users for users and **we welcome every contribution**. There are no highly paid developers or poorly paid support personnel on the phones ready to take your call. There are only users who have seen a problem and done their best to fix it. This means Kodi will always need the contributions of users like you. How can you get involved?

* **Coding:** Developers can help Kodi by **[fixing a bug](https://github.com/xbmc/xbmc/issues)**, adding new features, making our technology smaller and faster and making development easier for others. Kodi's codebase consists mainly of C++ with small parts written in a variety of coding languages. Our add-ons mainly consist of python and XML. For more information, please have a look at our **[contributing guide](docs/CONTRIBUTING.md)**.
* **Helping users:** Our support process relies on enthusiastic contributors like you to help others get the most out of Kodi. The #1 priority is always answering questions in our **[support forums](https://forum.kodi.tv/)**. Everyday new people discover Kodi, and everyday they are virtually guaranteed to have questions.
* **Localization:** Translate **[Kodi](https://kodi.weblate.cloud/projects/kodi-core/kodi-main/)**, **[add-ons, skins etc.](https://kodi.weblate.cloud/)** into your native language.
* **Add-ons:** **[Add-ons](https://kodi.tv/addons)** are what make Kodi the most extensible and customizable entertainment hub available. **[Get started building an add-on](https://kodi.tv/create-an-addon)**.
* **Documentation:** Kodi's **[wiki pages](https://kodi.wiki/)** are the hub for information about Kodi and surrounding ecosystem. Help make our documentation better by writing new content or correcting existing material.

**Not enough free time?** No problem! There are other ways to help Kodi.

* **Spread the word:** Share Kodi with the world! Tell your friends and family about how Kodi creates an amazing entertainment experience. Stay up to date on the latest stories about Kodi reading our **[news](https://kodi.tv/blog)** section, follow us on **[Twitter](https://twitter.com/koditv)** and **[Facebook](https://www.facebook.com/XBMC/)**, or **star Kodi's repo** if you want to follow development.
* **Donate:** We are always happy to receive a **[donation](https://kodi.tv/contribute/donate)**. Donations are typically used for travel to attend conferences, any necessary paperwork and legal fees, and the yearly XBMC Foundation Developers Conference, where a great deal of coding and planning for the following year occurs. Donations may also be used to purchase necessary hardware and licenses for developers, along with t-shirts, stickers, and other accessories for conferences.
* **Buy Kodi merchandise:** Purchasing Kodi gear helps just as much as a donation, and you get something in return! Checkout our **[store](https://kodi.tv/store)** for Kodi branded gear. We regularly add new products so check back often.

## Building
Kodi uses CMake as its building system but instructions are highly dependent on your operating system and target platform. Fortunately **[we've got you covered](docs/README.md)**.

## Acknowledgements
Kodi couldn't exist without

* All the **[contributors](https://github.com/xbmc/xbmc/graphs/contributors)**. Big or small a change, it does make a difference.
* All the developers that write the fantastic **software and libraries** that Kodi uses. We stand on the shoulders of giants.
* Our **[fantastic community](https://forum.kodi.tv/)** for the never ending support, inspiration, feedback, and for keeping us on our toes when we screw up!
* **[Our sponsors](https://kodi.tv/sponsors)**. Without them, keeping a huge project like this alive would be next to impossible.

## License
Kodi is **[GPLv2 licensed](LICENSE.md)**. You may use, distribute and copy it under the license terms.

<a href="https://github.com/xbmc/xbmc/graphs/contributors"><img src="https://forthebadge.com/images/badges/built-by-developers.svg" height="25"></a>
<a href="https://github.com/xbmc/xbmc"><img src="https://forthebadge.com/images/badges/certified-cousin-terio.svg" height="25"></a>
<a href="https://github.com/xbmc/xbmc"><img src="https://forthebadge.com/images/badges/approved-by-george-costanza.svg" height="25"></a>
<a href="https://kodi.tv/download"><img src="https://forthebadge.com/images/badges/check-it-out.svg" height="25"></a>
<a href="https://github.com/xbmc/xbmc"><img src="https://forthebadge.com/images/badges/winter-is-coming.svg" height="25"></a>

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
