# Technical System Context: hyprwm/Hyprland

**Repository URL:** https://github.com/hyprwm/Hyprland
**Primary Language:** C++
**Description:** Hyprland is an independent, highly customizable, dynamic tiling Wayland compositor that doesn't sacrifice on its looks.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .clang-format-ignore
- .clang-tidy
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - actions/
  - labeler.yml
  - pull_request_template.md
  - workflows/
- .gitignore
- .gitmodules
- CMakeLists.txt
- CODE_OF_CONDUCT.md
- LICENSE
- Makefile
- README.md
- SECURITY.md
- VERSION
- assets/
  - header.svg
  - hyprland-portals.conf
  - hyprland.png
  - install/
- debug-tools/
  - flamegraph.sh
- docs/
  - Hyprland.1
  - Hyprland.1.rst
  - ISSUE_GUIDELINES.md
  - hyprctl.1
  - hyprctl.1.rst
- example/
  - hyprland.conf
  - hyprland.desktop.in
  - hyprland.lua
  - hyprland.service
  - launch.json
  - screenShader.frag
  - swaybg@.service
- flake.lock
- flake.nix
- hyprctl/
  - CMakeLists.txt
  - hw-protocols/
  - hyprctl.bash
  - hyprctl.fish
  - hyprctl.usage
  - hyprctl.zsh
  - src/
- hyprland.pc.in
- hyprpm/
  - CMakeLists.txt
  - hyprpm.bash
  - hyprpm.fish
  - hyprpm.usage
  - hyprpm.zsh
  - src/
- hyprtester/
  - CMakeLists.txt
  - clients/
  - plugin/
  - protocols/
  - src/
  - test.lua
- meta/
  - generateLuaStubs.py
  - hl.meta.lua
- nix/
  - default.nix
  - formatter.nix
  - hm-module.nix
  - lib.nix
  - module.nix
  - overlays.nix
  - tests/
  - update-inputs.sh
- protocols/
  - input-method-unstable-v2.xml
  - kde-server-decoration.xml
  - virtual-keyboard-unstable-v1.xml
  - wayland-drm.xml
  - wlr-data-control-unstable-v1.xml
  - wlr-foreign-toplevel-management-unstable-v1.xml
  - wlr-gamma-control-unstable-v1.xml
  - wlr-layer-shell-unstable-v1.xml
  - wlr-output-management-unstable-v1.xml
  - wlr-output-power-management-unstable-v1.xml
  - wlr-screencopy-unstable-v1.xml
  - wlr-virtual-pointer-unstable-v1.xml
- scripts/
  - generateShaderIncludes.sh
  - hyprlandStaticAsan.diff
  - waylandStatic.diff
- src/
  - Compositor.cpp
  - Compositor.hpp
  - SharedDefs.hpp
  - config/
  - debug/
  - defines.hpp
  - desktop/
  - devices/
  - errorOverlay/
  - event/
  - helpers/
  - i18n/
  - includes.hpp
  - init/
  - layout/
  - macros.hpp
  - main.cpp
  - managers/
  - notification/
  - pch/
  - plugins/
  - protocols/
  - render/
  - version.h.in
  - xwayland/
- start/
  - CMakeLists.txt
  - src/
- subprojects/
  - hyprland-protocols
  - tracy
  - udis86
- systemd/
  - hyprland-uwsm.desktop
- tests/
  - config/
  - desktop/
  - helpers/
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
<div align = center>

<img src="https://raw.githubusercontent.com/hyprwm/Hyprland/main/assets/header.svg" width="750" height="300" alt="banner">

<br>

[![Badge Workflow]][Workflow]
[![Badge License]][License] 
![Badge Language] 
[![Badge Pull Requests]][Pull Requests] 
[![Badge Issues]][Issues] 
![Badge Hi Mom]<br>

<br>

Hyprland is a 100% independent, dynamic tiling Wayland compositor that doesn't sacrifice on its looks.

It provides the latest Wayland features, is highly customizable, has all the eyecandy, the most powerful plugins,
easy IPC, much more QoL stuff than other compositors and more...
<br>
<br>

---

**[<kbd> <br> Install <br> </kbd>][Install]** 
**[<kbd> <br> Quick Start <br> </kbd>][Quick Start]** 
**[<kbd> <br> Configure <br> </kbd>][Configure]** 
**[<kbd> <br> Contribute <br> </kbd>][Contribute]**

---

<br>

</div>

# Features

- All of the eyecandy: gradient borders, blur, animations, shadows and much more
- A lot of customization
- 100% independent, no wlroots, no libweston, no kwin, no mutter.
- Custom bezier curves for the best animations
- Powerful plugin support
- Built-in plugin manager
- Tearing support for better gaming performance
- Easily expandable and readable codebase
- Fast and active development
- Not afraid to provide bleeding-edge features
- Config reloaded instantly upon saving
- Fully dynamic workspaces
- Two built-in layouts and more available as plugins
- Global keybinds passed to your apps of choice
- Tiling/pseudotiling/floating/fullscreen windows
- Special workspaces (scratchpads)
- Window groups (tabbed mode)
- Powerful window/monitor/layer rules
- Socket-based IPC
- Native IME and Input Panels Support
- and much more...

<br>
<br>

<div align = center>

# Gallery

<br>

![Preview A]

<br>

![Preview B]

<br>

![Preview C]

<br>
<br>

</div>

# Special Thanks

<br>

**[wlroots]** - *For powering Hyprland in the past*

**[tinywl]** - *For showing how 2 do stuff*

**[Sway]** - *For showing how 2 do stuff the overkill way*

**[Vivarium]** - *For showing how 2 do stuff the simple way*

**[dwl]** - *For showing how 2 do stuff the hacky way*

**[Wayfire]** - *For showing how 2 do some graphics stuff*


<!----------------------------------------------------------------------------->

[Configure]: https://wiki.hypr.land/Configuring/
[Stars]: https://starchart.cc/hyprwm/Hyprland
[Hypr]: https://github.com/hyprwm/Hypr

[Pull Requests]: https://github.com/hyprwm/Hyprland/pulls
[Issues]: https://github.com/hyprwm/Hyprland/issues
[Todo]: https://github.com/hyprwm/Hyprland/projects?type=beta

[Contribute]: https://wiki.hypr.land/Contributing-and-Debugging/
[Install]: https://wiki.hypr.land/Getting-Started/Installation/
[Quick Start]: https://wiki.hypr.land/Getting-Started/Master-Tutorial/
[Workflow]: https://github.com/hyprwm/Hyprland/actions/workflows/ci.yaml
[License]: LICENSE


<!----------------------------------{ Thanks }--------------------------------->

[Vivarium]: https://github.com/inclement/vivarium
[WlRoots]: https://gitlab.freedesktop.org/wlroots/wlroots
[Wayfire]: https://github.com/WayfireWM/wayfire
[TinyWl]: https://gitlab.freedesktop.org/wlroots/wlroots/-/blob/master/tinywl/tinywl.c
[Sway]: https://github.com/swaywm/sway
[DWL]: https://codeberg.org/dwl/dwl

<!----------------------------------{ Images }--------------------------------->

[Preview A]: https://i.ibb.co/XxFY75Mk/greerggergerhtrytghjnyhjn.png
[Preview B]: https://i.ibb.co/C1yTb0r/falf.png
[Preview C]: https://i.ibb.co/2Yc4q835/hyprland-preview-b.png


<!----------------------------------{ Badges }--------------------------------->

[Badge Workflow]: https://github.com/hyprwm/Hyprland/actions/workflows/ci.yaml/badge.svg

[Badge Issues]: https://img.shields.io/github/issues/hyprwm/Hyprland
[Badge Pull Requests]: https://img.shields.io/github/issues-pr/hyprwm/Hyprland
[Badge Language]: https://img.shields.io/github/languages/top/hyprwm/Hyprland
[Badge License]: https://img.shields.io/github/license/hyprwm/Hyprland
[Badge Lines]: https://img.shields.io/tokei/lines/github/hyprwm/Hyprland
[Badge Hi Mom]: https://img.shields.io/badge/Hi-mom!-ff69b4

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
