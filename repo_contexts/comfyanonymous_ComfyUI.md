# Technical System Context: Comfy-Org/ComfyUI

**Repository URL:** https://github.com/Comfy-Org/ComfyUI
**Primary Language:** Python
**Description:** The most powerful and modular diffusion model GUI, api and backend with a graph/nodes interface.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .ci/
  - update_windows/
  - windows_amd_base_files/
  - windows_intel_base_files/
  - windows_nightly_base_files/
  - windows_nvidia_base_files/
- .coderabbit.yaml
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE/
  - scripts/
  - workflows/
- .gitignore
- CODEOWNERS
- CONTRIBUTING.md
- LICENSE
- QUANTIZATION.md
- README.md
- alembic.ini
- alembic_db/
  - README.md
  - env.py
  - script.py.mako
  - versions/
- api_server/
  - __init__.py
  - routes/
  - services/
  - utils/
- app/
  - __init__.py
  - app_settings.py
  - assets/
  - custom_node_manager.py
  - database/
  - frontend_management.py
  - logger.py
  - model_manager.py
  - node_replace_manager.py
  - subgraph_manager.py
  - user_manager.py
- blueprints/
  - .glsl/
  - Brightness and Contrast.json
  - Canny to Image (Z-Image-Turbo).json
  - Canny to Video (LTX 2.0).json
  - Chromatic Aberration.json
  - Color Adjustment.json
  - Color Balance.json
  - Color Curves.json
  - Crop Images 2x2.json
  - Crop Images 3x3.json
  - Depth to Image (Z-Image-Turbo).json
  - Depth to Video (ltx 2.0).json
  - Edge-Preserving Blur.json
  - Film Grain.json
  - First-Last-Frame to Video (LTX-2.3).json
  - Glow.json
  - Hue and Saturation.json
  - Image Blur.json
  - Image Captioning (gemini).json
  - Image Channels.json
  - Image Edit (FireRed Image Edit 1.1).json
  - Image Edit (Flux.2 Klein 4B).json
  - Image Edit (LongCat Image Edit).json
  - Image Edit (Qwen 2511).json
  - Image Inpainting (Flux.1 Fill Dev).json
  - Image Inpainting (Qwen-image).json
  - Image Levels.json
  - Image Outpainting (Qwen-Image).json
  - Image Upscale(Z-image-Turbo).json
  - Image to Depth Map (Lotus).json
  - Image to Layers(Qwen-Image-Layered).json
  - Image to Model (Hunyuan3d 2.1).json
  - Image to Video (LTX-2.3).json
  - Image to Video (Wan 2.2).json
  - Pose to Image (Z-Image-Turbo).json
  - Pose to Video (LTX 2.0).json
  - Prompt Enhance.json
  - Sharpen.json
  - Text to Audio (ACE-Step 1.5).json
  - Text to Image (Flux.1 Dev).json
  - Text to Image (Flux.1 Krea Dev).json
  - Text to Image (NetaYume Lumina).json
  - Text to Image (Qwen-Image 2512).json
  - Text to Image (Qwen-Image).json
  - Text to Image (Z-Image-Turbo).json
  - Text to Video (LTX-2.3).json
  - Text to Video (Wan 2.2).json
  - Unsharp Mask.json
  - Video Captioning (Gemini).json
  - Video Inpaint(Wan2.1 VACE).json
  - Video Stitch.json
  - Video Upscale(GAN x4).json
  - put_blueprints_here
- comfy/
  - audio_encoders/
  - cldm/
  - cli_args.py
  - clip_config_bigg.json
  - clip_model.py
  - clip_vision.py
  - clip_vision_config_g.json
  - clip_vision_config_h.json
  - clip_vision_config_vitl.json
  - clip_vision_config_vitl_336.json
  - clip_vision_config_vitl_336_llava.json
  - clip_vision_siglip2_base_naflex.json
  - clip_vision_siglip_384.json
  - clip_vision_siglip_512.json
  - comfy_types/
  - conds.py
  - context_windows.py
  - controlnet.py
  - diffusers_convert.py
  - diffusers_load.py
  - extra_samplers/
  - float.py
  - gligen.py
  - hooks.py
  - image_encoders/
  - k_diffusion/
  - latent_formats.py
  - ldm/
  - lora.py
  - lora_convert.py
  - memory_management.py
  - model_base.py
  - model_detection.py
  - model_management.py
  - model_patcher.py
  - model_sampling.py
  - nested_tensor.py
  - ops.py
  - options.py
  - patcher_extension.py
  - pinned_memory.py
  - pixel_space_convert.py
  - quant_ops.py
  - rmsnorm.py
  - sample.py
  - sampler_helpers.py
  - samplers.py
  - sd.py
  - sd1_clip.py
  - sd1_clip_config.json
  - sd1_tokenizer/
  - sdxl_clip.py
  - supported_models.py
  - supported_models_base.py
  - t2i_adapter/
  - taesd/
  - text_encoders/
  - utils.py
  - weight_adapter/
  - windows.py
- comfy_api/
  - feature_flags.py
  - generate_api_stubs.py
  - input/
  - input_impl/
  - internal/
  - latest/
  - torch_helpers/
  - util.py
  - util/
  - v0_0_1/
  - v0_0_2/
  - version_list.py
- comfy_api_nodes/
  - __init__.py
  - apis/
  - nodes_bfl.py
  - nodes_bria.py
  - nodes_bytedance.py
  - nodes_elevenlabs.py
  - nodes_gemini.py
  - nodes_grok.py
  - nodes_hitpaw.py
  - nodes_hunyuan3d.py
  - nodes_ideogram.py
  - nodes_kling.py
  - nodes_ltxv.py
  - nodes_luma.py
  - nodes_magnific.py
  - nodes_meshy.py
  - nodes_minimax.py
  - nodes_openai.py
  - nodes_pixverse.py
  - nodes_quiver.py
  - nodes_recraft.py
  - nodes_reve.py
  - nodes_rodin.py
  - nodes_runway.py
  - nodes_sonilo.py
  - nodes_sora.py
  - nodes_stability.py
  - nodes_topaz.py
  - nodes_tripo.py
  - nodes_veo2.py
  - nodes_vidu.py
  - nodes_wan.py
  - nodes_wavespeed.py
  - util/
- comfy_config/
  - config_parser.py
  - types.py
- comfy_execution/
  - cache_provider.py
  - caching.py
  - graph.py
  - graph_utils.py
  - jobs.py
  - progress.py
  - utils.py
  - validation.py
- comfy_extras/
  - chainner_models/
  - frame_interpolation_models/
  - nodes_ace.py
  - nodes_advanced_samplers.py
  - nodes_align_your_steps.py
  - nodes_apg.py
  - nodes_attention_multiply.py
  - nodes_audio.py
  - nodes_audio_encoder.py
  - nodes_camera_trajectory.py
  - nodes_canny.py
  - nodes_cfg.py
  - nodes_chroma_radiance.py
  - nodes_clip_sdxl.py
  - nodes_color.py
  - nodes_compositing.py
  - nodes_cond.py
  - nodes_context_windows.py
  - nodes_controlnet.py
  - nodes_cosmos.py
  - nodes_curve.py
  - nodes_custom_sampler.py
  - nodes_dataset.py
  - nodes_differential_diffusion.py
  - nodes_easycache.py
  - nodes_edit_model.py
  - nodes_eps.py
  - nodes_flux.py
  - nodes_frame_interpolation.py
  - nodes_freelunch.py
  - nodes_fresca.py
  - nodes_gits.py
  - nodes_glsl.py
  - nodes_hidream.py
  - nodes_hooks.py
  - nodes_hunyuan.py
  - nodes_hunyuan3d.py
  - nodes_hypernetwork.py
  - nodes_hypertile.py
  - nodes_image_compare.py
  - nodes_images.py
  - nodes_ip2p.py
  - nodes_kandinsky5.py
  - nodes_latent.py
  - nodes_load_3d.py
  - nodes_logic.py
  - nodes_lora_debug.py
  - nodes_lora_extract.py
  - nodes_lotus.py
  - nodes_lt.py
  - nodes_lt_audio.py
  - nodes_lt_upsampler.py
  - nodes_lumina2.py
  - nodes_mahiro.py
  - nodes_mask.py
  - nodes_math.py
  - nodes_mochi.py
  - nodes_model_advanced.py
  - nodes_model_downscale.py
  - nodes_model_merging.py
  - nodes_model_merging_model_specific.py
  - nodes_model_patch.py
  - nodes_morphology.py
  - nodes_nag.py
  - nodes_nop.py
  - nodes_number_convert.py
  - nodes_optimalsteps.py
  - nodes_pag.py
  - nodes_painter.py
  - nodes_perpneg.py
  - nodes_photomaker.py
  - nodes_pixart.py
  - nodes_post_processing.py
  - nodes_preview_any.py
  - nodes_primitive.py
  - nodes_qwen.py
  - nodes_rebatch.py
  - nodes_replacements.py
  - nodes_resolution.py
  - nodes_rope.py
  - nodes_rtdetr.py
  - nodes_sag.py
  - nodes_sam3.py
  - nodes_sd3.py
  - nodes_sdpose.py
  - nodes_sdupscale.py
  - nodes_slg.py
  - nodes_stable3d.py
  - nodes_stable_cascade.py
  - nodes_string.py
  - nodes_tcfg.py
  - nodes_textgen.py
  - nodes_tomesd.py
  - nodes_toolkit.py
  - nodes_torch_compile.py
  - nodes_train.py
  - nodes_upscale_model.py
  - nodes_video.py
  - nodes_video_model.py
  - nodes_wan.py
  - nodes_wanmove.py
  - nodes_webcam.py
  - nodes_zimage.py
- comfyui_version.py
- cuda_malloc.py
- custom_nodes/
  - example_node.py.example
  - websocket_image_save.py
- execution.py
- extra_model_paths.yaml.example
- folder_paths.py
- hook_breaker_ac10a0.py
- input/
  - example.png
- latent_preview.py
- main.py
- manager_requirements.txt
- middleware/
  - __init__.py
  - cache_middleware.py
- models/
  - audio_encoders/
  - checkpoints/
  - clip/
  - clip_vision/
  - configs/
  - controlnet/
  - diffusers/
  - diffusion_models/
  - embeddings/
  - frame_interpolation/
  - gligen/
  - hypernetworks/
  - latent_upscale_models/
  - loras/
  - model_patches/
  - photomaker/
  - style_models/
  - text_encoders/
  - unet/
  - upscale_models/
  - vae/
  - vae_approx/
- new_updater.py
- node_helpers.py
- nodes.py
- openapi.yaml
- output/
  - _output_images_will_be_put_here
- protocol.py
- pyproject.toml
- pytest.ini
- requirements.txt
- script_examples/
  - basic_api_example.py
  - websockets_api_example.py
  - websockets_api_example_ws_images.py
- server.py
- tests-unit/
  - README.md
  - app_test/
  - assets_test/
  - comfy_api_test/
  - comfy_extras_test/
  - comfy_quant/
  - comfy_test/
  - execution_test/
  - feature_flags_test.py
  - folder_paths_test/
  - prompt_server_test/
  - requirements.txt
  - seeder_test/
  - server/
  - server_test/
  - utils/
  - websocket_feature_flags_test.py
- tests/
  - README.md
  - __init__.py
  - compare/
  - conftest.py
  - execution/
  - inference/
  - test_asset_seeder.py
- utils/
  - __init__.py
  - extra_config.py
  - install_util.py
  - json_util.py
  - mime_types.py
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `requirements.txt`
```txt
comfyui-frontend-package==1.42.15
comfyui-workflow-templates==0.9.66
comfyui-embedded-docs==0.4.4
torch
torchsde
torchvision
torchaudio
numpy>=1.25.0
einops
transformers>=4.50.3
tokenizers>=0.13.3
sentencepiece
safetensors>=0.4.2
aiohttp>=3.11.8
yarl>=1.18.0
pyyaml
Pillow
scipy
tqdm
psutil
alembic
SQLAlchemy>=2.0.0
filelock
av>=14.2.0
comfy-kitchen>=0.2.8
comfy-aimdo==0.3.0
requests
simpleeval>=1.0.0
blake3

#non essential dependencies:
kornia>=0.7.1
spandrel
pydantic~=2.0
pydantic-settings~=2.0
PyOpenGL
glfw

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to ComfyUI

Welcome, and thank you for your interest in contributing to ComfyUI!

There are several ways in which you can contribute, beyond writing code. The goal of this document is to provide a high-level overview of how you can get involved.

## Asking Questions

Have a question? Instead of opening an issue, please ask on [Discord](https://comfy.org/discord) or [Matrix](https://app.element.io/#/room/%23comfyui_space%3Amatrix.org) channels. Our team and the community will help you.

## Providing Feedback

Your comments and feedback are welcome, and the development team is available via a handful of different channels.

See the `#bug-report`, `#feature-request` and `#feedback` channels on Discord.

## Reporting Issues

Have you identified a reproducible problem in ComfyUI? Do you have a feature request? We want to hear about it! Here's how you can report your issue as effectively as possible.


### Look For an Existing Issue

Before you create a new issue, please do a search in [open issues](https://github.com/comfyanonymous/ComfyUI/issues) to see if the issue or feature request has already been filed.

If you find your issue already exists, make relevant comments and add your [reaction](https://github.com/blog/2119-add-reactions-to-pull-requests-issues-and-comments). Use a reaction in place of a "+1" comment:

* 👍 - upvote
* 👎 - downvote

If you cannot find an existing issue that describes your bug or feature, create a new issue. We have an issue template in place to organize new issues.


### Creating Pull Requests

* Please refer to the article on [creating pull requests](https://github.com/comfyanonymous/ComfyUI/wiki/How-to-Contribute-Code) and contributing to this project.


## Thank You

Your contributions to open source, large or small, make great projects like this possible. Thank you for taking the time to contribute.

```

### Source: `README.md`
```markdown
<div align="center">

# ComfyUI
**The most powerful and modular visual AI engine and application.**


[![Website][website-shield]][website-url]
[![Dynamic JSON Badge][discord-shield]][discord-url]
[![Twitter][twitter-shield]][twitter-url]
[![Matrix][matrix-shield]][matrix-url]
<br>
[![][github-release-shield]][github-release-link]
[![][github-release-date-shield]][github-release-link]
[![][github-downloads-shield]][github-downloads-link]
[![][github-downloads-latest-shield]][github-downloads-link]

[matrix-shield]: https://img.shields.io/badge/Matrix-000000?style=flat&logo=matrix&logoColor=white
[matrix-url]: https://app.element.io/#/room/%23comfyui_space%3Amatrix.org
[website-shield]: https://img.shields.io/badge/ComfyOrg-4285F4?style=flat
[website-url]: https://www.comfy.org/
<!-- Workaround to display total user from https://github.com/badges/shields/issues/4500#issuecomment-2060079995 -->
[discord-shield]: https://img.shields.io/badge/dynamic/json?url=https%3A%2F%2Fdiscord.com%2Fapi%2Finvites%2Fcomfyorg%3Fwith_counts%3Dtrue&query=%24.approximate_member_count&logo=discord&logoColor=white&label=Discord&color=green&suffix=%20total
[discord-url]: https://www.comfy.org/discord
[twitter-shield]: https://img.shields.io/twitter/follow/ComfyUI
[twitter-url]: https://x.com/ComfyUI

[github-release-shield]: https://img.shields.io/github/v/release/comfyanonymous/ComfyUI?style=flat&sort=semver
[github-release-link]: https://github.com/comfyanonymous/ComfyUI/releases
[github-release-date-shield]: https://img.shields.io/github/release-date/comfyanonymous/ComfyUI?style=flat
[github-downloads-shield]: https://img.shields.io/github/downloads/comfyanonymous/ComfyUI/total?style=flat
[github-downloads-latest-shield]: https://img.shields.io/github/downloads/comfyanonymous/ComfyUI/latest/total?style=flat&label=downloads%40latest
[github-downloads-link]: https://github.com/comfyanonymous/ComfyUI/releases

![ComfyUI Screenshot](https://github.com/user-attachments/assets/7ccaf2c1-9b72-41ae-9a89-5688c94b7abe)
</div>

ComfyUI lets you design and execute advanced stable diffusion pipelines using a graph/nodes/flowchart based interface. Available on Windows, Linux, and macOS.

## Get Started

### Local

#### [Desktop Application](https://www.comfy.org/download)
- The easiest way to get started.
- Available on Windows & macOS.

#### [Windows Portable Package](#installing)
- Get the latest commits and completely portable.
- Available on Windows.

#### [Manual Install](#manual-install-windows-linux)
Supports all operating systems and GPU types (NVIDIA, AMD, Intel, Apple Silicon, Ascend).

### Cloud

#### [Comfy Cloud](https://www.comfy.org/cloud)
- Our official paid cloud version for those who can't afford local hardware.

## Examples
See what ComfyUI can do with the [newer template workflows](https://comfy.org/workflows) or old [example workflows](https://comfyanonymous.github.io/ComfyUI_examples/).

## Features
- Nodes/graph/flowchart interface to experiment and create complex Stable Diffusion workflows without needing to code anything.
- NOTE: There are many more models supported than the list below, if you want to see what is supported see our templates list inside ComfyUI.
- Image Models
   - SD1.x, SD2.x ([unCLIP](https://comfyanonymous.github.io/ComfyUI_examples/unclip/))
   - [SDXL](https://comfyanonymous.github.io/ComfyUI_examples/sdxl/), [SDXL Turbo](https://comfyanonymous.github.io/ComfyUI_examples/sdturbo/)
   - [Stable Cascade](https://comfyanonymous.github.io/ComfyUI_examples/stable_cascade/)
   - [SD3 and SD3.5](https://comfyanonymous.github.io/ComfyUI_examples/sd3/)
   - Pixart Alpha and Sigma
   - [AuraFlow](https://comfyanonymous.github.io/ComfyUI_examples/aura_flow/)
   - [HunyuanDiT](https://comfyanonymous.github.io/ComfyUI_examples/hunyuan_dit/)
   - [Flux](https://comfyanonymous.github.io/ComfyUI_examples/flux/)
   - [Lumina Image 2.0](https://comfyanonymous.github.io/ComfyUI_examples/lumina2/)
   - [HiDream](https://comfyanonymous.github.io/ComfyUI_examples/hidream/)
   - [Qwen Image](https://comfyanonymous.github.io/ComfyUI_examples/qwen_image/)
   - [Hunyuan Image 2.1](https://comfyanonymous.github.io/ComfyUI_examples/hunyuan_image/)
   - [Flux 2](https://comfyanonymous.github.io/ComfyUI_examples/flux2/)
   - [Z Image](https://comfyanonymous.github.io/ComfyUI_examples/z_image/)
- Image Editing Models
   - [Omnigen 2](https://comfyanonymous.github.io/ComfyUI_examples/omnigen/)
   - [Flux Kontext](https://comfyanonymous.github.io/ComfyUI_examples/flux/#flux-kontext-image-editing-model)
   - [HiDream E1.1](https://comfyanonymous.github.io/ComfyUI_examples/hidream/#hidream-e11)
   - [Qwen Image Edit](https://comfyanonymous.github.io/ComfyUI_examples/qwen_image/#edit-model)
- Video Models
   - [Stable Video Diffusion](https://comfyanonymous.github.io/ComfyUI_examples/video/)
   - [Mochi](https://comfyanonymous.github.io/ComfyUI_examples/mochi/)
   - [LTX-Video](https://comfyanonymous.github.io/ComfyUI_examples/ltxv/)
   - [Hunyuan Video](https://comfyanonymous.github.io/ComfyUI_examples/hunyuan_video/)
   - [Wan 2.1](https://comfyanonymous.github.io/ComfyUI_examples/wan/)
   - [Wan 2.2](https://comfyanonymous.github.io/ComfyUI_examples/wan22/)
   - [Hunyuan Video 1.5](https://docs.comfy.org/tutorials/video/hunyuan/hunyuan-video-1-5)
- Audio Models
   - [Stable Audio](https://comfyanonymous.github.io/ComfyUI_examples/audio/)
   - [ACE Step](https://comfyanonymous.github.io/ComfyUI_examples/audio/)
- 3D Models
   - [Hunyuan3D 2.0](https://docs.comfy.org/tutorials/3d/hunyuan3D-2)
- Asynchronous Queue system
- Many optimizations: Only re-executes the parts of the workflow that changes between executions.
- Smart memory management: can automatically run large models on GPUs with as low as 1GB vram with smart offloading.
- Works even if you don't have a GPU with: ```--cpu``` (slow)
- Can load ckpt and safetensors: All in one checkpoints or standalone diffusion models, VAEs and CLIP models.
- Safe loading of ckpt, pt, pth, etc.. files.
- Embeddings/Textual inversion
- [Loras (regular, locon and loha)](https://comfyanonymous.github.io/ComfyUI_examples/lora/)
- [Hypernetworks](https://comfyanonymous.github.io/ComfyUI_examples/hypernetworks/)
- Loading full workflows (with seeds) from generated PNG, WebP and FLAC files.
- Saving/Loading workflows as Json files.
- Nodes interface can be used to create complex workflows like one for [Hires fix](https://comfyanonymous.github.io/ComfyUI_examples/2_pass_txt2img/) or much more advanced ones.
- [Area Composition](https://comfyanonymous.github.io/ComfyUI_examples/area_composition/)
- [Inpainting](https://comfyanonymous.github.io/ComfyUI_examples/inpaint/) with both regular and inpainting models.
- [ControlNet and T2I-Adapter](https://comfyanonymous.github.io/ComfyUI_examples/controlnet/)
- [Upscale Models (ESRGAN, ESRGAN variants, SwinIR, Swin2SR, etc...)](https://comfyanonymous.github.io/ComfyUI_examples/upscale_models/)
- [GLIGEN](https://comfyanonymous.github.io/ComfyUI_examples/gligen/)
- [Model Merging](https://comfyanonymous.github.io/ComfyUI_examples/model_merging/)
- [LCM models and Loras](https://comfyanonymous.github.io/ComfyUI_examples/lcm/)
- Latent previews with [TAESD](#how-to-show-high-quality-previews)
- Works fully offline: core will never download anything unless you want to.
- Optional API nodes to use paid models from external providers through the online [Comfy API](https://docs.comfy.org/tutorials/api-nodes/overview) disable with: `--disable-api-nodes`
- [Config file](extra_model_paths.yaml.example) to set the search paths for models.

Workflow examples can be found on the [Examples page](https://comfyanonymous.github.io/ComfyUI_examples/)

## Release Process

ComfyUI follows a weekly release cycle targeting Monday but this regularly changes because of model releases or large changes to the codebase. There are three interconnected repositories:

1. **[ComfyUI Core](https://github.com/comfyanonymous/ComfyUI)**
   - Releases a new stable version (e.g., v0.7.0) roughly every week.
   - Starting from v0.4.0 patch versions will be used for fixes backported onto the current stable release.
   - Minor versions will be used for releases off the master branch.
   - Patch versions may still be used for releases on the master branch in cases where a backport would not make sense.
   - Commits outside of the stable release tags may be very unstable and break many custom nodes.
   - Serves as the foundation for the desktop release

2. **[ComfyUI Desktop](https://github.com/Comfy-Org/desktop)**
   - Builds a new release using the latest stable core version

3. **[ComfyUI Frontend](https://github.com/Comfy-Org/ComfyUI_frontend)**
   - Every 2+ weeks frontend updates are merged into the core repository
   - Features are frozen for the upcoming core release
   - Development continues for the next release cycle

## Shortcuts

| Keybind                            | Explanation                                                                                                        |
|------------------------------------|--------------------------------------------------------------------------------------------------------------------|
| `Ctrl` + `Enter`                      | Queue up current graph for generation                                                                              |
| `Ctrl` + `Shift` + `Enter`              | Queue up current graph as first for generation                                                                     |
| `Ctrl` + `Alt` + `Enter`                | Cancel current generation                                                                                          |
| `Ctrl` + `Z`/`Ctrl` + `Y`                 | Undo/Redo                                                                                                          |
| `Ctrl` + `S`                          | Save workflow                                                                                                      |
| `Ctrl` + `O`                          | Load workflow                                                                                                      |
| `Ctrl` + `A`                          | Select all nodes                                                                                                   |
| `Alt `+ `C`                           | Collapse/uncollapse selected nodes                                                                                 |
| `Ctrl` + `M`                          | Mute/unmute selected nodes                                                                                         |
| `Ctrl` + `B`                           | Bypass selected nodes (acts like the node was removed from the graph and the wires reconnected through)            |
| `Delete`/`Backspace`                   | Delete selected nodes                                                                                              |
| `Ctrl` + `Backspace`                   | Delete the current graph                                                                                           |
| `Space`                              | Move the canvas around when held and moving the cursor                                                             |
| `Ctrl`/`Shift` + `Click`                 | Add clicked node to selection                                                                                      |
| `Ctrl` + `C`/`Ctrl` + `V`                  | Copy and paste selected nodes (without maintaining connections to outputs of unselected nodes)                     |
| `Ctrl` + `C`/`Ctrl` + `Shift` + `V`          | Copy and paste selected nodes (maintaining connections from outputs of unselected nodes to inputs of pasted nodes) |
| `Shift` + `Drag`                       | Move multiple selected nodes at the same time                                                                      |
| `Ctrl` + `D`                           | Load default graph                                                                                                 |
| `Alt` + `+`                          | Canvas Zoom in                                                                                                     |
| `Alt` + `-`                          | Canvas Zoom out                                                                                                    |
| `Ctrl` + `Shift` + LMB + Vertical drag | Canvas Zoom in/out                                                                                                 |
| `P`                                  | Pin/Unpin selected nodes                                                                                           |
| `Ctrl` + `G`                           | Group selected nodes                                                                                               |
| `Q`                                 | Toggle visibility of the queue                                                                                     |
| `H`                                  | Toggle visibility of history                                                                                       |
| `R`                                  | Refresh graph                                                                                                      |
| `F`                                  | Show/Hide menu                                                                                                      |
| `.`                                  | Fit view to selection (Whole graph when nothing is selected)                                                        |
| Double-Click LMB                   | Open node quick search palette                                                                                     |
| `Shift` + Drag                       | Move multiple wires at once                                                                                        |
| `Ctrl` + `Alt` + LMB                   | Disconnect all wires from clicked slot                                                                             |

`Ctrl` can also be replaced with `Cmd` instead for macOS users

# Installing

## Windows Portable

There is a portable standalone build for Windows that should work for running on Nvidia GPUs or for running on your CPU only on the [releases page](https://github.com/comfyanonymous/ComfyUI/releases).

### [Direct link to download](https://github.com/comfyanonymous/ComfyUI/releases/latest/download/ComfyUI_windows_portable_nvidia.7z)

Simply download, extract with [7-Zip](https://7-zip.org) or with the windows explorer on recent windows versions and run. For smaller models you normally only need to put the checkpoints (the huge ckpt/safetensors files) in: ComfyUI\models\checkpoints but many of the larger models have multiple files. Make sure to follow the instructions to know which subfolder to put them in C
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
