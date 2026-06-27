# Technical System Context: ocornut/imgui

**Repository URL:** https://github.com/ocornut/imgui
**Primary Language:** C++
**Description:** Dear ImGui: Bloat-free Graphical User interface for C++ with minimal dependencies

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - pull_request_template.md
  - workflows/
- .gitignore
- LICENSE.txt
- backends/
  - imgui_impl_allegro5.cpp
  - imgui_impl_allegro5.h
  - imgui_impl_android.cpp
  - imgui_impl_android.h
  - imgui_impl_dx10.cpp
  - imgui_impl_dx10.h
  - imgui_impl_dx11.cpp
  - imgui_impl_dx11.h
  - imgui_impl_dx12.cpp
  - imgui_impl_dx12.h
  - imgui_impl_dx9.cpp
  - imgui_impl_dx9.h
  - imgui_impl_glfw.cpp
  - imgui_impl_glfw.h
  - imgui_impl_glut.cpp
  - imgui_impl_glut.h
  - imgui_impl_metal.h
  - imgui_impl_metal.mm
  - imgui_impl_null.cpp
  - imgui_impl_null.h
  - imgui_impl_opengl2.cpp
  - imgui_impl_opengl2.h
  - imgui_impl_opengl3.cpp
  - imgui_impl_opengl3.h
  - imgui_impl_opengl3_loader.h
  - imgui_impl_osx.h
  - imgui_impl_osx.mm
  - imgui_impl_sdl2.cpp
  - imgui_impl_sdl2.h
  - imgui_impl_sdl3.cpp
  - imgui_impl_sdl3.h
  - imgui_impl_sdlgpu3.cpp
  - imgui_impl_sdlgpu3.h
  - imgui_impl_sdlgpu3_shaders.h
  - imgui_impl_sdlrenderer2.cpp
  - imgui_impl_sdlrenderer2.h
  - imgui_impl_sdlrenderer3.cpp
  - imgui_impl_sdlrenderer3.h
  - imgui_impl_vulkan.cpp
  - imgui_impl_vulkan.h
  - imgui_impl_wgpu.cpp
  - imgui_impl_wgpu.h
  - imgui_impl_win32.cpp
  - imgui_impl_win32.h
  - sdlgpu3/
  - vulkan/
- docs/
  - BACKENDS.md
  - CHANGELOG.txt
  - CONTRIBUTING.md
  - EXAMPLES.md
  - FAQ.md
  - FONTS.md
  - README.md
  - TODO.txt
- examples/
  - README.txt
  - example_allegro5/
  - example_android_opengl3/
  - example_apple_metal/
  - example_apple_opengl2/
  - example_glfw_metal/
  - example_glfw_opengl2/
  - example_glfw_opengl3/
  - example_glfw_vulkan/
  - example_glfw_wgpu/
  - example_glut_opengl2/
  - example_null/
  - example_sdl2_directx11/
  - example_sdl2_metal/
  - example_sdl2_opengl2/
  - example_sdl2_opengl3/
  - example_sdl2_sdlrenderer2/
  - example_sdl2_vulkan/
  - example_sdl2_wgpu/
  - example_sdl3_directx11/
  - example_sdl3_metal/
  - example_sdl3_opengl3/
  - example_sdl3_sdlgpu3/
  - example_sdl3_sdlrenderer3/
  - example_sdl3_vulkan/
  - example_sdl3_wgpu/
  - example_win32_directx10/
  - example_win32_directx11/
  - example_win32_directx12/
  - example_win32_directx9/
  - example_win32_opengl3/
  - example_win32_vulkan/
  - imgui_examples.sln
  - libs/
- imconfig.h
- imgui.cpp
- imgui.h
- imgui_demo.cpp
- imgui_draw.cpp
- imgui_internal.h
- imgui_tables.cpp
- imgui_widgets.cpp
- imstb_rectpack.h
- imstb_textedit.h
- imstb_truetype.h
- misc/
  - README.txt
  - cpp/
  - debuggers/
  - fonts/
  - freetype/
  - single_file/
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
