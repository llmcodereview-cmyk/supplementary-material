# Technical System Context: mpv-player/mpv

**Repository URL:** https://github.com/mpv-player/mpv
**Primary Language:** C
**Description:** 🎥 Command line media player

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .editorconfig
- .editorconfig-checker.json
- .github/
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE
  - dependabot.yml
  - workflows/
- .gitignore
- .luacheckrc
- .pre-commit-config.yaml
- .swiftlint.yml
- Copyright
- DOCS/
  - client-api-changes.rst
  - compatibility.rst
  - compile-windows.md
  - contribute.md
  - edl-mpv.rst
  - encoding.rst
  - interface-changes.rst
  - interface-changes/
  - man/
  - mplayer-changes.rst
  - release-policy.md
  - tech-overview.txt
- LICENSE.GPL
- LICENSE.LGPL
- MPV_VERSION
- README.md
- RELEASE_NOTES
- SECURITY.md
- TOOLS/
  - docutils-wrapper.py
  - dylib_unhell.py
  - file2string.py
  - gen-fluent-glyphs.py
  - gen-interface-changes.py
  - gen-mpv-desktop.py
  - gen-osd-font.sh
  - idet.sh
  - lua/
  - macos-sdk-version.py
  - macos-swift-lib-directory.py
  - matroska.py
  - mpv-osd-symbols.sfdir/
  - mpv_identify.sh
  - osxbundle.py
  - osxbundle/
  - stats-conv.py
  - umpv
  - uncrustify.cfg
- audio/
  - aframe.c
  - aframe.h
  - chmap.c
  - chmap.h
  - chmap_avchannel.c
  - chmap_avchannel.h
  - chmap_sel.c
  - chmap_sel.h
  - decode/
  - filter/
  - fmt-conversion.c
  - fmt-conversion.h
  - format.c
  - format.h
  - out/
- ci/
  - build-common.sh
  - build-freebsd.sh
  - build-linux-old.sh
  - build-macos.sh
  - build-mingw64.sh
  - build-msys2.sh
  - build-openbsd.sh
  - build-tumbleweed.sh
  - build-win32.ps1
  - lint-commit-msg.py
- common/
  - av_common.c
  - av_common.h
  - av_log.c
  - av_log.h
  - codecs.c
  - codecs.h
  - common.c
  - common.h
  - encode.h
  - encode_lavc.c
  - encode_lavc.h
  - global.h
  - meson.build
  - msg.c
  - msg.h
  - msg_control.h
  - playlist.c
  - playlist.h
  - recorder.c
  - recorder.h
  - stats.c
  - stats.h
  - tags.c
  - tags.h
  - version.c
  - version.h.in
- demux/
  - cache.c
  - cache.h
  - codec_tags.c
  - codec_tags.h
  - cue.c
  - cue.h
  - demux.c
  - demux.h
  - demux_cue.c
  - demux_disc.c
  - demux_edl.c
  - demux_lavf.c
  - demux_libarchive.c
  - demux_mf.c
  - demux_mkv.c
  - demux_mkv_timeline.c
  - demux_mpv.c
  - demux_null.c
  - demux_playlist.c
  - demux_raw.c
  - demux_sbr.c
  - demux_timeline.c
  - ebml.c
  - ebml.h
  - matroska.h
  - packet.c
  - packet.h
  - packet_pool.c
  - packet_pool.h
  - stheader.h
  - timeline.c
  - timeline.h
- etc/
  - _mpv.zsh
  - builtin.conf
  - encoding-profiles.conf
  - input.conf
  - menu.conf
  - meson.build
  - mplayer-input.conf
  - mpv-gradient.svg
  - mpv-icon-8bit-128x128.png
  - mpv-icon-8bit-16x16.png
  - mpv-icon-8bit-32x32.png
  - mpv-icon-8bit-64x64.png
  - mpv-icon.ico
  - mpv-register.bat
  - mpv-symbolic.svg
  - mpv-unregister.bat
  - mpv.bash-completion
  - mpv.conf
  - mpv.desktop
  - mpv.fish
  - mpv.metainfo.xml
  - mpv.svg
  - powershell-completion.ps1
  - restore-old-bindings.conf
  - restore-osc-bindings.conf
- filters/
  - f_async_queue.c
  - f_async_queue.h
  - f_auto_filters.c
  - f_auto_filters.h
  - f_autoconvert.c
  - f_autoconvert.h
  - f_decoder_wrapper.c
  - f_decoder_wrapper.h
  - f_demux_in.c
  - f_demux_in.h
  - f_hwtransfer.c
  - f_hwtransfer.h
  - f_lavfi.c
  - f_lavfi.h
  - f_output_chain.c
  - f_output_chain.h
  - f_swresample.c
  - f_swresample.h
  - f_swscale.c
  - f_swscale.h
  - f_utils.c
  - f_utils.h
  - filter.c
  - filter.h
  - filter_internal.h
  - frame.c
  - frame.h
  - user_filters.c
  - user_filters.h
- fuzzers/
  - common.h
  - fuzzer_json.c
  - fuzzer_load.c
  - fuzzer_loadfile_direct.c
  - fuzzer_options_parser.c
  - fuzzer_set_property.c
  - meson.build
- include/
  - mpv/
- input/
  - cmd.c
  - cmd.h
  - dnd.c
  - dnd.h
  - event.c
  - event.h
  - input.c
  - input.h
  - ipc-dummy.c
  - ipc-unix.c
  - ipc-win.c
  - ipc.c
  - keycodes.c
  - keycodes.h
  - meson.build
  - sdl_gamepad.c
- meson.build
- meson.options
- misc/
  - bstr.c
  - bstr.h
  - charset_conv.c
  - charset_conv.h
  - codepoint_width.c
  - codepoint_width.h
  - ctype.h
  - dispatch.c
  - dispatch.h
  - hash.c
  - hash.h
  - io_utils.c
  - io_utils.h
  - jni.c
  - jni.h
  - json.c
  - json.h
  - language.c
  - language.h
  - lavc_compat.h
  - linked_list.h
  - mp_assert.h
  - natural_sort.c
  - natural_sort.h
  - node.c
  - node.h
  - path_utils.c
  - path_utils.h
  - random.c
  - random.h
  - rendezvous.c
  - rendezvous.h
  - thread_pool.c
  - thread_pool.h
  - thread_tools.c
  - thread_tools.h
- mpv_talloc.h
- options/
  - m_config.h
  - m_config_core.c
  - m_config_core.h
  - m_config_frontend.c
  - m_config_frontend.h
  - m_option.c
  - m_option.h
  - m_property.c
  - m_property.h
  - options.c
  - options.h
  - parse_commandline.c
  - parse_commandline.h
  - parse_configfile.c
  - parse_configfile.h
  - path.c
  - path.h
- osdep/
  - als-linux.c
  - als-voctrl.c
  - als.h
  - android/
  - compiler.h
  - dirent-win.h
  - endian.h
  - getpid.h
  - glob-win.c
  - io.c
  - io.h
  - language-mac.c
  - language-posix.c
  - language-win.c
  - mac/
  - main-fn-mac.c
  - main-fn-unix.c
  - main-fn-win.c
  - main-fn.h
  - mpv.exe.manifest
  - mpv.rc
  - path-darwin.c
  - path-mac.m
  - path-unix.c
  - path-uwp.c
  - path-win.c
  - path.h
  - poll_wrapper.c
  - poll_wrapper.h
  - strnlen.h
  - subprocess-dummy.c
  - subprocess-posix.c
  - subprocess-win.c
  - subprocess.c
  - subprocess.h
  - terminal-dummy.c
  - terminal-unix.c
  - terminal-win.c
  - terminal.h
  - threads-posix.c
  - threads-posix.h
  - threads-win32.h
  - threads.h
  - timer-darwin.c
  - timer-linux.c
  - timer-win32.c
  - timer.c
  - timer.h
  - utils-mac.c
  - utils-mac.h
  - w32_keyboard.c
  - w32_keyboard.h
  - w32_register.c
  - w32_register.h
  - win32-console-wrapper.c
  - win32/
  - windows_utils.c
  - windows_utils.h
- player/
  - audio.c
  - client.c
  - client.h
  - clipboard/
  - command.c
  - command.h
  - configfiles.c
  - core.h
  - external_files.c
  - external_files.h
  - javascript.c
  - javascript/
  - loadfile.c
  - lua.c
  - lua/
  - main.c
  - misc.c
  - osd.c
  - playloop.c
  - screenshot.c
  - screenshot.h
  - scripting.c
  - sub.c
  - video.c
- pyproject.toml
- stream/
  - cookies.c
  - cookies.h
  - dvb_tune.c
  - dvb_tune.h
  - dvbin.h
  - stream.c
  - stream.h
  - stream_avdevice.c
  - stream_bluray.c
  - stream_cb.c
  - stream_cdda.c
  - stream_concat.c
  - stream_dvb.c
  - stream_dvdnav.c
  - stream_edl.c
  - stream_file.c
  - stream_lavf.c
  - stream_libarchive.c
  - stream_libarchive.h
  - stream_memory.c
  - stream_mf.c
  - stream_mpv.c
  - stream_null.c
  - stream_slice.c
- sub/
  - ass_mp.c
  - ass_mp.h
  - dec_sub.c
  - dec_sub.h
  - draw_bmp.c
  - draw_bmp.h
  - filter_jsre.c
  - filter_regex.c
  - filter_sdh.c
  - img_convert.c
  - img_convert.h
  - lavc_conv.c
  - meson.build
  - osd.c
  - osd.h
  - osd_font.otf
  - osd_libass.c
  - osd_state.h
  - packer.c
  - packer.h
  - sd.h
  - sd_ass.c
  - sd_lavc.c
  - sd_sbr.c
- ta/
  - README
  - ta.c
  - ta.h
  - ta_talloc.c
  - ta_talloc.h
  - ta_utils.c
- test/
  - chmap.c
  - codepoint_width.c
  - format.c
  - gl_video.c
  - img_format.c
  - img_utils.c
  - img_utils.h
  - json.c
  - language.c
  - libmpv_common.h
  - libmpv_encode.c
  - libmpv_lifetime.c
  - libmpv_test_file_loading.c
  - libmpv_test_lavfi_complex.c
  - libmpv_test_options.c
  - libmpv_test_sdh_filter.c
  - libmpv_test_track_selection.c
  - linked_list.c
  - meson.build
  - paths.c
  - ref/
  - repack.c
  - samples/
  - scale_sws.c
  - scale_test.c
  - scale_test.h
  - scale_zimg.c
  - test_utils.c
  - test_utils.h
  - timer.c
- video/
  - csputils.c
  - csputils.h
  - cuda.c
  - d3d.c
  - d3d.h
  - decode/
  - drmprime.c
  - filter/
  - fmt-conversion.c
  - fmt-conversion.h
  - hwdec.c
  - hwdec.h
  - image_loader.c
  - image_loader.h
  - image_writer.c
  - image_writer.h
  - img_format.c
  - img_format.h
  - mp_image.c
  - mp_image.h
  - mp_image_pool.c
  - mp_image_pool.h
  - out/
  - repack.c
  - repack.h
  - sws_utils.c
  - sws_utils.h
  - vaapi.c
  - vaapi.h
  - vdpau.c
  - vdpau.h
  - vdpau_functions.inc
  - vdpau_mixer.c
  - vdpau_mixer.h
  - zimg.c
  - zimg.h
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[tool.ruff]
line-length = 100

[tool.ruff.lint]
select = [
    "F", # pyflakes
    "E", "W", # pycodestyle
    "N", # pep8-naming
    "UP", # pyupgrade
    "A", # flake8-builtins
    "Q", # flake8-quotes
    "COM", # flake8-commas
]

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
![mpv logo](https://raw.githubusercontent.com/mpv-player/mpv.io/master/source/images/mpv-logo-128.png)

# mpv


* [External links](#external-links)
* [Overview](#overview)
* [System requirements](#system-requirements)
* [Downloads](#downloads)
* [Changelog](#changelog)
* [Compilation](#compilation)
* [Release cycle](#release-cycle)
* [Bug reports](#bug-reports)
* [Contributing](#contributing)
* [License](#license)
* [Contact](#contact)


## External links


* [Wiki](https://github.com/mpv-player/mpv/wiki)
* [User Scripts](https://github.com/mpv-player/mpv/wiki/User-Scripts)
* [FAQ][FAQ]
* [Manual](https://mpv.io/manual/master/)


## Overview


**mpv** is a free (as in freedom) media player for the command line. It supports
a wide variety of media file formats, audio and video codecs, and subtitle types.

There is a [FAQ][FAQ].

Releases can be found on the [release list][releases].

## System requirements

- A not too ancient Linux (usually, only the latest releases of distributions
  are actively supported), Windows 10 1607 or later, or macOS 10.15 or later.
- A somewhat capable CPU. Hardware decoding might help if the CPU is too slow to
  decode video in realtime, but must be explicitly enabled with the `--hwdec`
  option.
- A not too crappy GPU. mpv's focus is not on power-efficient playback on
  embedded or integrated GPUs (for example, hardware decoding is not even
  enabled by default). Low power GPUs may cause issues like tearing, stutter,
  etc. On such GPUs, it's recommended to use `--profile=fast` for smooth playback.
  The main video output uses shaders for video rendering and scaling,
  rather than GPU fixed function hardware. On Windows, you might want to make
  sure the graphics drivers are current. In some cases, ancient fallback video
  output methods can help (such as `--vo=xv` on Linux), but this use is not
  recommended or supported.

mpv does not go out of its way to break on older hardware or old, unsupported
operating systems, but development is not done with them in mind. Keeping
compatibility with such setups is not guaranteed. If things work, consider it
a happy accident.

## Downloads


For semi-official builds and third-party packages please see
[mpv.io/installation](https://mpv.io/installation/).

## Changelog


There is no complete changelog; however, changes to the player core interface
are listed in the [interface changelog][interface-changes].

Changes to the C API are documented in the [client API changelog][api-changes].

The [release list][releases] has a summary of most of the important changes
on every release.

Changes to the default key bindings are indicated in
[restore-old-bindings.conf][restore-old-bindings].

Changes to the default OSC bindings are indicated in
[restore-osc-bindings.conf][restore-osc-bindings].

## Compilation


Compiling with full features requires development files for several
external libraries. Mpv requires [meson](https://mesonbuild.com/index.html)
to build. Meson can be obtained from your distro or PyPI.

After creating your build directory (e.g. `meson setup build`), you can view a list
of all the build options via `meson configure build`. You could also just simply
look at the `meson_options.txt` file. Logs are stored in `meson-logs` within
your build directory.

Example:

    meson setup build
    meson compile -C build
    meson install -C build

For libplacebo, meson can use a git check out as a subproject for a convenient
way to compile mpv if a sufficient libplacebo version is not easily available
in the build environment. It will be statically linked with mpv. Example:

    mkdir -p subprojects
    git clone https://code.videolan.org/videolan/libplacebo.git --depth=1 --recursive subprojects/libplacebo

Essential dependencies (incomplete list):

- gcc or clang
- X development headers (xlib, xrandr, xext, xscrnsaver, xpresent, libvdpau,
  libGL, GLX, EGL, xv, ...)
- Audio output development headers (libasound/ALSA, pulseaudio)
- FFmpeg libraries (libavutil libavcodec libavformat libswscale libavfilter
  and either libswresample or libavresample)
- libplacebo
- zlib
- iconv (normally provided by the system libc)
- libass (OSD, OSC, text subtitles)
- Lua (optional, required for the OSC pseudo-GUI and youtube-dl integration)
- libjpeg (optional, used for screenshots only)
- uchardet (optional, for subtitle charset detection)
- nvdec and vaapi libraries for hardware decoding on Linux (optional)

Libass dependencies (when building libass):

- gcc or clang, nasm on x86 and x86_64
- fribidi, freetype, fontconfig development headers (for libass)
- harfbuzz (required for correct rendering of combining characters, particularly
  for correct rendering of non-English text on macOS, and Arabic/Indic scripts on
  any platform)

FFmpeg dependencies (when building FFmpeg):

- gcc or clang, nasm on x86 and x86_64
- OpenSSL or GnuTLS (have to be explicitly enabled when compiling FFmpeg)
- libx264/libmp3lame/libfdk-aac if you want to use encoding (have to be
  explicitly enabled when compiling FFmpeg)
- For native DASH playback, FFmpeg needs to be built with --enable-libxml2
  (although there are security implications, and DASH support has lots of bugs).
- AV1 decoding support requires dav1d.
- For good nvidia support on Linux, make sure nv-codec-headers is installed
  and can be found by configure.

Most of the above libraries are available in suitable versions on normal
Linux distributions. For ease of compiling the latest git master of everything,
you may wish to use the separately available build wrapper ([mpv-build][mpv-build])
which first compiles FFmpeg libraries and libass, and then compiles the player
statically linked against those.

If you want to build a Windows binary, see [Windows compilation][windows_compilation].


## Release cycle

Once or twice a year, a release is cut off from the current development state
and is assigned a 0.X.0 version number. No further maintenance is done, except
in the event of security issues.

The goal of releases is to make Linux distributions happy. Linux distributions
are also expected to apply their own patches in case of bugs.

Releases other than the latest release are unsupported and unmaintained.

See the [release policy document][release-policy] for more information.

## Bug reports


Please use the [issue tracker][issue-tracker] provided by GitHub to send us bug
reports or feature requests. Follow the template's instructions or the issue
will likely be ignored or closed as invalid.

Questions can be asked in the [discussions][discussions] or on IRC (see
[Contact](#Contact) below).

## Contributing


Please read [contribute.md][contribute.md].

For small changes you can just send us pull requests through GitHub. For bigger
changes come and talk to us on IRC before you start working on them. It will
make code review easier for both parties later on.

You can check [the wiki](https://github.com/mpv-player/mpv/wiki/Stuff-to-do)
or the [issue tracker](https://github.com/mpv-player/mpv/issues?q=is%3Aopen+is%3Aissue+label%3Ameta%3Afeature-request)
for ideas on what you could contribute with.

## License

GPLv2 "or later" by default, LGPLv2.1 "or later" with `-Dgpl=false`.
See [details.](https://github.com/mpv-player/mpv/blob/master/Copyright)

## History

This software is based on the MPlayer project. Before mpv existed as a project,
the code base was briefly developed under the mplayer2 project. For details,
see the [FAQ][FAQ].

## Contact


Most activity happens on the IRC channel and the GitHub issue tracker.

- **GitHub issue tracker**: [issue tracker][issue-tracker] (report bugs here)
- **Discussions**: [discussions][discussions]
- **User IRC Channel**: `#mpv` on `irc.libera.chat`
- **Developer IRC Channel**: `#mpv-devel` on `irc.libera.chat`

[FAQ]: https://github.com/mpv-player/mpv/wiki/FAQ
[releases]: https://github.com/mpv-player/mpv/releases
[mpv-build]: https://github.com/mpv-player/mpv-build
[issue-tracker]:  https://github.com/mpv-player/mpv/issues
[discussions]: https://github.com/mpv-player/mpv/discussions
[release-policy]: https://github.com/mpv-player/mpv/blob/master/DOCS/release-policy.md
[windows_compilation]: https://github.com/mpv-player/mpv/blob/master/DOCS/compile-windows.md
[interface-changes]: https://github.com/mpv-player/mpv/blob/master/DOCS/interface-changes.rst
[api-changes]: https://github.com/mpv-player/mpv/blob/master/DOCS/client-api-changes.rst
[restore-old-bindings]: https://github.com/mpv-player/mpv/blob/master/etc/restore-old-bindings.conf
[restore-osc-bindings]: https://github.com/mpv-player/mpv/blob/master/etc/restore-osc-bindings.conf
[contribute.md]: https://github.com/mpv-player/mpv/blob/master/DOCS/contribute.md

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
