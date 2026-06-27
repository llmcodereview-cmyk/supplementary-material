# Technical System Context: micropython/micropython

**Repository URL:** https://github.com/micropython/micropython
**Primary Language:** C
**Description:** MicroPython - a lean and efficient Python implementation for microcontrollers and constrained systems

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - actions/
  - dependabot.yml
  - pull_request_template.md
  - workflows/
- .gitignore
- .gitmodules
- .pre-commit-config.yaml
- ACKNOWLEDGEMENTS
- CODECONVENTIONS.md
- CODEOFCONDUCT.md
- CONTRIBUTING.md
- LICENSE
- README.md
- docs/
  - Makefile
  - README.md
  - conf.py
  - develop/
  - differences/
  - esp32/
  - esp8266/
  - index.rst
  - library/
  - license.rst
  - make.bat
  - mimxrt/
  - pyboard/
  - readthedocs/
  - reference/
  - renesas-ra/
  - requirements.txt
  - rp2/
  - samd/
  - static/
  - templates/
  - unix/
  - wipy/
  - zephyr/
- drivers/
  - README.md
  - bus/
  - cc3100/
  - dht/
  - esp-hosted/
  - memory/
  - ninaw10/
- examples/
  - SDdatalogger/
  - accel_i2c.py
  - accellog.py
  - asmled.py
  - asmsum.py
  - bluetooth/
  - conwaylife.py
  - embedding/
  - hwapi/
  - ledangle.py
  - mandel.py
  - micropython.py
  - natmod/
  - network/
  - pyb.py
  - rp2/
  - switch.py
  - unix/
  - usb/
  - usercmodule/
- extmod/
  - asyncio/
  - axtls-include/
  - berkeley-db/
  - btstack/
  - cyw43_config_common.h
  - extmod.cmake
  - extmod.mk
  - font_petme128_8x8.h
  - libmetal/
  - littlefs-include/
  - lwip-include/
  - machine_adc.c
  - machine_adc_block.c
  - machine_bitstream.c
  - machine_can.c
  - machine_can.h
  - machine_can_port.h
  - machine_i2c.c
  - machine_i2c_target.c
  - machine_i2s.c
  - machine_mem.c
  - machine_pinbase.c
  - machine_pulse.c
  - machine_pwm.c
  - machine_signal.c
  - machine_spi.c
  - machine_timer.c
  - machine_uart.c
  - machine_usb_device.c
  - machine_wdt.c
  - mbedtls/
  - misc.h
  - modasyncio.c
  - modbinascii.c
  - modbluetooth.c
  - modbluetooth.h
  - modbtree.c
  - modcryptolib.c
  - moddeflate.c
  - modframebuf.c
  - modhashlib.c
  - modheapq.c
  - modjson.c
  - modlwip.c
  - modmachine.c
  - modmachine.h
  - modmarshal.c
  - modnetwork.c
  - modnetwork.h
  - modonewire.c
  - modopenamp.c
  - modopenamp.h
  - modopenamp_remoteproc.c
  - modopenamp_remoteproc.h
  - modopenamp_remoteproc_store.c
  - modos.c
  - modplatform.c
  - modplatform.h
  - modrandom.c
  - modre.c
  - modselect.c
  - modsocket.c
  - modtime.c
  - modtime.h
  - modtls_axtls.c
  - modtls_mbedtls.c
  - moductypes.c
  - modvfs.c
  - modwebrepl.c
  - modwebsocket.c
  - modwebsocket.h
  - mpbthci.c
  - mpbthci.h
  - network_cyw43.c
  - network_cyw43.h
  - network_esp_hosted.c
  - network_lwip.c
  - network_ninaw10.c
  - network_ppp_lwip.c
  - network_wiznet5k.c
  - nimble/
  - os_dupterm.c
  - vfs.c
  - vfs.h
  - vfs_blockdev.c
  - vfs_fat.c
  - vfs_fat.h
  - vfs_fat_diskio.c
  - vfs_fat_file.c
  - vfs_lfs.c
  - vfs_lfs.h
  - vfs_lfsx.c
  - vfs_lfsx_file.c
  - vfs_posix.c
  - vfs_posix.h
  - vfs_posix_file.c
  - vfs_reader.c
  - vfs_rom.c
  - vfs_rom.h
  - vfs_rom_file.c
  - virtpin.c
  - virtpin.h
- lib/
  - README.md
  - alif-security-toolkit
  - alif_ensemble-cmsis-dfp
  - arduino-lib
  - asf4
  - axtls
  - berkeley-db-1.xx
  - btstack
  - cmsis/
  - crypto-algorithms/
  - cyw43-driver
  - fsp
  - libffi
  - libhydrogen
  - libm/
  - libm_dbl/
  - libmetal
  - littlefs/
  - lwip
  - mbedtls
  - mbedtls_errors/
  - micropython-lib
  - mynewt-nimble
  - nrfx
  - nxp_driver
  - oofatfs/
  - open-amp
  - pico-sdk
  - protobuf-c
  - re1.5/
  - stm32lib
  - tinyusb
  - uzlib/
  - wiznet5k
- logo/
  - 1bit-logo.png
  - FONT-LICENSE.txt
  - logo.jpg
  - micropythonpowered-art.png
  - trans-logo.png
  - upython-with-micro.jpg
  - upython-with-micro.png
  - vector-logo-2-BW.svg
  - vector-logo-2.ico
  - vector-logo-2.png
  - vector-logo-3.png
  - vector-logo-R2000.dxf
  - vector-logo-inkscape_master.svg
  - vector-logo.svg
  - vector-text-R2000.dxf
  - vector-text.svg
- mpy-cross/
  - Makefile
  - README.md
  - gccollect.c
  - main.c
  - mpconfigport.h
  - mphalport.h
  - mpy-cross.vcxproj
  - mpy_cross/
  - qstrdefsport.h
- ports/
  - alif/
  - bare-arm/
  - cc3200/
  - embed/
  - esp32/
  - esp8266/
  - mimxrt/
  - minimal/
  - nrf/
  - pic16bit/
  - powerpc/
  - qemu/
  - renesas-ra/
  - rp2/
  - samd/
  - stm32/
  - unix/
  - webassembly/
  - windows/
  - zephyr/
- py/
  - argcheck.c
  - asmarm.c
  - asmarm.h
  - asmbase.c
  - asmbase.h
  - asmrv32.c
  - asmrv32.h
  - asmthumb.c
  - asmthumb.h
  - asmx64.c
  - asmx64.h
  - asmx86.c
  - asmx86.h
  - asmxtensa.c
  - asmxtensa.h
  - bc.c
  - bc.h
  - bc0.h
  - binary.c
  - binary.h
  - builtin.h
  - builtinevex.c
  - builtinhelp.c
  - builtinimport.c
  - compile.c
  - compile.h
  - cstack.c
  - cstack.h
  - dynruntime.h
  - dynruntime.mk
  - emit.h
  - emitbc.c
  - emitcommon.c
  - emitglue.c
  - emitglue.h
  - emitinlinerv32.c
  - emitinlinethumb.c
  - emitinlinextensa.c
  - emitnarm.c
  - emitnative.c
  - emitndebug.c
  - emitnrv32.c
  - emitnthumb.c
  - emitnx64.c
  - emitnx86.c
  - emitnxtensa.c
  - emitnxtensawin.c
  - formatfloat.c
  - formatfloat.h
  - frozenmod.c
  - frozenmod.h
  - gc.c
  - gc.h
  - grammar.h
  - lexer.c
  - lexer.h
  - make_root_pointers.py
  - makecompresseddata.py
  - makemoduledefs.py
  - makeqstrdata.py
  - makeqstrdefs.py
  - makeversionhdr.py
  - malloc.c
  - map.c
  - misc.h
  - mkenv.mk
  - mkrules.cmake
  - mkrules.mk
  - modarray.c
  - modbuiltins.c
  - modcmath.c
  - modcollections.c
  - moderrno.c
  - modgc.c
  - modio.c
  - modmath.c
  - modmicropython.c
  - modstring.c
  - modstruct.c
  - modsys.c
  - modthread.c
  - modweakref.c
  - mpconfig.h
  - mperrno.h
  - mphal.h
  - mpprint.c
  - mpprint.h
  - mpstate.c
  - mpstate.h
  - mpthread.h
  - mpz.c
  - mpz.h
  - nativeglue.c
  - nativeglue.h
  - nlr.c
  - nlr.h
  - nlraarch64.c
  - nlrmips.c
  - nlrpowerpc.c
  - nlrrv32.c
  - nlrrv64.c
  - nlrsetjmp.c
  - nlrthumb.c
  - nlrx64.c
  - nlrx86.c
  - nlrxtensa.c
  - obj.c
  - obj.h
  - objarray.c
  - objarray.h
  - objattrtuple.c
  - objbool.c
  - objboundmeth.c
  - objcell.c
  - objclosure.c
  - objcode.c
  - objcode.h
  - objcomplex.c
  - objdeque.c
  - objdict.c
  - objenumerate.c
  - objexcept.c
  - objexcept.h
  - objfilter.c
  - objfloat.c
  - objfun.c
  - objfun.h
  - objgenerator.c
  - objgenerator.h
  - objgetitemiter.c
  - objint.c
  - objint.h
  - objint_longlong.c
  - objint_mpz.c
  - objlist.c
  - objlist.h
  - objmap.c
  - objmodule.c
  - objmodule.h
  - objnamedtuple.c
  - objnamedtuple.h
  - objnone.c
  - objobject.c
  - objpolyiter.c
  - objproperty.c
  - objrange.c
  - objreversed.c
  - objringio.c
  - objset.c
  - objsingleton.c
  - objslice.c
  - objstr.c
  - objstr.h
  - objstringio.c
  - objstringio.h
  - objstrunicode.c
  - objtemplate.c
  - objtuple.c
  - objtuple.h
  - objtype.c
  - objtype.h
  - objzip.c
  - opmethods.c
  - pairheap.c
  - pairheap.h
  - parse.c
  - parse.h
  - parsenum.c
  - parsenum.h
  - parsenumbase.c
  - parsenumbase.h
  - persistentcode.c
  - persistentcode.h
  - profile.c
  - profile.h
  - py.cmake
  - py.mk
  - pystack.c
  - pystack.h
  - qstr.c
  - qstr.h
  - qstrdefs.h
  - reader.c
  - reader.h
  - repl.c
  - repl.h
  - ringbuf.c
  - ringbuf.h
  - runtime.c
  - runtime.h
  - runtime0.h
  - runtime_utils.c
  - scheduler.c
  - scope.c
  - scope.h
  - sequence.c
  - showbc.c
  - smallint.c
  - smallint.h
  - stackctrl.c
  - stackctrl.h
  - stream.c
  - stream.h
  - unicode.c
  - unicode.h
  - usermod.cmake
  - verbose.mk
  - vm.c
  - vmentrytable.h
  - vstr.c
  - warning.c
- pyproject.toml
- shared/
  - README.md
  - libc/
  - memzip/
  - netutils/
  - readline/
  - runtime/
  - timeutils/
  - tinyusb/
- tests/
  - README.md
  - assets/
  - basics/
  - cmdline/
  - cpydiff/
  - extmod/
  - extmod_hardware/
  - feature_check/
  - float/
  - import/
  - inlineasm/
  - internal_bench/
  - io/
  - jni/
  - micropython/
  - misc/
  - multi_bluetooth/
  - multi_espnow/
  - multi_extmod/
  - multi_net/
  - multi_pyb_can/
  - multi_wlan/
  - net_hosted/
  - net_inet/
  - perf_bench/
  - ports/
  - run-internalbench.py
  - run-multitests.py
  - run-natmodtests.py
  - run-perfbench.py
  - run-tests.py
  - serial_test.py
  - stress/
  - target_wiring/
  - test_utils.py
  - thread/
  - unicode/
- tools/
  - .gitattributes
  - ar_util.py
  - autobuild/
  - boardgen.py
  - cc1
  - ci.sh
  - codeformat.py
  - codestats.sh
  - dfu.py
  - file2h.py
  - gen-changelog.sh
  - gen-cpydiff.py
  - hci_trace_to_pcap.py
  - insert-usb-ids.py
  - make_pinout_diagram/
  - makemanifest.py
  - manifestfile.py
  - metrics.py
  - mpremote/
  - mpy-tool.py
  - mpy_bin2res.py
  - mpy_cross_all.py
  - mpy_ld.py
  - pyboard.py
  - pydfu.py
  - uf2conv.py
  - uf2families.json
  - uncrustify.cfg
  - verifygitlog.py
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[tool.codespell]
count = ""
ignore-regex = '\b[A-Z]{3}\b'
ignore-words-list = "ans,asend,deques,dout,emac,extint,hsi,iput,mis,notin,numer,ser,shft,som,synopsys,technic,ure,curren"
quiet-level = 3
skip = """
*/build*,\
./.git,\
./drivers/cc3100,\
./lib,\
./ports/cc3200/FreeRTOS,\
./ports/cc3200/bootmgr/sl,\
./ports/cc3200/hal,\
./ports/cc3200/simplelink,\
./ports/cc3200/telnet,\
./ports/esp32/managed_components,\
./ports/nrf/drivers/bluetooth/s1*,\
./ports/stm32/usbhost,\
./tests,\
ACKNOWLEDGEMENTS,\
"""

[tool.ruff]
# Exclude third-party code from linting and formatting
extend-exclude = [
  "lib",
  "esp-idf",
  "pico-sdk",
  "emsdk",
  "tests/cpydiff/syntax_assign_expr.py" # intentionally incorrect CPython code
]
# Include Python source files that don't end with .py
extend-include = ["tools/cc1"]
line-length = 99
target-version = "py38"

[tool.ruff.lint]
exclude = [  # Ruff finds Python SyntaxError in these files
  "tests/basics/string_module_tstring.py",
  "tests/basics/string_tstring_basic.py",
  "tests/basics/string_tstring_basic1.py",
  "tests/basics/string_tstring_constructor.py",
  "tests/basics/string_tstring_errors1.py",
  "tests/basics/string_tstring_format1.py",
  "tests/basics/string_tstring_interpolation1.py",
  "tests/basics/string_tstring_operations.py",
  "tests/basics/string_tstring_parser1.py",
  "tests/cmdline/cmd_compile_only_error.py",
  "tests/cmdline/repl_autocomplete.py",
  "tests/cmdline/repl_autocomplete_underscore.py",
  "tests/cmdline/repl_autoindent.py",
  "tests/cmdline/repl_basic.py",
  "tests/cmdline/repl_cont.py",
  "tests/cmdline/repl_emacs_keys.py",
  "tests/cmdline/repl_paste.py",
  "tests/cmdline/repl_words_move.py",
  "tests/feature_check/repl_emacs_check.py",
  "tests/feature_check/repl_words_move_check.py",
  "tests/feature_check/tstring.py",
  "tests/micropython/heapalloc_fail_tstring.py",
  "tests/micropython/viper_args.py",
]
extend-select = ["C9", "PLC"]
extend-ignore = [
  "E401",
  "E402",
  "E722",
  "E731",
  "E741",
  "F401",
  "F403",
  "F405",
  "PLC0206",
  "PLC0415", # conditional imports are common in MicroPython
]
mccabe.max-complexity = 40

[tool.ruff.lint.per-file-ignores]
# Exclude all tests from linting.
"tests/**/*.py" = ["ALL"]
"ports/cc3200/tools/uniflash.py" = ["E711"]
# manifest.py files are evaluated with some global names pre-defined
"**/manifest.py" = ["F821"]
"ports/**/boards/**/manifest_*.py" = ["F821"]
# Uses assignment expressions.
"tests/cpydiff/syntax_assign_expr.py" = ["F821"]

[tool.ruff.format]
# Exclude third-party code, and exclude the following tests:
#   basics: needs careful attention before applying automatic formatting
#   repl_: not real python files
#   tstring: ruff does not support template strings
#   viper_args: uses f(*)
exclude = [
  "tests/basics/*.py",
  "tests/*/repl_*.py",
  "tests/cmdline/cmd_compile_only_error.py",
  "tests/feature_check/tstring.py",
  "tests/micropython/heapalloc_fail_tstring.py",
  "tests/micropython/test_normalize_newlines.py",
  "tests/micropython/viper_args.py",
]

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
When reporting an issue and especially submitting a pull request, please
make sure that you are acquainted with Contributor Guidelines:

https://github.com/micropython/micropython/wiki/ContributorGuidelines

as well as the Code Conventions, which includes details of how to commit:

https://github.com/micropython/micropython/blob/master/CODECONVENTIONS.md

```

### Source: `README.md`
```markdown
[![Unix CI badge](https://github.com/micropython/micropython/actions/workflows/ports_unix.yml/badge.svg)](https://github.com/micropython/micropython/actions?query=branch%3Amaster+event%3Apush) [![STM32 CI badge](https://github.com/micropython/micropython/actions/workflows/ports_stm32.yml/badge.svg)](https://github.com/micropython/micropython/actions?query=branch%3Amaster+event%3Apush) [![Docs CI badge](https://github.com/micropython/micropython/actions/workflows/docs.yml/badge.svg)](https://docs.micropython.org/) [![codecov](https://codecov.io/gh/micropython/micropython/branch/master/graph/badge.svg?token=I92PfD05sD)](https://codecov.io/gh/micropython/micropython)

The MicroPython project
=======================
<p align="center">
  <img src="https://raw.githubusercontent.com/micropython/micropython/master/logo/upython-with-micro.jpg" alt="MicroPython Logo"/>
</p>

This is the MicroPython project, an implementation of Python 3.x for
microcontrollers, embedded systems and other constrained platforms.
You can find the official website at [micropython.org](http://www.micropython.org).

MicroPython implements the entire Python 3.4 syntax (including exceptions,
`with`, `yield from`, etc., and additionally `async`/`await` keywords from
Python 3.5 and some select features from later versions). The following core
datatypes are provided: `str`(including basic Unicode support), `bytes`,
`bytearray`, `tuple`, `list`, `dict`, `set`, `frozenset`, `array.array`,
`collections.namedtuple`, classes and instances. Builtin modules include
`os`, `sys`, `time`, `re`, and `struct`, etc. Some ports have support for
`_thread` module (multithreading), `socket` and `ssl` for networking, and
`asyncio`. Note that only a subset of Python 3 functionality is implemented
for the data types and modules.

MicroPython can execute scripts in textual source form (.py files) or from
precompiled bytecode (.mpy files), in both cases either from an on-device
filesystem or "frozen" into the MicroPython executable.

MicroPython also provides a set of MicroPython-specific modules to access
hardware-specific functionality and peripherals such as GPIO, Timers, ADC,
DAC, PWM, SPI, I2C, CAN, Bluetooth, and USB.

Getting started
---------------

See the [online documentation](https://docs.micropython.org/) for the API
reference and information about using MicroPython and information about how
it is implemented.

We use [GitHub Discussions](https://github.com/micropython/micropython/discussions)
as our forum, and [Discord](https://discord.gg/RB8HZSAExQ) for chat. These
are great places to ask questions and advice from the community or to discuss your
MicroPython-based projects.

For bugs and feature requests, please [raise an issue](https://github.com/micropython/micropython/issues/new/choose)
and follow the templates there.

For information about the [MicroPython pyboard](https://store.micropython.org/pyb-features),
the officially supported board from the
[original Kickstarter campaign](https://www.kickstarter.com/projects/214379695/micro-python-python-for-microcontrollers),
see the [schematics and pinouts](http://github.com/micropython/pyboard) and
[documentation](https://docs.micropython.org/en/latest/pyboard/quickref.html).

MicroPython design values
-------------------------

"Perfection is achieved, not when there is nothing more to add, but when there
is nothing left to take away." ―- Antoine de Saint-Exupéry.

For its design and implementation, MicroPython aims to follow a set of values.
Although not a strict set of rules, these values and principles serve as a
useful guide for new and seasoned contributors, as well as maintainers.

MicroPython is at heart a combination of "Micro" and "Python": it's about
resource constrained systems running the Python programming language.  Both of
these concepts balance off against each other in all parts of MicroPython's
design and implementation.

The key concepts that focus the development of MicroPython are:
- Minimalism: do lots with little.
- Efficiency: engineering, build, execution, storage, power consumption.
- Consistency: the whole system feels like it was designed at once.

When using MicroPython, the Python language is used as the human interface to a
system, giving fine control over the entities attached to that system.
In a hardware setting, MicroPython aims to give the user a bare-metal feeling:
one should feel like they have complete control over the system, with very
little between the programmer and the physical world.

MicroPython recognises that systems can be very complex.  The existing Python
libraries in combination with the MicroPython-specific libraries provide a
user-friendly way to harness the complexity of a system.

Python language compatibility is very important to MicroPython, and at first
glance MicroPython should look just like regular Python.  In the first instance,
most Python scripts should run unchanged on MicroPython, even on devices with very
tight resources.  Beyond that, there are ways to extend MicroPython if needed to
better match Python.  The provided built-in modules are an efficient subset of
the corresponding Python ones, without duplication of functionality, and allow
extension in Python if needed.

Contributing
------------

MicroPython is an open-source project and welcomes contributions. To be
productive, please be sure to follow the
[Contributors' Guidelines](https://github.com/micropython/micropython/wiki/ContributorGuidelines)
and the [Code Conventions](https://github.com/micropython/micropython/blob/master/CODECONVENTIONS.md).
Note that MicroPython is licenced under the MIT license, and all contributions
should follow this license.

About this repository
---------------------

This repository contains the following components:
- [py/](py/) -- the core Python implementation, including compiler, runtime, and
  core library.
- [mpy-cross/](mpy-cross/) -- the MicroPython cross-compiler which is used to turn scripts
  into precompiled bytecode.
- [ports/](ports/) -- platform-specific code for the various ports and architectures that MicroPython runs on.
- [lib/](lib/) -- submodules for external dependencies.
- [tests/](tests/) -- test framework and test scripts.
- [docs/](docs/) -- user documentation in Sphinx reStructuredText format. This is used to generate the [online documentation](http://docs.micropython.org).
- [extmod/](extmod/) -- additional (non-core) modules implemented in C.
- [tools/](tools/) -- various tools, including the pyboard.py module.
- [examples/](examples/) -- a few example Python scripts.

"make" is used to build the components, or "gmake" on BSD-based systems.
You will also need bash, gcc, and Python 3.3+ available as the command `python3`.
Some ports (rp2 and esp32) additionally use CMake.

Supported platforms & architectures
-----------------------------------

MicroPython runs on a wide range of microcontrollers, as well as on Unix-like
(including Linux, BSD, macOS, WSL) and Windows systems.

Microcontroller targets can be as small as 256kiB flash + 16kiB RAM, although
devices with at least 512kiB flash + 128kiB RAM allow a much more
full-featured experience.

The [Unix](ports/unix) and [Windows](ports/windows) ports allow both
development and testing of MicroPython itself, as well as providing
lightweight alternative to CPython on these platforms (in particular on
embedded Linux systems).

Over twenty different MicroPython ports are provided in this repository,
split across three
[MicroPython Support Tiers](https://docs.micropython.org/en/latest/develop/support_tiers.html).

Tier 1 Ports
============

👑 Ports in [Tier 1](https://docs.micropython.org/en/latest/develop/support_tiers.html)
are mature and have the most active development, support and testing:

| Port                     | Target                                                                                 | Quick Reference                                                      |
|--------------------------|----------------------------------------------------------------------------------------|----------------------------------------------------------------------|
| [esp32](ports/esp32)*    | Espressif ESP32 SoCs (ESP32, ESP32S2, ESP32S3, ESP32C3, ESP32C6)                       | [here](https://docs.micropython.org/en/latest/esp32/quickref.html)   |
| [mimxrt](ports/mimxrt)   | NXP m.iMX RT                                                                           | [here](https://docs.micropython.org/en/latest/mimxrt/quickref.html)  |
| [rp2](ports/rp2)         | Raspberry Pi RP2040 and RP2350                                                         | [here](https://docs.micropython.org/en/latest/rp2/quickref.html)     |
| [samd](ports/samd)       | Microchip (formerly Atmel) SAMD21 and SAMD51                                           | [here](https://docs.micropython.org/en/latest/samd/quickref.html)    |
| [stm32](ports/stm32)     | STMicroelectronics STM32 MCUs (F0, F4, F7, G0, G4, H5, H7, L0, L1, L4, N6, WB, WL)     | [here](https://docs.micropython.org/en/latest/pyboard/quickref.html) |
| [unix](ports/unix)       | Linux, BSD, macOS, WSL                                                                 | [here](https://docs.micropython.org/en/latest/unix/quickref.html)    |
| [windows](ports/windows) | Microsoft Windows                                                                      | [here](https://docs.micropython.org/en/latest/unix/quickref.html)    |

An asterisk indicates that the port has ongoing financial support from the vendor.

Tier 2 Ports
============

✔ Ports in [Tier 2](https://docs.micropython.org/en/latest/develop/support_tiers.html)
are less mature and less actively developed and tested than Tier 1, but
still fully supported:

| Port                             | Target                                                      | Quick Reference                                                         |
|----------------------------------|-------------------------------------------------------------|-------------------------------------------------------------------------|
| [alif](ports/alif)               | Alif Semiconductor Ensemble MCUs (E3, E7)                   |                                                                         |
| [embed](ports/embed)             | Generates a set of .c/.h files for embedding into a project |                                                                         |
| [nrf](ports/nrf)                 | Nordic Semiconductor nRF51 and nRF52                        |                                                                         |
| [renesas-ra](ports/renesas-ra)   | Renesas RA family                                           | [here](https://docs.micropython.org/en/latest/renesas-ra/quickref.html) |
| [webassembly](ports/webassembly) | Emscripten port targeting browsers and NodeJS               |                                                                         |
| [zephyr](ports/zephyr)           | Zephyr RTOS                                                 | [here](https://docs.micropython.org/en/latest/zephyr/quickref.html)     |

Tier 3 Ports
============

Ports in [Tier 3](https://docs.micropython.org/en/latest/develop/support_tiers.html)
are built in CI but not regularly tested by the MicroPython maintainers:

| Port                       | Target                                                            | Quick Reference                                                         |
|----------------------------|-------------------------------------------------------------------|-------------------------------------------------------------------------|
| [cc3200](ports/cc3200)     | Texas Instruments CC3200                                          | [For WiPy](https://docs.micropython.org/en/latest/wipy/quickref.html)   |
| [esp8266](ports/esp8266)   | Espressif ESP8266 SoC                                             | [here](https://docs.micropython.org/en/latest/esp8266/quickref.html)    |
| [pic16bit](ports/pic16bit) | Microchip PIC 16-bit                                              |                                                                         |
| [powerpc](ports/powerpc)   | IBM PowerPC (including Microwatt)                                 |                                                                         |

Additional Ports
================

In addition to the above there is a Tier M containing ports that are used
primarily for maintenance, development and testing:

- The ["bare-arm"](ports/bare-arm) port is an example of the absolute minimum
  configuration that still includes the compiler, and is used to keep track
  of the code size of the core runtime and VM.

- The ["minimal"](ports/minimal) port provides an example of a very basic
  MicroPython port and can be compiled as both a standalone Linux binary as
  well as for ARM Cortex-M4. Start with this if you want to port MicroPython
  to another microcontroller.

- The [qemu](ports/qemu) port is a QEMU-based emulated target for Cortex-A,
  Cortex-M, RISC-V 32-bit and RISC-V 64-bit architectures.

The MicroPython cross-compiler, mpy-cross
-----------------------------------------

Most ports require the [MicroPython cross-compiler](mpy-cross) to be built
first.  This program, called mpy-cross, is used to pre-compile Python scripts
to .mpy files which can then be included (frozen) into the
firmware/executable for a port.  To build mpy-cross use:

    $ cd mpy-cross
    $ make

External dependencies
---------------------

The core MicroPython VM and runtime has no external dependencies, but a given
port might depend on third-party drivers or vendor HALs. This repository
includes [several submodules](lib/) linking to these external dependencies.
Before compiling a given port, use

    $ cd ports/name
    $ make submodules

to ensure that all required submodules are initialised.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
