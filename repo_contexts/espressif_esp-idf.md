# Technical System Context: espressif/esp-idf

**Repository URL:** https://github.com/espressif/esp-idf
**Primary Language:** C
**Description:** Espressif IoT Development Framework. Official development framework for Espressif SoCs.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .codespellrc
- .editorconfig
- .github/
  - ISSUE_TEMPLATE/
  - workflows/
- .gitignore
- .gitlab-ci.yml
- .gitlab/
  - CODEOWNERS
  - ci/
  - merge_request_templates/
- .gitmodules
- .idf_build_apps.toml
- .idf_ci.toml
- .mypy.ini
- .pre-commit-config.yaml
- .shellcheckrc
- .vale.ini
- CMakeLists.txt
- COMPATIBILITY.md
- COMPATIBILITY_CN.md
- CONTRIBUTING.md
- Kconfig
- LICENSE
- README.md
- README_CN.md
- ROADMAP.md
- ROADMAP_CN.md
- SECURITY.md
- SUPPORT_POLICY.md
- SUPPORT_POLICY_CN.md
- add_path.sh
- components/
  - README.md
  - app_trace/
  - app_update/
  - bootloader/
  - bootloader_support/
  - bt/
  - cmock/
  - console/
  - cxx/
  - driver/
  - efuse/
  - esp-tls/
  - esp_adc/
  - esp_app_format/
  - esp_asrc_adapter/
  - esp_blockdev/
  - esp_blockdev_util/
  - esp_bootloader_format/
  - esp_coex/
  - esp_common/
  - esp_driver_ana_cmpr/
  - esp_driver_bitscrambler/
  - esp_driver_cam/
  - esp_driver_cordic/
  - esp_driver_dac/
  - esp_driver_dma/
  - esp_driver_gpio/
  - esp_driver_gptimer/
  - esp_driver_i2c/
  - esp_driver_i2s/
  - esp_driver_i3c/
  - esp_driver_isp/
  - esp_driver_jpeg/
  - esp_driver_ledc/
  - esp_driver_mcpwm/
  - esp_driver_parlio/
  - esp_driver_pcnt/
  - esp_driver_ppa/
  - esp_driver_rmt/
  - esp_driver_sd_intf/
  - esp_driver_sdio/
  - esp_driver_sdm/
  - esp_driver_sdmmc/
  - esp_driver_sdspi/
  - esp_driver_spi/
  - esp_driver_touch_sens/
  - esp_driver_tsens/
  - esp_driver_twai/
  - esp_driver_uart/
  - esp_driver_usb_serial_jtag/
  - esp_eth/
  - esp_event/
  - esp_gdbstub/
  - esp_hal_ana_cmpr/
  - esp_hal_ana_conv/
  - esp_hal_asrc/
  - esp_hal_cam/
  - esp_hal_clock/
  - esp_hal_cordic/
  - esp_hal_dma/
  - esp_hal_emac/
  - esp_hal_gpio/
  - esp_hal_gpspi/
  - esp_hal_i2c/
  - esp_hal_i2s/
  - esp_hal_i3c/
  - esp_hal_ieee802154/
  - esp_hal_jpeg/
  - esp_hal_lcd/
  - esp_hal_ledc/
  - esp_hal_mcpwm/
  - esp_hal_mspi/
  - esp_hal_parlio/
  - esp_hal_pcnt/
  - esp_hal_pmu/
  - esp_hal_ppa/
  - esp_hal_regi2c/
  - esp_hal_rmt/
  - esp_hal_rtc_timer/
  - esp_hal_sd/
  - esp_hal_security/
  - esp_hal_systimer/
  - esp_hal_timg/
  - esp_hal_touch_sens/
  - esp_hal_twai/
  - esp_hal_uart/
  - esp_hal_usb/
  - esp_hal_wdt/
  - esp_hid/
  - esp_http_client/
  - esp_http_server/
  - esp_https_ota/
  - esp_https_server/
  - esp_hw_support/
  - esp_lcd/
  - esp_libc/
  - esp_local_ctrl/
  - esp_mm/
  - esp_netif/
  - esp_netif_stack/
  - esp_partition/
  - esp_phy/
  - esp_pm/
  - esp_psram/
  - esp_ringbuf/
  - esp_rom/
  - esp_security/
  - esp_stdio/
  - esp_system/
  - esp_tee/
  - esp_timer/
  - esp_trace/
  - esp_usb_cdc_rom_console/
  - esp_wifi/
  - espcoredump/
  - esptool_py/
  - fatfs/
  - freertos/
  - hal/
  - heap/
  - http_parser/
  - idf_test/
  - ieee802154/
  - linux/
  - log/
  - lwip/
  - mbedtls/
  - nvs_flash/
  - nvs_sec_provider/
  - openthread/
  - partition_table/
  - perfmon/
  - protobuf-c/
  - protocomm/
  - pthread/
  - riscv/
  - rt/
  - sdmmc/
  - soc/
  - spi_flash/
  - spiffs/
  - tcp_transport/
  - ulp/
  - unity/
  - vfs/
  - wear_levelling/
  - wpa_supplicant/
  - xtensa/
- conftest.py
- docs/
  - README.md
  - README_CN.md
  - TEMPLATE_EXAMPLE_README.md
  - _static/
  - check_lang_folder_sync.sh
  - component_info_ignore_file.txt
  - conf_common.py
  - docs_not_updated/
  - doxygen-known-warnings.txt
  - doxygen/
  - en/
  - page_redirects.txt
  - sphinx-known-warnings.txt
  - zh_CN/
- examples/
  - README.md
  - bluetooth/
  - build_system/
  - common_components/
  - custom_bootloader/
  - cxx/
  - ethernet/
  - get-started/
  - ieee802154/
  - lowpower/
  - mesh/
  - network/
  - openthread/
  - peripherals/
  - phy/
  - protocols/
  - security/
  - storage/
  - system/
  - wifi/
  - zigbee/
- export.bat
- export.fish
- export.ps1
- export.sh
- install.bat
- install.fish
- install.ps1
- install.sh
- pytest.ini
- ruff.toml
- sdkconfig.rename
- sgconfig.yml
- sonar-project.properties
- tools/
  - activate.py
  - ble/
  - bsasm.py
  - bt/
  - check_python_dependencies.py
  - check_term.py
  - ci/
  - cmake/
  - cmakev2/
  - detect_python.fish
  - detect_python.sh
  - docker/
  - docs/
  - eclipse-code-style.xml
  - esp_app_trace/
  - export_utils/
  - format.sh
  - gdb_panic_server.py
  - gen_esp_err_to_name.py
  - gen_soc_caps_kconfig/
  - idf.py
  - idf_extra_components.yml
  - idf_monitor.py
  - idf_py_actions/
  - idf_size.py
  - idf_tools.py
  - install_util.py
  - kconfig_new/
  - ldgen/
  - mass_mfg/
  - mkdfu.py
  - mkuf2.py
  - mocks/
  - python_version_checker.py
  - requirements.json
  - requirements/
  - requirements_schema.json
  - set-submodules-to-github.sh
  - split_paths_by_spaces.py
  - templates/
  - test_apps/
  - test_bsasm/
  - test_build_system/
  - test_idf_diag/
  - test_idf_py/
  - test_idf_size/
  - test_idf_tools/
  - test_mkdfu/
  - tools.json
  - tools_schema.json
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
# Contributing to ESP-IDF

Contributions to ESP-IDF - fixing bugs, adding features, adding documentation - are welcome! We accept contributions via Github Pull Requests.

Please see the [Contributions Guide](https://docs.espressif.com/projects/esp-idf/en/latest/esp32/contribute/index.html) for more information.


```

### Source: `README.md`
```markdown
# Espressif IoT Development Framework

* [中文版](./README_CN.md)

ESP-IDF is the development framework for Espressif SoCs supported on Windows, Linux and macOS.

# ESP-IDF Release Support Schedule

![Support Schedule](https://dl.espressif.com/dl/esp-idf/support-periods.svg?v=1)

- Please read [the support policy](SUPPORT_POLICY.md) and [the documentation](https://docs.espressif.com/projects/esp-idf/en/latest/esp32/versions.html) for more information about ESP-IDF versions.
- Please see the [End-of-Life Advisories](https://www.espressif.com/en/support/documents/advisories?keys=&field_type_of_advisory_tid%5B%5D=817) for information about ESP-IDF releases with discontinued support.

# ESP-IDF Release and SoC Compatibility

![Chip support](https://dl.espressif.com/dl/esp-idf/chip-support.svg?v=1)

See [Compatibility Between ESP-IDF Releases and Revisions of Espressif SoCs](https://github.com/espressif/esp-idf/blob/master/COMPATIBILITY.md) for the details of the compatibility between ESP-IDF and chip revisions.

Espressif SoCs released before 2016 (ESP8266 and ESP8285) are supported by [RTOS SDK](https://github.com/espressif/ESP8266_RTOS_SDK) instead.

# Developing With ESP-IDF

## Setting Up ESP-IDF

See https://idf.espressif.com/ for links to detailed instructions on how to set up the ESP-IDF depending on chip you use.

**Note:** Each SoC series and each ESP-IDF release has its own documentation. Please see Section [Versions](https://docs.espressif.com/projects/esp-idf/en/latest/esp32/versions.html) on how to find documentation and how to checkout specific release of ESP-IDF.

### Non-GitHub forks

ESP-IDF uses relative locations as its submodules URLs ([.gitmodules](.gitmodules)). So they link to GitHub. If ESP-IDF is forked to a Git repository which is not on GitHub, you will need to run the script [tools/set-submodules-to-github.sh](tools/set-submodules-to-github.sh) after git clone.

The script sets absolute URLs for all submodules, allowing `git submodule update --init --recursive` to complete. If cloning ESP-IDF from GitHub, this step is not needed.

## Finding a Project

As well as the [esp-idf-template](https://github.com/espressif/esp-idf-template) project mentioned in Getting Started, ESP-IDF comes with some example projects in the [examples](examples) directory.

Once you've found the project you want to work with, change to its directory and you can configure and build it.

To start your own project based on an example, copy the example project directory outside of the ESP-IDF directory.

# Quick Reference

See the Getting Started guide links above for a detailed setup guide. This is a quick reference for common commands when working with ESP-IDF projects:

## Setup Build Environment

(See the Getting Started guide listed above for a full list of required steps with more details.)

* Install host build dependencies mentioned in the Getting Started guide.
* Run the install script to set up the build environment. The options include `install.bat` or `install.ps1` for Windows, and `install.sh` or `install.fish` for Unix shells.
* Run the export script on Windows (`export.bat`) or source it on Unix (`source export.sh`) in every shell environment before using ESP-IDF.

## Configuring the Project

* `idf.py set-target <chip_name>` sets the target of the project to `<chip_name>`. Run `idf.py set-target` without any arguments to see a list of supported targets.
* `idf.py menuconfig` opens a text-based configuration menu where you can configure the project.

## Compiling the Project

`idf.py build`

... will compile app, bootloader and generate a partition table based on the config.

## Flashing the Project

When the build finishes, it will print a command line to use `esptool` to flash the chip. However you can also do this automatically by running:

`idf.py -p PORT flash`

Replace PORT with the name of your serial port (like `COM3` on Windows, `/dev/ttyUSB0` on Linux, or `/dev/cu.usbserial-X` on MacOS. If the `-p` option is left out, `idf.py flash` will try to flash the first available serial port.

This will flash the entire project (app, bootloader and partition table) to a new chip. The settings for serial port flashing can be configured with `idf.py menuconfig`.

You don't need to run `idf.py build` before running `idf.py flash`, `idf.py flash` will automatically rebuild anything which needs it.

## Viewing Serial Output

The `idf.py monitor` target uses the [esp-idf-monitor tool](https://github.com/espressif/esp-idf-monitor) to display serial output from Espressif SoCs. esp-idf-monitor also has a range of features to decode crash output and interact with the device. [Check the documentation page for details](https://docs.espressif.com/projects/esp-idf/en/latest/get-started/idf-monitor.html).

Exit the monitor by typing Ctrl-].

To build, flash and monitor output in one pass, you can run:

`idf.py flash monitor`

## Compiling & Flashing Only the App

After the initial flash, you may just want to build and flash just your app, not the bootloader and partition table:

* `idf.py app` - build just the app.
* `idf.py app-flash` - flash just the app.

`idf.py app-flash` will automatically rebuild the app if any source files have changed.

(In normal development there's no downside to reflashing the bootloader and partition table each time, if they haven't changed.)

## Erasing Flash

The `idf.py flash` target does not erase the entire flash contents. However it is sometimes useful to set the device back to a totally erased state, particularly when making partition table changes or OTA app updates. To erase the entire flash, run `idf.py erase-flash`.

This can be combined with other targets, ie `idf.py -p PORT erase-flash flash` will erase everything and then re-flash the new app, bootloader and partition table.

# Resources

* Documentation for the latest version: https://docs.espressif.com/projects/esp-idf/. This documentation is built from the [docs directory](docs) of this repository.

* [Beginner's Guide to Key Concepts and Resources of ESP-IDF](https://youtu.be/J8zc8mMNKtc?feature=shared)

* The [esp32.com forum](https://esp32.com/) is a place to ask questions and find community resources.

* [Check the Issues section on github](https://github.com/espressif/esp-idf/issues) if you find a bug or have a feature request. Please check existing Issues before opening a new one.

* If you're interested in contributing to ESP-IDF, please check the [Contributions Guide](https://docs.espressif.com/projects/esp-idf/en/latest/contribute/index.html).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
