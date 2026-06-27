# Technical System Context: opencv/opencv

**Repository URL:** https://github.com/opencv/opencv
**Primary Language:** C++
**Description:** Open Source Computer Vision Library

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE.md
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - workflows/
- .gitignore
- 3rdparty/
  - .gitattributes
  - cpufeatures/
  - dlpack/
  - fastcv/
  - ffmpeg/
  - flatbuffers/
  - include/
  - ippicv/
  - ittnotify/
  - libjasper/
  - libjpeg-turbo/
  - libjpeg/
  - libpng/
  - libspng/
  - libtiff/
  - libtim-vx/
  - libwebp/
  - openexr/
  - openjpeg/
  - orbbecsdk/
  - protobuf/
  - quirc/
  - readme.txt
  - tbb/
  - zlib-ng/
  - zlib/
- CMakeLists.txt
- CONTRIBUTING.md
- COPYRIGHT
- LICENSE
- README.md
- SECURITY.md
- apps/
  - CMakeLists.txt
  - annotation/
  - createsamples/
  - interactive-calibration/
  - model-diagnostics/
  - opencv_stitching_tool/
  - pattern-tools/
  - python_app_test.py
  - traincascade/
  - version/
  - visualisation/
- cmake/
  - FindCUDA.cmake
  - FindCUDA/
  - FindCUDNN.cmake
  - FindFlake8.cmake
  - FindONNX.cmake
  - FindOpenVX.cmake
  - FindPylint.cmake
  - FindVulkan.cmake
  - OpenCVBindingsPreprocessorDefinitions.cmake
  - OpenCVCRTLinkage.cmake
  - OpenCVCompilerDefenses.cmake
  - OpenCVCompilerOptimizations.cmake
  - OpenCVCompilerOptions.cmake
  - OpenCVDetectApacheAnt.cmake
  - OpenCVDetectCUDA.cmake
  - OpenCVDetectCUDALanguage.cmake
  - OpenCVDetectCUDAUtils.cmake
  - OpenCVDetectCXXCompiler.cmake
  - OpenCVDetectDLPack.cmake
  - OpenCVDetectDirectML.cmake
  - OpenCVDetectDirectX.cmake
  - OpenCVDetectFlatbuffers.cmake
  - OpenCVDetectHalide.cmake
  - OpenCVDetectInferenceEngine.cmake
  - OpenCVDetectOpenCL.cmake
  - OpenCVDetectPython.cmake
  - OpenCVDetectTBB.cmake
  - OpenCVDetectTrace.cmake
  - OpenCVDetectVTK.cmake
  - OpenCVDetectVulkan.cmake
  - OpenCVDetectWebNN.cmake
  - OpenCVDownload.cmake
  - OpenCVExtraTargets.cmake
  - OpenCVFindAVIF.cmake
  - OpenCVFindAtlas.cmake
  - OpenCVFindCANN.cmake
  - OpenCVFindFrameworks.cmake
  - OpenCVFindIPP.cmake
  - OpenCVFindIPPIW.cmake
  - OpenCVFindJPEGXL.cmake
  - OpenCVFindLAPACK.cmake
  - OpenCVFindLATEX.cmake
  - OpenCVFindLibsGUI.cmake
  - OpenCVFindLibsGrfmt.cmake
  - OpenCVFindLibsPerf.cmake
  - OpenCVFindLibsVideo.cmake
  - OpenCVFindMKL.cmake
  - OpenCVFindOpenBLAS.cmake
  - OpenCVFindOpenEXR.cmake
  - OpenCVFindProtobuf.cmake
  - OpenCVFindTIMVX.cmake
  - OpenCVFindVA.cmake
  - OpenCVFindWebP.cmake
  - OpenCVFindXimea.cmake
  - OpenCVGenABI.cmake
  - OpenCVGenAndroidMK.cmake
  - OpenCVGenConfig.cmake
  - OpenCVGenHeaders.cmake
  - OpenCVGenInfoPlist.cmake
  - OpenCVGenPkgconfig.cmake
  - OpenCVGenSetupVars.cmake
  - OpenCVInstallLayout.cmake
  - OpenCVMinDepVersions.cmake
  - OpenCVModule.cmake
  - OpenCVPCHSupport.cmake
  - OpenCVPackaging.cmake
  - OpenCVPluginStandalone.cmake
  - OpenCVPylint.cmake
  - OpenCVUtils.cmake
  - OpenCVVersion.cmake
  - android/
  - checks/
  - cl2cpp.cmake
  - copy_files.cmake
  - mirrors/
  - platforms/
  - templates/
  - vars/
- data/
  - CMakeLists.txt
  - haarcascades/
  - haarcascades_cuda/
  - hogcascades/
  - lbpcascades/
  - readme.txt
  - vec_files/
- doc/
  - CMakeLists.txt
  - Doxyfile.in
  - DoxygenLayout.xml
  - LICENSE_BSD.txt
  - LICENSE_CHANGE_NOTICE.txt
  - acircles_pattern.png
  - bodybg.png
  - charuco_board_pattern.png
  - disabled_doc_warnings.txt
  - faq.markdown
  - footer.html
  - header.html
  - images/
  - js_tutorials/
  - mymath.js
  - mymath.sty
  - opencv-logo-small.png
  - opencv-logo-white.png
  - opencv-logo.md
  - opencv-logo.png
  - opencv-logo2.png
  - opencv.bib
  - opencv.ico
  - opencv.jpg
  - pattern.png
  - py_tutorials/
  - root.markdown.in
  - stylesheet.css
  - tools/
  - tutorial-utils.js
  - tutorials/
- hal/
  - carotene/
  - fastcv/
  - ipp/
  - kleidicv/
  - ndsrvp/
  - openvx/
  - riscv-rvv/
- include/
  - CMakeLists.txt
  - opencv2/
- modules/
  - calib3d/
  - core/
  - dnn/
  - features2d/
  - flann/
  - gapi/
  - highgui/
  - imgcodecs/
  - imgproc/
  - java/
  - js/
  - ml/
  - objc/
  - objdetect/
  - photo/
  - python/
  - stitching/
  - ts/
  - video/
  - videoio/
  - world/
- platforms/
  - android/
  - apple/
  - ios/
  - js/
  - linux/
  - maven/
  - osx/
  - readme.txt
  - scripts/
  - semihosting/
  - wince/
  - winpack_dldt/
  - winrt/
- samples/
  - CMakeLists.example.in
  - CMakeLists.txt
  - _winpack_build_sample.cmd
  - _winpack_run_python_sample.cmd
  - android/
  - cpp/
  - data/
  - directx/
  - dnn/
  - gdb/
  - gpu/
  - hal/
  - install/
  - java/
  - opencl/
  - opengl/
  - openvx/
  - python/
  - samples_utils.cmake
  - semihosting/
  - swift/
  - sycl/
  - tapi/
  - va_intel/
  - winrt/
  - winrt_universal/
  - wp8/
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
## Contributing guidelines

All guidelines for contributing to the OpenCV repository can be found at [`How to contribute guideline`](https://github.com/opencv/opencv/wiki/How_to_contribute).

```

### Source: `README.md`
```markdown
## OpenCV: Open Source Computer Vision Library


### Resources

* Homepage: <https://opencv.org>
  * Courses: <https://opencv.org/courses>
* Docs: <https://docs.opencv.org/4.x/>
* Q&A forum: <https://forum.opencv.org>
  * previous forum (read only): <http://answers.opencv.org>
* Issue tracking: <https://github.com/opencv/opencv/issues>
* Additional OpenCV functionality: <https://github.com/opencv/opencv_contrib>
* Donate to OpenCV: <https://opencv.org/support/>


### Contributing

Please read the [contribution guidelines](https://github.com/opencv/opencv/wiki/How_to_contribute) before starting work on a pull request.

#### Summary of the guidelines:

* One pull request per issue;
* Choose the right base branch;
* Include tests and documentation;
* Clean up "oops" commits before submitting;
* Follow the [coding style guide](https://github.com/opencv/opencv/wiki/Coding_Style_Guide).

### Additional Resources

* [Submit your OpenCV-based project](https://form.jotform.com/233105358823151) for inclusion in Community Friday on opencv.org
* [Subscribe to the OpenCV YouTube Channel](http://youtube.com/@opencvofficial) featuring OpenCV Live, an hour-long streaming show
* [Follow OpenCV on LinkedIn](http://linkedin.com/company/opencv/) for daily posts showing the state-of-the-art in computer vision & AI
* [Apply to be an OpenCV Volunteer](https://form.jotform.com/232745316792159) to help organize events and online campaigns as well as amplify them
* [Follow OpenCV on Mastodon](http://mastodon.social/@opencv) in the Fediverse
* [Follow OpenCV on Twitter](https://twitter.com/opencvlive)
* [OpenCV.ai](https://opencv.ai): Computer Vision and AI development services from the OpenCV team.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
