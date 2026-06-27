# Technical System Context: systemd/systemd

**Repository URL:** https://github.com/systemd/systemd
**Primary Language:** C
**Description:** The systemd System and Service Manager 

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .clang-tidy
- .clangd
- .clusterfuzzlite/
  - Dockerfile
- .ctags
- .dir-locals.el
- .editorconfig
- .gitattributes
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - advanced-issue-labeler.yml
  - dependabot.yml
  - development-freeze.yml
  - labeler.yml
  - linters/
  - workflows/
- .gitignore
- .mailmap
- .obs/
  - workflows.yml
- .packit.yml
- .pylintrc
- .semaphore/
  - semaphore-runner.sh
  - semaphore.yml
- .vimrc
- .ycm_extra_conf.py
- AGENTS.md
- CITATION.cff
- CLAUDE.md
- LICENSE.GPL2
- LICENSE.LGPL2.1
- LICENSES/
  - BSD-2-Clause.txt
  - BSD-3-Clause.txt
  - CC0-1.0.txt
  - LGPL-2.0-or-later.txt
  - Linux-syscall-note.txt
  - MIT-0.txt
  - MIT.txt
  - OFL-1.1.txt
  - README.md
  - alg-sha1-public-domain.txt
  - lookup3-public-domain.txt
  - murmurhash2-public-domain.txt
- NEWS
- README
- README.md
- TODO.md
- catalog/
  - meson.build
  - systemd.be.catalog.in
  - systemd.be@latin.catalog.in
  - systemd.bg.catalog.in
  - systemd.catalog.in
  - systemd.da.catalog.in
  - systemd.de.catalog.in
  - systemd.fr.catalog.in
  - systemd.hr.catalog.in
  - systemd.hu.catalog.in
  - systemd.it.catalog.in
  - systemd.ko.catalog.in
  - systemd.pl.catalog.in
  - systemd.pt_BR.catalog.in
  - systemd.ru.catalog.in
  - systemd.sr.catalog.in
  - systemd.zh_CN.catalog.in
  - systemd.zh_TW.catalog.in
- coccinelle/
  - .gitignore
  - bool-cast.cocci
  - bus-message-send.cocci
  - check-pointer-deref.cocci
  - close-above-stdio.cocci
  - cmp.cocci
  - cond-omit-middle.cocci
  - const-strlen.disabled
  - debug-logging.cocci
  - div-round-up.cocci
  - dup-fcntl.cocci
  - empty-or-dash.cocci
  - empty-or-root.cocci
  - empty-to-null.cocci
  - empty-to-root.cocci
  - enotsup.cocci
  - equals-null.cocci
  - errno-check.cocci
  - errno-wrapper.cocci
  - errno.cocci
  - exit-0.cocci
  - flags-set.cocci
  - fopen-unlocked.cocci
  - free_and_replace.cocci
  - hashmap_free.cocci
  - htonl.cocci
  - in_set.cocci
  - iovec-make.cocci
  - isempty.cocci
  - log-json.cocci
  - malloc_multiply.cocci
  - memcmp.cocci
  - mempcpy.cocci
  - memzero.cocci
  - mfree.cocci
  - no-if-assignments.cocci
  - not_in_set.cocci
  - o-ndelay.cocci
  - parsing_hacks.h
  - reallocarray.cocci
  - redundant-if.cocci
  - run-coccinelle.sh
  - safe_close-no-if.cocci
  - safe_close.cocci
  - safe_closedir.cocci
  - safe_fclose.cocci
  - sd_build_pair.cocci
  - sd_event_source_disable_unref.cocci
  - set_ensure_put.cocci
  - siphash24.cocci
  - strdupa.cocci
  - strempty.cocci
  - strjoin.cocci
  - strjoina.cocci
  - strv_free.cocci
  - swap-two.cocci
  - synthetic-errno.cocci
  - take-fd.cocci
  - take-ptr.cocci
  - timestamp-is-set.cocci
  - while-true.cocci
  - xsprintf.cocci
  - zz-drop-braces.cocci
- docs/
  - .gitattributes
  - .gitignore
  - API_FILE_SYSTEMS.md
  - APPSTREAM_BUNDLE.md
  - ARCHITECTURE.md
  - AUTOMATIC_BOOT_ASSESSMENT.md
  - BACKPORTS.md
  - BLOCK_DEVICE_LOCKING.md
  - BOOT.md
  - BOOT_LOADER_INTERFACE.md
  - BOOT_LOADER_SPECIFICATION.md
  - BUILDING_IMAGES.md
  - CATALOG.md
  - CGROUP_DELEGATION.md
  - CODE_OF_CONDUCT.md
  - CODE_QUALITY.md
  - CODING_STYLE.md
  - CONTAINER_INTERFACE.md
  - CONTRIBUTING.md
  - CONTROL_GROUP_INTERFACE.md
  - CONVERTING_TO_HOMED.md
  - COREDUMP.md
  - COREDUMP_PACKAGE_METADATA.md
  - CREDENTIALS.md
  - DAEMON_SOCKET_ACTIVATION.md
  - DEBUGGING.md
  - DESKTOP_ENVIRONMENTS.md
  - DISCOVERABLE_PARTITIONS.md
  - DISK-QUOTAS-PROJECTIDS.md
  - DISTRO_PORTING.md
  - ELF_DLOPEN_METADATA.md
  - ELF_PACKAGE_METADATA.md
  - ENVIRONMENT.md
  - FACTORY_RESET.md
  - FAQ.md
  - FILE_DESCRIPTOR_STORE.md
  - GOVERNANCE.md
  - GROUP_RECORD.md
  - HACKING.md
  - HOME_DIRECTORY.md
  - INCOMPATIBILITIES.md
  - INHIBITOR_LOCKS.md
  - INITRD_INTERFACE.md
  - JOURNAL_EXPORT_FORMATS.md
  - JOURNAL_FILE_FORMAT.md
  - JOURNAL_NATIVE_PROTOCOL.md
  - MEMORY_PRESSURE.md
  - MINIMAL_BUILDS.md
  - MOUNT_REQUIREMENTS.md
  - MY_SERVICE_CANT_GET_REALTIME.md
  - NETWORK_ONLINE.md
  - OPTIMIZATIONS.md
  - OSC_CONTEXT.md
  - PACKAGE_METADATA_FOR_EXECUTABLE_FILES.md
  - PASSWORD_AGENTS.md
  - PAX_CONTROL_GROUPS.md
  - PORTABILITY_AND_STABILITY.md
  - PORTABLE_SERVICES.md
  - PORTING_TO_NEW_ARCHITECTURES.md
  - PREDICTABLE_INTERFACE_NAMES.md
  - PRESET.md
  - PRESSURE.md
  - RANDOM_SEEDS.md
  - RELEASE.md
  - RESOLVED-VPNS.md
  - ROOTFS_DISCOVERY.md
  - ROOT_STORAGE_DAEMONS.md
  - SECURITY.md
  - SEPARATE_USR_IS_BROKEN.md
  - SYSLOG.md
  - SYSTEMD_FILE_HIERARCHY_REQUIREMENTS.md
  - TEMPORARY_DIRECTORIES.md
  - TESTING_WITH_SANITIZERS.md
  - THE_CASE_FOR_THE_USR_MERGE.md
  - TIPS_AND_TRICKS.md
  - TPM2_PCR_MEASUREMENTS.md
  - TRANSIENT-SETTINGS.md
  - TRANSLATORS.md
  - UIDS-GIDS.md
  - USERDB_AND_DESKTOPS.md
  - USER_GROUP_API.md
  - USER_NAMES.md
  - USER_RECORD.md
  - USER_RECORD_BLOB_DIRS.md
  - VARLINK.md
  - VM_INTERFACE.md
  - WRITING_DESKTOP_ENVIRONMENTS.md
  - WRITING_DISPLAY_MANAGERS.md
  - WRITING_NETWORK_CONFIGURATION_MANAGERS.md
  - WRITING_RESOLVER_CLIENTS.md
  - WRITING_VM_AND_CONTAINER_MANAGERS.md
  - _config.yml
  - _data/
  - _includes/
  - _layouts/
  - assets/
  - favicon.png
  - favicon.svg
  - fonts/
  - index.md
  - rootfs-discovery-flow.svg
  - style.css
  - sysupdate-objects.svg
  - var-log/
- factory/
  - etc/
  - templates/
- hwdb.d/
  - .gitattributes
  - .gitignore
  - 20-OUI.hwdb
  - 20-acpi-vendor.hwdb
  - 20-acpi-vendor.hwdb.patch
  - 20-bluetooth-vendor-product.hwdb
  - 20-dmi-id.hwdb
  - 20-net-ifname.hwdb
  - 20-pci-classes.hwdb
  - 20-pci-vendor-model.hwdb
  - 20-sdio-classes.hwdb
  - 20-sdio-vendor-model.hwdb
  - 20-usb-classes.hwdb
  - 20-usb-vendor-model.hwdb
  - 20-vmbus-class.hwdb
  - 40-imds.hwdb
  - 60-autosuspend-fingerprint-reader.hwdb
  - 60-autosuspend.hwdb
  - 60-evdev.hwdb
  - 60-input-id.hwdb
  - 60-keyboard.hwdb
  - 60-seat.hwdb
  - 60-sensor.hwdb
  - 60-tpm2.hwdb
  - 70-analyzers.hwdb
  - 70-av-production.hwdb
  - 70-cameras.hwdb
  - 70-hardware-wallets.hwdb
  - 70-joystick.hwdb
  - 70-lights.hwdb
  - 70-maker-tools.hwdb
  - 70-mouse.hwdb
  - 70-pda.hwdb
  - 70-pointingstick.hwdb
  - 70-software-radio.hwdb
  - 70-sound-card.hwdb
  - 70-touchpad.hwdb
  - 80-ieee1394-unit-function.hwdb
  - 82-net-auto-link-local.hwdb
  - README
  - acpi-update.py
  - acpi_id_registry.csv
  - ids_parser.py
  - ma-large.txt
  - ma-medium.txt
  - ma-small.txt
  - meson.build
  - parse_hwdb.py
  - pci.ids
  - pnp_id_registry.csv
  - sdio.ids
  - usb.ids
- man/
  - .dir-locals.el
  - 50-xdg-data-dirs.sh
  - 90-rearrange-path.py
  - SD_ELF_NOTE_DLOPEN.xml
  - binfmt.d.xml
  - bootctl.xml
  - bootup.xml
  - busctl.xml
  - capsule@.service.xml
  - cgroup-sandboxing.xml
  - check-os-release-simple.py
  - check-os-release.py
  - check-os-release.sh
  - common-variables.xml
  - coredump.conf.xml
  - coredumpctl.xml
  - crypttab.xml
  - custom-entities.ent.in
  - custom-html.xsl
  - custom-man.xsl
  - daemon.xml
  - directives-template.xml
  - dnssec-trust-anchors.d.xml
  - environment.d.xml
  - event-quick-child.c
  - fido2-crypttab.sh
  - file-hierarchy.xml
  - glib-event-glue.c
  - homectl.xml
  - homed.conf.xml
  - hostname.xml
  - hostnamectl.xml
  - html.in
  - hwdb-usb-device.c
  - hwdb.xml
  - id128-app-specific.c
  - importctl.xml
  - inotify-watch-tmp.c
  - integritytab.xml
  - iocost.conf.xml
  - journal-enumerate-fields.c
  - journal-iterate-foreach.c
  - journal-iterate-poll.c
  - journal-iterate-unique.c
  - journal-iterate-wait.c
  - journal-remote.conf.xml
  - journal-stream-fd.c
  - journal-upload.conf.xml
  - journalctl.xml
  - journald.conf.xml
  - kernel-command-line.xml
  - kernel-install.xml
  - libsystemd-pkgconfig.xml
  - libsystemd.xml
  - libudev.xml
  - loader.conf.xml
  - locale.conf.xml
  - localectl.xml
  - localtime.xml
  - logcontrol-example.c
  - loginctl.xml
  - logind.conf.xml
  - machine-id.xml
  - machine-info.xml
  - machinectl.xml
  - man.in
  - meson.build
  - modules-load.d.xml
  - networkctl.xml
  - networkd.conf.xml
  - notify-selfcontained-example.c
  - notify-selfcontained-example.py
  - nss-myhostname.xml
  - nss-mymachines.xml
  - nss-resolve.xml
  - nss-systemd.xml
  - oomctl.xml
  - oomd.conf.xml
  - org.freedesktop.LogControl1.xml
  - org.freedesktop.home1.xml
  - org.freedesktop.hostname1.xml
  - org.freedesktop.import1.xml
  - org.freedesktop.locale1.xml
  - org.freedesktop.login1.xml
  - org.freedesktop.machine1.xml
  - org.freedesktop.network1.xml
  - org.freedesktop.oom1.xml
  - org.freedesktop.portable1.xml
  - org.freedesktop.resolve1.xml
  - org.freedesktop.systemd1.xml
  - org.freedesktop.sysupdate1.xml
  - org.freedesktop.timedate1.xml
  - org.freedesktop.timesync1.xml
  - os-release.xml
  - pam_systemd.xml
  - pam_systemd_home.xml
  - pam_systemd_loadkey.xml
  - path-documents.c
  - portablectl.xml
  - poweroff.xml
  - print-unit-path-call-method.c
  - print-unit-path.c
  - pstore.conf.xml
  - repart.d.xml
  - resolvectl.xml
  - resolved.conf.xml
  - rules/
  - run0.xml
  - sd-bus-container-append.c
  - sd-bus-container-read.c
  - sd-bus-errors.xml
  - sd-bus.xml
  - sd-daemon.xml
  - sd-device.xml
  - sd-dlopen.xml
  - sd-event.xml
  - sd-hwdb.xml
  - sd-id128.xml
  - sd-journal.xml
  - sd-json.xml
  - sd-login.xml
  - sd-path.xml
  - sd-varlink.xml
  - sd_booted.xml
  - sd_bus_add_match.xml
  - sd_bus_add_node_enumerator.xml
  - sd_bus_add_object.xml
  - sd_bus_add_object_manager.xml
  - sd_bus_attach_event.xml
  - sd_bus_call.xml
  - sd_bus_call_method.xml
  - sd_bus_can_send.xml
  - sd_bus_close.xml
  - sd_bus_creds_get_pid.xml
  - sd_bus_creds_new_from_pid.xml
  - sd_bus_default.xml
  - sd_bus_emit_signal.xml
  - sd_bus_enqueue_for_read.xml
  - sd_bus_error-example.c
  - sd_bus_error.xml
  - sd_bus_error_add_map.xml
  - sd_bus_get_current_handler.xml
  - sd_bus_get_fd.xml
  - sd_bus_get_n_queued_read.xml
  - sd_bus_get_name_creds.xml
  - sd_bus_get_name_machine_id.xml
  - sd_bus_interface_name_is_valid.xml
  - sd_bus_is_open.xml
  - sd_bus_list_names.xml
  - sd_bus_message_append.xml
  - sd_bus_message_append_array.xml
  - sd_bus_message_append_basic.xml
  - sd_bus_message_append_string_memfd.xml
  - sd_bus_message_append_strv.xml
  - sd_bus_message_at_end.xml
  - sd_bus_message_copy.xml
  - sd_bus_message_dump.xml
  - sd_bus_message_get_cookie.xml
  - sd_bus_message_get_monotonic_usec.xml
  - sd_bus_message_get_signature.xml
  - sd_bus_message_get_type.xml
  - sd_bus_message_new.xml
  - sd_bus_message_new_method_call.xml
  - sd_bus_message_new_method_error.xml
  - sd_bus_message_new_signal.xml
  - sd_bus_message_open_container.xml
  - sd_bus_message_read.xml
  - sd_bus_message_read_array.xml
  - sd_bus_message_read_basic.xml
  - sd_bus_message_read_strv.xml
  - sd_bus_message_rewind.xml
  - sd_bus_message_seal.xml
  - sd_bus_message_sensitive.xml
  - sd_bus_message_set_destination.xml
  - sd_bus_message_set_expect_reply.xml
  - sd_bus_message_skip.xml
  - sd_bus_message_verify_type.xml
  - sd_bus_negotiate_fds.xml
  - sd_bus_new.xml
  - sd_bus_path_encode.xml
  - sd_bus_pending_method_calls.xml
  - sd_bus_process.xml
  - sd_bus_query_sender_creds.xml
  - sd_bus_reply_method_error.xml
  - sd_bus_reply_method_return.xml
  - sd_bus_request_name.xml
  - sd_bus_send.xml
  - sd_bus_service_reconnect.c
  - sd_bus_set_address.xml
  - sd_bus_set_close_on_exit.xml
  - sd_bus_set_connected_signal.xml
  - sd_bus_set_description.xml
  - sd_bus_set_exit_on_disconnect.xml
  - sd_bus_set_fd.xml
  - sd_bus_set_method_call_timeout.xml
  - sd_bus_set_property.xml
  - sd_bus_set_sender.xml
  - sd_bus_set_server.xml
  - sd_bus_set_watch_bind.xml
  - sd_bus_slot_get_bus.xml
  - sd_bus_slot_ref.xml
  - sd_bus_slot_set_description.xml
  - sd_bus_slot_set_destroy_callback.xml
  - sd_bus_slot_set_floating.xml
  - sd_bus_slot_set_userdata.xml
  - sd_bus_start.xml
  - sd_bus_track_add_name.xml
  - sd_bus_track_new.xml
  - sd_bus_wait.xml
  - sd_device_enumerator_add_match_parent-example.c
  - sd_device_enumerator_add_match_parent.xml
  - sd_device_enumerator_get_device_first.xml
  - sd_device_enumerator_new-example.c
  - sd_device_enumerator_new.xml
  - sd_device_get_syspath.xml
  - sd_device_ref.xml
  - sd_event_add_child.xml
  - sd_event_add_defer.xml
  - sd_event_add_inotify.xml
  - sd_event_add_io.xml
  - sd_event_add_memory_pressure.xml
  - sd_event_add_signal.xml
  - sd_event_add_time.xml
  - sd_event_exit.xml
  - sd_event_get_fd.xml
  - sd_event_new.xml
  - sd_event_now.xml
  - sd_event_run.xml
  - sd_event_set_exit_on_idle.xml
  - sd_event_set_signal_exit.xml
  - sd_event_set_watchdog.xml
  - sd_event_source_get_event.xml
  - sd_event_source_get_pending.xml
  - sd_event_source_set_description.xml
  - sd_event_source_set_destroy_callback.xml
  - sd_event_source_set_enabled.xml
  - sd_event_source_set_exit_on_failure.xml
  - sd_event_source_set_floating.xml
  - sd_event_source_set_prepare.xml
  - sd_event_source_set_priority.xml
  - sd_event_source_set_ratelimit.xml
  - sd_event_source_set_userdata.xml
  - sd_event_source_unref.xml
  - sd_event_wait.xml
  - sd_get_seats.xml
  - sd_hwdb_get.xml
  - sd_hwdb_new.xml
  - sd_id128_get_machine.xml
  - sd_id128_randomize.xml
  - sd_id128_to_string.xml
  - sd_is_fifo.xml
  - sd_journal_add_match.xml
  - sd_journal_enumerate_fields.xml
  - sd_journal_get_catalog.xml
  - sd_journal_get_cursor.xml
  - sd_journal_get_cutoff_realtime_usec.xml
  - sd_journal_get_data.xml
  - sd_journal_get_fd.xml
  - sd_journal_get_realtime_usec.xml
  - sd_journal_get_seqnum.xml
  - sd_journal_get_usage.xml
  - sd_journal_has_runtime_files.xml
  - sd_journal_next.xml
  - sd_journal_open.xml
  - sd_journal_print.xml
  - sd_journal_query_unique.xml
  - sd_journal_seek_head.xml
  - sd_journal_stream_fd.xml
  - sd_json_dispatch_string.xml
  - sd_json_parse.xml
  - sd_listen_fds.xml
  - sd_login_monitor_new.xml
  - sd_machine_get_class.xml
  - sd_notify.xml
  - sd_path_lookup.xml
  - sd_pid_get_owner_uid.xml
  - sd_pidfd_get_inode_id.xml
  - sd_seat_get_active.xml
  - sd_session_is_active.xml
  - sd_uid_get_state.xml
  - sd_varlink_is_connected.xml
  - sd_varlink_push_fd.xml
  - sd_varlink_send.xml
  - sd_varlink_server_new.xml
  - sd_varlink_set_description.xml
  - sd_varlink_set_relative_timeout.xml
  - sd_watchdog_enabled.xml
  - send-unit-files-changed.c
  - shutdown.xml
  - smbios-type-11.xml
  - standard-conf.xml
  - standard-options.xml
  - standard-specifiers.xml
  - storagectl.xml
  - supported-controllers.xml
  - sysctl.d.xml
  - sysext.conf.xml
  - system-only.xml
  - system-or-user-ns-mountfsd-mount-options.xml
  - system-or-user-ns-mountfsd.xml
  - system-or-user-ns.xml
  - systemctl.xml
  - systemd-ac-power.xml
  - systemd-analyze.xml
  - systemd-ask-password-console.service.xml
  - systemd-ask-password.xml
  - systemd-backlight@.service.xml
  - systemd-battery-check.service.xml
  - systemd-binfmt.service.xml
  - systemd-bless-boot-generator.xml
  - systemd-bless-boot.service.xml
  - systemd-boot-check-no-failures.service.xml
  - systemd-boot-clear-sysfail.service.xml
  - systemd-boot-random-seed.service.xml
  - systemd-boot.xml
  - systemd-bsod.service.xml
  - systemd-cat.xml
  - systemd-cgls.xml
  - systemd-cgtop.xml
  - systemd-coredump.xml
  - systemd-creds.xml
  - systemd-cryptenroll.xml
  - systemd-cryptsetup-generator.xml
  - systemd-cryptsetup.xml
  - systemd-debug-generator.xml
  - systemd-delta.xml
  - systemd-detect-virt.xml
  - systemd-dissect.xml
  - systemd-environment-d-generator.xml
  - systemd-escape.xml
  - systemd-factory-reset-generator.xml
  - systemd-factory-reset.xml
  - systemd-firstboot.xml
  - systemd-fsck@.service.xml
  - systemd-fstab-generator.xml
  - systemd-getty-generator.xml
  - systemd-gpt-auto-generator.xml
  - systemd-hibernate-resume-generator.xml
  - systemd-hibernate-resume.service.xml
  - systemd-homed.service.xml
  - systemd-hostnamed.service.xml
  - systemd-hwdb.xml
  - systemd-id128.xml
  - systemd-imds-generator.xml
  - systemd-imds.xml
  - systemd-imdsd@.service.xml
  - systemd-import-generator.xml
  - systemd-importd.service.xml
  - systemd-inhibit.xml
  - systemd-integritysetup-generator.xml
  - systemd-integritysetup@.service.xml
  - systemd-journal-gatewayd.service.xml
  - systemd-journal-remote.service.xml
  - systemd-journal-upload.service.xml
  - systemd-journald.service.xml
  - systemd-keyutil.xml
  - systemd-localed.service.xml
  - systemd-logind.service.xml
  - systemd-loop@.service.xml
  - systemd-machine-id-commit.service.xml
  - systemd-machine-id-setup.xml
  - systemd-machined.service.xml
  - systemd-makefs@.service.xml
  - systemd-measure.xml
  - systemd-modules-load.service.xml
  - systemd-mount.xml
  - systemd-mountfsd.service.xml
  - systemd-mstack.xml
  - systemd-mute-console.xml
  - systemd-network-generator.service.xml
  - systemd-networkd-wait-online.service.xml
  - systemd-networkd.service.xml
  - systemd-notify.xml
  - systemd-nspawn.xml
  - systemd-nsresourced.service.xml
  - systemd-oomd.service.xml
  - systemd-path.xml
  - systemd-pcrlock.xml
  - systemd-pcrphase.service.xml
  - systemd-portabled.service.xml
  - systemd-poweroff.service.xml
  - systemd-pstore.service.xml
  - systemd-pty-forward.xml
  - systemd-quotacheck@.service.xml
  - systemd-random-seed.service.xml
  - systemd-remount-fs.service.xml
  - systemd-repart.xml
  - systemd-report.xml
  - systemd-resolved.service.xml
  - systemd-rfkill.service.xml
  - systemd-run-generator.xml
  - systemd-run.xml
  - systemd-sbsign.xml
  - systemd-sleep.conf.xml
  - systemd-socket-activate.xml
  - systemd-socket-proxyd.xml
  - systemd-soft-reboot.service.xml
  - systemd-ssh-generator.xml
  - systemd-ssh-issue.xml
  - systemd-ssh-proxy.xml
  - systemd-stdio-bridge.xml
  - systemd-storage-block@.service.xml
  - systemd-storage-fs@.service.xml
  - systemd-storagetm.service.xml
  - systemd-stub.xml
  - systemd-suspend.service.xml
  - systemd-sysctl.service.xml
  - systemd-sysext.xml
  - systemd-system-update-generator.xml
  - systemd-system.conf.xml
  - systemd-sysupdate.xml
  - systemd-sysupdated.service.xml
  - systemd-sysusers.xml
  - systemd-time-wait-sync.service.xml
  - systemd-timedated.service.xml
  - systemd-timesyncd.service.xml
  - systemd-tmpfiles.xml
  - systemd-tpm2-clear.service.xml
  - systemd-tpm2-generator.xml
  - systemd-tpm2-setup.service.xml
  - systemd-tpm2-swtpm.service.xml
  - systemd-tty-ask-password-agent.xml
  - systemd-udev-settle.service.xml
  - systemd-udevd.service.xml
  - systemd-update-done.service.xml
  - systemd-update-utmp.service.xml
  - systemd-user-sessions.service.xml
  - systemd-userdbd.service.xml
  - systemd-validatefs@.service.xml
  - systemd-vconsole-setup.service.xml
  - systemd-veritysetup-generator.xml
  - systemd-veritysetup@.service.xml
  - systemd-vmspawn.xml
  - systemd-volatile-root.service.xml
  - systemd-vpick.xml
  - systemd-xdg-autostart-generator.xml
  - systemd.automount.xml
  - systemd.device.xml
  - systemd.dns-delegate.xml
  - systemd.dnssd.xml
  - systemd.environment-generator.xml
  - systemd.exec.xml
  - systemd.generator.xml
  - systemd.image-filter.xml
  - systemd.image-policy.xml
  - systemd.journal-fields.xml
  - systemd.kill.xml
  - systemd.link.xml
  - systemd.mount.xml
  - systemd.mstack.xml
  - systemd.net-naming-scheme.xml
  - systemd.netdev.xml
  - systemd.network.xml
  - systemd.nspawn.xml
  - systemd.offline-updates.xml
  - systemd.path.xml
  - systemd.pcrlock.xml
  - systemd.preset.xml
  - systemd.resource-control.xml
  - systemd.rr.xml
  - systemd.scope.xml
  - systemd.service.xml
  - systemd.slice.xml
  - systemd.socket.xml
  - systemd.special.xml
  - systemd.swap.xml
  - systemd.syntax.xml
  - systemd.system-credentials.xml
  - systemd.target.xml
  - systemd.time.xml
  - systemd.timer.xml
  - systemd.unit.xml
  - systemd.v.xml
  - systemd.xml
  - sysupdate.d.xml
  - sysupdate.features.xml
  - sysusers.d.xml
  - tc.xml
  - threads-aware.xml
  - timedatectl.xml
  - timesyncd.conf.xml
  - tmpfiles.d.xml
  - tpm2-crypttab.sh
  - udev.conf.xml
  - udev.xml
  - udev_device_get_syspath.xml
  - udev_device_has_tag.xml
  - udev_device_new_from_syspath.xml
  - udev_enumerate_add_match_subsystem.xml
  - udev_enumerate_new.xml
  - udev_enumerate_scan_devices.xml
  - udev_list_entry.xml
  - udev_monitor_filter_update.xml
  - udev_monitor_new_from_netlink.xml
  - udev_monitor_receive_device.xml
  - udev_new.xml
  - udevadm.xml
  - uki.conf.example
  - ukify.xml
  - ukify_hwid.json.example
  - unit-states.xml
  - updatectl.xml
  - user-system-options.xml
  - user@.service.xml
  - userdbctl.xml
  - varlinkctl.xml
  - vconsole.conf.xml
  - veritytab.xml
  - version-info.xml
  - vpick.xml
  - vtable-example.c
  - vtable-example.xml
  - yubikey-crypttab.sh
- meson.build
- meson.version
- meson_options.txt
- mime/
  - io.systemd.xml
  - meson.build
- mkosi.extra/
  - usr/
- mkosi/
  - keydev.repart/
  - mkosi.clangd
  - mkosi.clean
  - mkosi.conf
  - mkosi.conf.d/
  - mkosi.coverage/
  - mkosi.credentials/
  - mkosi.extra.common/
  - mkosi.extra/
  - mkosi.finalize
  - mkosi.functions
  - mkosi.images/
  - mkosi.initrd.conf/
  - mkosi.pkgenv/
  - mkosi.postinst.chroot
  - mkosi.profiles/
  - mkosi.repart/
  - mkosi.sanitizers/
  - mkosi.sync
  - mkosi.tools.conf/
  - mkosi.uki-profiles/
  - template.cfg
- modprobe.d/
  - README
  - meson.build
  - systemd.conf
- mypy.ini
- network/
  - 80-6rd-tunnel.link
  - 80-6rd-tunnel.network
  - 80-auto-link-local.network.example
  - 80-container-host0-tun.network
  - 80-container-host0.network
  - 80-container-vb.link
  - 80-container-vb.network
  - 80-container-ve.link
  - 80-container-ve.network
  - 80-container-vz.link
  - 80-container-vz.network
  - 80-namespace-ns-tun.link
  - 80-namespace-ns-tun.network
  - 80-namespace-ns.link
  - 80-namespace-ns.network
  - 80-vm-vt.link
  - 80-vm-vt.network
  - 80-wifi-adhoc.network
  - 80-wifi-ap.network.example
  - 80-wifi-station.network.example
  - 89-ethernet.network.example
  - 99-default.link
  - meson.build
- po/
  - .gitattributes
  - LINGUAS
  - POTFILES.in
  - POTFILES.skip
  - ar.po
  - be.po
  - be@latin.po
  - bg.po
  - bo.po
  - ca.po
  - cs.po
  - da.po
  - de.po
  - el.po
  - es.po
  - et.po
  - eu.po
  - fi.po
  - fr.po
  - gl.po
  - he.po
  - hi.po
  - hr.po
  - hu.po
  - ia.po
  - id.po
  - it.po
  - its/
  - ja.po
  - ka.po
  - kab.po
  - kk.po
  - km.po
  - kn.po
  - ko.po
  - kw.po
  - lt.po
  - meson.build
  - nl.po
  - pa.po
  - pl.po
  - pt.po
  - pt_BR.po
  - ro.po
  - ru.po
  - si.po
  - sk.po
  - sl.po
  - sr.po
  - sr@latin.po
  - sv.po
  - systemd.pot
  - tr.po
  - ug.po
  - uk.po
  - zh_CN.po
  - zh_TW.po
- presets/
  - 90-systemd-initrd.preset
  - 90-systemd-user.preset
  - 90-systemd.preset
  - 99-default-initrd.preset
  - meson.build
- profile.d/
  - 70-systemd-shell-extra.sh
  - 80-systemd-osc-context.sh
  - meson.build
- ruff.toml
- rules.d/
  - 50-udev-default.rules.in
  - 60-autosuspend.rules
  - 60-block.rules
  - 60-cdrom_id.rules
  - 60-dmi-id.rules
  - 60-drm.rules
  - 60-evdev.rules
  - 60-fido-id.rules
  - 60-gpiochip.rules
  - 60-infiniband.rules
  - 60-input-id.rules
  - 60-persistent-alsa.rules
  - 60-persistent-hidraw.rules
  - 60-persistent-input.rules
  - 60-persistent-media-controller.rules
  - 60-persistent-storage-mtd.rules
  - 60-persistent-storage-tape.rules
  - 60-persistent-storage.rules.in
  - 60-persistent-v4l.rules
  - 60-sensor.rules
  - 60-serial.rules
  - 60-tpm2-id.rules
  - 64-btrfs.rules.in
  - 65-integration.rules
  - 70-camera.rules
  - 70-joystick.rules
  - 70-memory.rules
  - 70-mouse.rules
  - 70-power-switch.rules
  - 70-touchpad.rules
  - 70-uaccess.rules.in
  - 71-seat.rules.in
  - 73-seat-late.rules.in
  - 75-net-description.rules
  - 75-probe_mtd.rules
  - 78-sound-card.rules
  - 80-drivers.rules
  - 80-net-setup-link.rules
  - 81-net-bridge.rules
  - 81-net-dhcp.rules
  - 82-net-auto-link-local.rules
  - 90-image-dissect.rules
  - 90-iocost.rules
  - 90-vconsole.rules.in
  - 99-systemd.rules.in
  - README
  - meson.build
- shell-completion/
  - bash/
  - zsh/
- src/
  - ac-power/
  - analyze/
  - ask-password/
  - backlight/
  - basic/
  - battery-check/
  - binfmt/
  - bless-boot/
  - boot/
  - bootctl/
  - bpf/
  - busctl/
  - cgls/
  - cgtop/
  - core/
  - coredump/
  - coverage/
  - creds/
  - cryptenroll/
  - cryptsetup/
  - debug-generator/
  - delta/
  - detect-virt/
  - dissect/
  - environment-d-generator/
  - escape/
  - factory-reset/
  - firstboot/
  - fsck/
  - fstab-generator/
  - fundamental/
  - fuzz/
  - getty-generator/
  - gpt-auto-generator/
  - growfs/
  - hibernate-resume/
  - home/
  - hostname/
  - hwdb/
  - id128/
  - imds/
  - import/
  - include/
  - integritysetup/
  - journal-remote/
  - journal/
  - kernel-install/
  - keyutil/
  - libc/
  - libsystemd-network/
  - libsystemd/
  - libudev/
  - locale/
  - login/
  - machine-id-setup/
  - machine/
  - measure/
  - modules-load/
  - mount/
  - mountfsd/
  - mstack/
  - mute-console/
  - network/
  - notify/
  - nspawn/
  - nsresourced/
  - nss-myhostname/
  - nss-mymachines/
  - nss-resolve/
  - nss-systemd/
  - oom/
  - path/
  - pcrextend/
  - pcrlock/
  - portable/
  - pstore/
  - ptyfwd/
  - quotacheck/
  - random-seed/
  - remount-fs/
  - repart/
  - reply-password/
  - report/
  - resolve/
  - rfkill/
  - rpm/
  - run-generator/
  - run/
  - sbsign/
  - shared/
  - shutdown/
  - sleep/
  - socket-activate/
  - socket-proxy/
  - ssh-generator/
  - stdio-bridge/
  - storage/
  - storagetm/
  - sulogin-shell/
  - sysctl/
  - sysext/
  - system-update-generator/
  - systemctl/
  - systemd/
  - sysupdate/
  - sysusers/
  - test/
  - timedate/
  - timesync/
  - tmpfiles/
  - tpm2-setup/
  - tty-ask-password-agent/
  - udev/
  - ukify/
  - update-done/
  - update-utmp/
  - user-sessions/
  - userdb/
  - validatefs/
  - varlinkctl/
  - vconsole/
  - veritysetup/
  - version/
  - vmspawn/
  - volatile-root/
  - vpick/
  - xdg-autostart-generator/
- sysctl.d/
  - 50-coredump.conf.in
  - 50-default.conf
  - 50-pid-max.conf
  - README
  - meson.build
- sysusers.d/
  - README
  - basic.conf.in
  - meson.build
  - systemd-coredump.conf
  - systemd-imds.conf.in
  - systemd-journal.conf.in
  - systemd-network.conf.in
  - systemd-oom.conf
  - systemd-remote.conf
  - systemd-resolve.conf.in
  - systemd-timesync.conf.in
- test/
  - .gitignore
  - auxv/
  - create-sys-script.py
  - dmidecode-dumps/
  - fuzz/
  - hwdb-test.sh
  - hwdb.d/
  - integration-test-setup.sh
  - integration-tests/
  - journal-data/
  - knot-data/
  - meson.build
  - networkd-test.py
  - rule-syntax-check.py
  - run-unit-tests.py
  - sd-script.py
  - sys-script.py
  - test-bcd/
  - test-bootctl-json.sh
  - test-cgroup-mask/
  - test-compare-versions.sh
  - test-engine/
  - test-execute/
  - test-fstab-generator.sh
  - test-fstab-generator/
  - test-journals/
  - test-keymap-util/
  - test-network-generator-conversion.sh
  - test-network-generator-conversion/
  - test-network/
  - test-path-util/
  - test-path/
  - test-resolve/
  - test-rpm-macros.sh
  - test-sched-prio/
  - test-shutdown.py
  - test-systemctl-enable.sh
  - test-systemd-tmpfiles.py
  - test-sysusers.sh.in
  - test-sysusers/
  - test-udev.py
  - test-umount/
  - test.service.in
  - testdata
  - udev-dmi-memory-id-test.sh
  - units/
- tmpfiles.d/
  - 20-systemd-osc-context.conf.in
  - 20-systemd-shell-extra.conf.in
  - 20-systemd-ssh-generator.conf.in
  - 20-systemd-stub.conf.in
  - 20-systemd-userdb.conf.in
  - 20-systemd-varlink.conf
  - README
  - credstore.conf
  - etc.conf.in
  - home.conf
  - journal-nocow.conf
  - legacy.conf.in
  - meson.build
  - portables.conf
  - provision.conf
  - root.conf
  - static-nodes-permissions.conf.in
  - systemd-network.conf
  - systemd-nologin.conf
  - systemd-nspawn.conf
  - systemd-pstore.conf
  - systemd-resolve.conf
  - systemd-tmp.conf
  - systemd.conf.in
  - tmp.conf
  - user/
  - var.conf.in
  - x11.conf
- tools/
  - analyze-dump-sort.py
  - catalog-report.py
  - check-api-docs.sh
  - check-coccinelle.sh
  - check-docs-urls.sh
  - check-efi-alignment.py
  - check-help.sh
  - check-version-history.py
  - check-version.sh
  - chromiumos/
  - command_ignorelist
  - coverity.sh
  - dbus_exporter.py
  - dbus_ignorelist
  - debug-sd-boot.sh
  - dump-auxv.py
  - elf2efi.py
  - fetch-distro.py
  - fetch-mkosi.py
  - find-build-dir.sh
  - find-double-newline.sh
  - find-tabs.sh
  - find-unused-library-symbols.py
  - function_ignorelist
  - gdb-sd_dump_hashmaps.py
  - generate-gperfs.py
  - git-contrib.sh
  - git-setup.sh
  - list-discoverable-partitions.py
  - make-autosuspend-rules.py
  - make-directive-index.py
  - make-man-index.py
  - meson-build.sh
  - meson-extract-unit-files.py
  - meson-render-jinja2.py
  - meson.build
  - oss-fuzz.sh
  - sync-docs.py
  - update-dbus-docs.py
  - update-hwdb-autosuspend.sh
  - update-hwdb.sh
  - update-man-rules.py
  - update-syscall-tables.sh
  - vcs-tag.sh
  - xml_helper.py
- units/
  - basic.target
  - blockdev@.target
  - bluetooth.target
  - boot-complete.target
  - breakpoint-pre-basic.service.in
  - breakpoint-pre-mount.service.in
  - breakpoint-pre-switch-root.service.in
  - breakpoint-pre-udev.service.in
  - capsule.slice
  - capsule@.service.in
  - console-getty.service.in
  - container-getty@.service.in
  - cryptsetup-pre.target
  - cryptsetup.target
  - debug-shell.service.in
  - dev-hugepages.mount
  - dev-mqueue.mount
  - emergency.service.in
  - emergency.target
  - exit.target
  - factory-reset-now.target
  - factory-reset.target
  - final.target
  - first-boot-complete.target
  - getty-pre.target
  - getty.target
  - getty@.service.in
  - graphical.target
  - halt.target
  - hibernate.target
  - hybrid-sleep.target
  - imports-pre.target
  - imports.target
  - initrd-cleanup.service
  - initrd-fs.target
  - initrd-parse-etc.service.in
  - initrd-root-device.target
  - initrd-root-fs.target
  - initrd-switch-root.service
  - initrd-switch-root.target
  - initrd-udevadm-cleanup-db.service
  - initrd-usr-fs.target
  - initrd.target
  - integritysetup-pre.target
  - integritysetup.target
  - kexec.target
  - kmod-static-nodes.service.in
  - ldconfig.service
  - local-fs-pre.target
  - local-fs.target
  - machine.slice
  - machines.target
  - meson.build
  - modprobe@.service
  - multi-user.target
  - network-online.target
  - network-pre.target
  - network.target
  - nss-lookup.target
  - nss-user-lookup.target
  - paths.target
  - poweroff.target
  - printer.target
  - proc-sys-fs-binfmt_misc.automount
  - proc-sys-fs-binfmt_misc.mount
  - quotaon-root.service.in
  - quotaon@.service.in
  - reboot.target
  - remote-cryptsetup.target
  - remote-fs-pre.target
  - remote-fs.target
  - remote-integritysetup.target
  - remote-veritysetup.target
  - rescue.service.in
  - rescue.target
  - rpcbind.target
  - serial-getty@.service.in
  - shutdown.target
  - sigpwr.target
  - sleep.target
  - slices.target
  - smartcard.target
  - sockets.target
  - soft-reboot.target
  - sound.target
  - ssh-access.target
  - storage-target-mode.target
  - suspend-then-hibernate.target
  - suspend.target
  - swap.target
  - sys-fs-fuse-connections.mount
  - sys-kernel-config.mount
  - sys-kernel-debug.mount
  - sys-kernel-tracing.mount
  - sysinit.target
  - syslog.socket
  - system-systemd\x2dcryptsetup.slice
  - system-systemd\x2dmute\x2dconsole.slice
  - system-systemd\x2dveritysetup.slice
  - system-update-cleanup.service
  - system-update-pre.target
  - system-update.target
  - systemd-ask-password-console.path
  - systemd-ask-password-console.service
  - systemd-ask-password-wall.path
  - systemd-ask-password-wall.service
  - systemd-ask-password.socket
  - systemd-ask-password@.service
  - systemd-backlight@.service.in
  - systemd-battery-check.service.in
  - systemd-binfmt.service.in
  - systemd-bless-boot.service.in
  - systemd-boot-check-no-failures.service.in
  - systemd-boot-clear-sysfail.service
  - systemd-boot-random-seed.service
  - systemd-boot-update.service
  - systemd-bootctl.socket
  - systemd-bootctl@.service
  - systemd-bsod.service.in
  - systemd-confext-initrd.service
  - systemd-confext-sysroot.service
  - systemd-confext.service
  - systemd-coredump.socket
  - systemd-coredump@.service.in
  - systemd-creds.socket
  - systemd-creds@.service
  - systemd-exit.service
  - systemd-factory-reset-complete.service.in
  - systemd-factory-reset-reboot.service
  - systemd-factory-reset-request.service.in
  - systemd-factory-reset.socket
  - systemd-factory-reset@.service.in
  - systemd-firstboot.service
  - systemd-fsck-root.service.in
  - systemd-fsck@.service.in
  - systemd-growfs-root.service.in
  - systemd-growfs@.service.in
  - systemd-halt.service
  - systemd-hibernate-clear.service.in
  - systemd-hibernate-resume.service.in
  - systemd-hibernate.service.in
  - systemd-homed-activate.service
  - systemd-homed-firstboot.service
  - systemd-homed.service.in
  - systemd-hostnamed.service.in
  - systemd-hostnamed.socket
  - systemd-hwdb-update.service.in
  - systemd-hybrid-sleep.service.in
  - systemd-imds-early-network.service.in
  - systemd-imds-import.service.in
  - systemd-imdsd.socket
  - systemd-imdsd@.service.in
  - systemd-importd.service.in
  - systemd-importd.socket
  - systemd-journal-catalog-update.service
  - systemd-journal-flush.service
  - systemd-journal-gatewayd.service.in
  - systemd-journal-gatewayd.socket
  - systemd-journal-remote.service.in
  - systemd-journal-remote.socket
  - systemd-journal-upload.service.in
  - systemd-journalctl.socket
  - systemd-journalctl@.service
  - systemd-journald-audit.socket
  - systemd-journald-dev-log.socket
  - systemd-journald-sync@.service
  - systemd-journald-varlink@.socket
  - systemd-journald.service.in
  - systemd-journald.socket
  - systemd-journald@.service.in
  - systemd-journald@.socket
  - systemd-kexec.service
  - systemd-localed.service.in
  - systemd-logind-varlink.socket
  - systemd-logind.service.in
  - systemd-loop@.service
  - systemd-machine-id-commit.service
  - systemd-machined.service.in
  - systemd-machined.socket
  - systemd-modules-load.service.in
  - systemd-mountfsd.service.in
  - systemd-mountfsd.socket
  - systemd-mute-console.socket
  - systemd-mute-console@.service
  - systemd-network-generator.service.in
  - systemd-networkd-persistent-storage.service
  - systemd-networkd-resolve-hook.socket
  - systemd-networkd-varlink-metrics.socket
  - systemd-networkd-varlink.socket
  - systemd-networkd-wait-online.service.in
  - systemd-networkd-wait-online@.service.in
  - systemd-networkd.service.in
  - systemd-networkd.socket
  - systemd-nspawn@.service.in
  - systemd-nsresourced.service.in
  - systemd-nsresourced.socket
  - systemd-oomd.service.in
  - systemd-oomd.socket
  - systemd-pcrextend.socket
  - systemd-pcrextend@.service.in
  - systemd-pcrfs-root.service.in
  - systemd-pcrfs@.service.in
  - systemd-pcrlock-file-system.service.in
  - systemd-pcrlock-firmware-code.service.in
  - systemd-pcrlock-firmware-config.service.in
  - systemd-pcrlock-machine-id.service.in
  - systemd-pcrlock-make-policy.service.in
  - systemd-pcrlock-secureboot-authority.service.in
  - systemd-pcrlock-secureboot-policy.service.in
  - systemd-pcrlock.socket
  - systemd-pcrlock@.service.in
  - systemd-pcrmachine.service.in
  - systemd-pcrnvdone.service.in
  - systemd-pcrosseparator.service.in
  - systemd-pcrphase-factory-reset.service.in
  - systemd-pcrphase-initrd.service.in
  - systemd-pcrphase-storage-target-mode.service.in
  - systemd-pcrphase-sysinit.service.in
  - systemd-pcrphase.service.in
  - systemd-pcrproduct.service.in
  - systemd-portabled.service.in
  - systemd-poweroff.service
  - systemd-pstore.service.in
  - systemd-quotacheck-root.service.in
  - systemd-quotacheck@.service.in
  - systemd-random-seed.service.in
  - systemd-reboot.service
  - systemd-remount-fs.service.in
  - systemd-repart.service
  - systemd-repart.socket
  - systemd-repart@.service
  - systemd-report-basic.socket
  - systemd-report-basic@.service.in
  - systemd-report-cgroup.socket
  - systemd-report-cgroup@.service.in
  - systemd-resolved-monitor.socket
  - systemd-resolved-varlink.socket
  - systemd-resolved.service.in
  - systemd-rfkill.service.in
  - systemd-rfkill.socket
  - systemd-soft-reboot.service
  - systemd-storage-block.socket
  - systemd-storage-block@.service.in
  - systemd-storage-fs.socket
  - systemd-storage-fs@.service.in
  - systemd-storagetm.service.in
  - systemd-suspend-then-hibernate.service.in
  - systemd-suspend.service.in
  - systemd-sysctl.service.in
  - systemd-sysext-initrd.service
  - systemd-sysext-sysroot.service
  - systemd-sysext.service
  - systemd-sysext.socket
  - systemd-sysext@.service
  - systemd-sysupdate-reboot.service.in
  - systemd-sysupdate-reboot.timer
  - systemd-sysupdate.service.in
  - systemd-sysupdate.timer
  - systemd-sysupdated.service.in
  - systemd-sysusers.service
  - systemd-time-wait-sync.service.in
  - systemd-timedated.service.in
  - systemd-timesyncd.service.in
  - systemd-tmpfiles-clean.service
  - systemd-tmpfiles-clean.timer
  - systemd-tmpfiles-setup-dev-early.service
  - systemd-tmpfiles-setup-dev.service
  - systemd-tmpfiles-setup.service
  - systemd-tpm2-clear.service.in
  - systemd-tpm2-setup-early.service.in
  - systemd-tpm2-setup.service.in
  - systemd-tpm2-swtpm.service.in
  - systemd-udev-load-credentials.service
  - systemd-udev-settle.service
  - systemd-udev-trigger.service
  - systemd-udevd-control.socket
  - systemd-udevd-kernel.socket
  - systemd-udevd-varlink.socket
  - systemd-udevd.service.in
  - systemd-update-done.service.in
  - systemd-update-utmp.service.in
  - systemd-user-sessions.service.in
  - systemd-userdb-load-credentials.service
  - systemd-userdbd.service.in
  - systemd-userdbd.socket
  - systemd-validatefs@.service.in
  - systemd-vconsole-setup.service.in
  - systemd-vmspawn@.service.in
  - systemd-volatile-root.service.in
  - time-set.target
  - time-sync.target
  - timers.target
  - tmp.mount
  - tpm2.target
  - umount.target
  - usb-gadget.target
  - user-.slice.d/
  - user-runtime-dir@.service.in
  - user.slice
  - user/
  - user@.service.d/
  - user@.service.in
  - user@0.service.d/
  - var-lib-machines.mount
  - veritysetup-pre.target
  - veritysetup.target
- xorg/
  - 50-systemd-user.sh
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `docs/ARCHITECTURE.md`
```markdown
---
title: systemd Repository Architecture
category: Contributing
layout: default
SPDX-License-Identifier: LGPL-2.1-or-later
---

# The systemd Repository Architecture

## Code Map

This document provides a high-level overview of the various components of the systemd repository.

## Source Code

Directories in `src/` provide the implementation of all daemons, libraries and command-line tools shipped by the project.
There are many, and more are constantly added, so we will not enumerate them all here — the directory names are self-explanatory.

### Shared Code

The code that is shared between components is split into a few directories, each with a different purpose:

- 'src/include/uapi/' contains copy of kernel headers we use.
  'src/include/override/' contains wrappers for libc and kernel headers, to provide several missing symbols.

- `src/basic/` and `src/fundamental/` — those directories contain code primitives that are used by all other code.
  `src/fundamental/` is stricter, because it used for EFI and user-space code, while `src/basic/` is only used for user-space code.
  The code in `src/fundamental/` cannot depend on any other code in the tree, and `src/basic/` can depend only on itself and `src/fundamental/`.
  For user-space, a static library is built from this code and linked statically in various places.

- `src/libsystemd/` implements the `libsystemd.so` shared library (also available as static `libsystemd.a`).
  This code may use anything in `src/basic/` or `src/fundamental/`.

- `src/shared/` provides various utilities and code shared between other components that is exposed as the `libsystemd-shared-<nnn>.so` shared library.

The other subdirectories implement individual components.
They may depend only on `src/fundamental/` + `src/basic/`, or also on `src/libsystemd/`, or also on `src/shared/`.

You might wonder what kind of code belongs where.
In general, the rule is that code should be linked as few times as possible, ideally only once.
Thus code that is used by "higher-level" components (e.g. our binaries which are linked to `libsystemd-shared-<nnn>.so`),
would go to a subdirectory specific to that component if it is only used there.
If the code is to be shared between components, it'd go to `src/shared/`.
Shared code that is used by multiple components that do not link to `libsystemd-shared-<nnn>.so` may live either in `src/libsystemd/`, `src/basic/`, or `src/fundamental/`.
Code used only for EFI goes under `src/boot/`, and under `src/fundamental/` if it is shared with non-EFI components.

To summarize:

`src/include/uapi/`
- copy of kernel headers

`src/include/override/`
- wrappers for libc and kernel headers

`src/fundamental/`
- may be used by all code in the tree
- may not use any code outside of `src/fundamental/`

`src/basic/`
- may be used by all code in the tree
- may not use any code outside of `src/fundamental/` and `src/basic/`

`src/libsystemd/`
- may be used by all code in the tree that links to `libsystem.so`
- may not use any code outside of `src/fundamental/`, `src/basic/`, and `src/libsystemd/`

`src/shared/`
- may be used by all code in the tree, except for code in `src/basic/`, `src/libsystemd/`, `src/nss-*`, `src/login/pam_systemd.*`,
  and files under `src/journal/` that end up in `libjournal-client.a` convenience library.
- may not use any code outside of `src/fundamental/`, `src/basic/`, `src/libsystemd/`, `src/shared/`

### PID 1

Code located in `src/core/` implements the main logic of the systemd system (and user) service manager.

BPF helpers written in C and used by PID 1 can be found under `src/core/bpf/`.

#### Implementing Unit Settings

The system and session manager supports a large number of unit settings.
These can generally be configured in three ways:

1. Via textual, INI-style configuration files called *unit* *files*
2. Via D-Bus messages to the manager
3. Via the `systemd-run` and `systemctl set-property` commands

From a user's perspective, the third is a wrapper for the second.
To implement a new unit setting, it is necessary to support all three input methods:

1. *unit* *files* are parsed in `src/core/load-fragment.c`, with many simple and fixed-type unit settings being parsed by common helpers, with the definition in the generator file `src/core/load-fragment-gperf.gperf.in`
2. D-Bus messages are defined and parsed in `src/core/dbus-*.c`
3. `systemd-run` and `systemctl set-property` do client-side parsing and translation into D-Bus messages in `src/shared/bus-unit-util.c`

So that they are exercised by the fuzzing CI, new unit settings should also be listed in the text files under `test/fuzz/fuzz-unit-file/`.

### systemd-udev

Sources for the udev daemon and command-line tool (single binary) can be found under `src/udev/`.

### Unit Tests

Source files found under `src/test/` implement unit-level testing, mostly for modules found in `src/basic/` and `src/shared/`, but not exclusively.
Each test file is compiled in a standalone binary that can be run to exercise the corresponding module.
While most of the tests can be run by any user, some require privileges, and will attempt to clearly log about what they need (mostly in the form of effective capabilities).
These tests are self-contained, and generally safe to run on the host without side effects.

Ideally, every module in `src/basic/` and `src/shared/` should have a corresponding unit test under `src/test/`, exercising every helper function.

### Fuzzing

Fuzzers are a type of unit tests that execute code on an externally-supplied input sample.
Fuzzers are called `fuzz-*`.
Fuzzers for `src/basic/` and `src/shared` live under `src/fuzz/`, and those for other parts of the codebase should be located next to the code they test.

Files under `test/fuzz/` contain input data for fuzzers, one subdirectory for each fuzzer.
Some of the files are "seed corpora", i.e. files that contain lists of settings and input values intended to generate initial coverage, and other files are samples saved by the fuzzing engines when they find an issue.

When adding new input samples under `test/fuzz/*/`, please use some short-but-meaningful names.
Names of meson tests include the input file name and output looks awkward if they are too long.

Fuzzers are invoked primarily in three ways:
firstly, each fuzzer is compiled as a normal executable and executed for each of the input samples under `test/fuzz/` as part of the test suite.
Secondly, fuzzers may be instrumented with sanitizers and invoked as part of the test suite (if `-Dfuzz-tests=true` is configured).
Thirdly, fuzzers are executed through fuzzing engines that try to find new "interesting" inputs through coverage feedback and massive parallelization; see the links for oss-fuzz in [Code quality](/CODE_QUALITY).
For testing and debugging, fuzzers can be executed as any other program, including under `valgrind` or `gdb`.

## Integration Tests

Sources in `test/TEST-*` implement system-level testing for executables, libraries and daemons that are shipped by the project.

Most of those tests should be able to run via `systemd-nspawn`, which is orders-of-magnitude faster than `qemu`, but some tests require privileged operations like using `dm-crypt` or `loopdev`.
They are clearly marked if that is the case.

See [`test/integration-tests/README.md`](https://github.com/systemd/systemd/blob/main/test/integration-tests/README.md) for more specific details.

## hwdb

Rules built in the static hardware database shipped by the project can be found under `hwdb.d/`.
Some of these files are updated automatically, some are filled by contributors.

## Documentation

### systemd.io

Markdown files found under `docs/` are automatically published on the [systemd.io](https://systemd.io) website using Github Pages.
A minimal unit test to ensure the formatting doesn't have errors is included in the `meson test -C build/ github-pages` run as part of the CI.

### Man pages

Manpages for binaries and libraries, and the DBUS interfaces, can be found under `man/` and should ideally be kept in sync with changes to the corresponding binaries and libraries.

### Translations

Translations files for binaries and daemons, provided by volunteers, can be found under `po/` in the usual format.
They are kept up to date by contributors and by automated tools.

## System Configuration files and presets

Presets (or templates from which they are generated) for various daemons and tools can be found under various directories such as
`factory/`, `modprobe.d/`, `network/`, `presets/`, `rules.d/`, `shell-completion/`, `sysctl.d/`, `sysusers.d/`, `tmpfiles.d/`.

## Utilities for Developers

`tools/`, `coccinelle/`, `.github/`, `.semaphore/`, `.mkosi/` host various utilities and scripts that are used by maintainers and developers.
They are not shipped or installed.

# Service Manager Overview

The Service Manager takes configuration in the form of unit files, credentials, kernel command line options and D-Bus commands, and based on those manages the system and spawns other processes.
It runs in system mode as PID1, and in user mode with one instance per user session.

When starting a unit requires forking a new process, configuration for the new process will be serialized and passed over to the new process, created via a posix_spawn() call.
This is done in order to avoid excessive processing after a fork() but before an exec(), which is against glibc's best practices and can also result in a copy-on-write trap.
The new process will start as the `systemd-executor` binary, which will deserialize the configuration and apply all the options (sandboxing, namespacing, cgroup, etc.) before exec'ing the configured executable.

```
 ┌──────┐posix_spawn() ┌───────────┐execve() ┌────────┐
 │ PID1 ├─────────────►│sd-executor├────────►│program │
 └──────┘  (memfd)     └───────────┘         └────────┘
```

```

### Source: `README.md`
```markdown
![Systemd](http://brand.systemd.io/assets/page-logo.png)

System and Service Manager

[![OBS Packages Status](https://build.opensuse.org/projects/system:systemd/packages/systemd/badge.svg?type=default)](https://build.opensuse.org/project/show/system:systemd)<br/>
[![Semaphore CI 2.0 Build Status](https://the-real-systemd.semaphoreci.com/badges/systemd/branches/main.svg?style=shields)](https://the-real-systemd.semaphoreci.com/projects/systemd)<br/>
[![Coverity Scan Status](https://scan.coverity.com/projects/350/badge.svg)](https://scan.coverity.com/projects/systemd)<br/>
[![OSS-Fuzz Status](https://oss-fuzz-build-logs.storage.googleapis.com/badges/systemd.svg)](https://oss-fuzz-build-logs.storage.googleapis.com/index.html#systemd)<br/>
[![CIFuzz](https://github.com/systemd/systemd/actions/workflows/cifuzz.yml/badge.svg)](https://github.com/systemd/systemd/actions/workflows/cifuzz.yml)</br>
[![CII Best Practices](https://bestpractices.coreinfrastructure.org/projects/1369/badge)](https://bestpractices.coreinfrastructure.org/projects/1369)<br/>
[![Fossies codespell report](https://fossies.org/linux/test/systemd-main.tar.gz/codespell.svg)](https://fossies.org/linux/test/systemd-main.tar.gz/codespell.html)</br>
[![Translation status](https://translate.fedoraproject.org/widget/systemd/svg-badge.svg)](https://translate.fedoraproject.org/engage/systemd/)</br>
[![Coverage Status](https://coveralls.io/repos/github/systemd/systemd/badge.svg?branch=main)](https://coveralls.io/github/systemd/systemd?branch=main)</br>
[![Packaging status](https://repology.org/badge/tiny-repos/systemd.svg)](https://repology.org/project/systemd/versions)</br>
[![OpenSSF Scorecard](https://api.securityscorecards.dev/projects/github.com/systemd/systemd/badge)](https://securityscorecards.dev/viewer/?platform=github.com&org=systemd&repo=systemd)

## Details

Most documentation is available on [systemd's web site](https://systemd.io/).

Assorted, older, general information about systemd can be found in the [systemd Wiki](https://www.freedesktop.org/wiki/Software/systemd).

Information about build requirements is provided in the [README file](README).

Consult our [NEWS file](NEWS) for information about what's new in the most recent systemd versions.

Please see the [Code Map](docs/ARCHITECTURE.md) for information about this repository's layout and content.

Please see the [Hacking guide](docs/HACKING.md) for information on how to hack on systemd and test your modifications.

Please see our [Contribution Guidelines](docs/CONTRIBUTING.md) for more information about filing GitHub Issues and posting GitHub Pull Requests.

When preparing patches for systemd, please follow our [Coding Style Guidelines](docs/CODING_STYLE.md).

If you are looking for support, please contact our [mailing list](https://lists.freedesktop.org/mailman/listinfo/systemd-devel), join our [IRC channel #systemd on libera.chat](https://web.libera.chat/#systemd) or [Matrix channel](https://matrix.to/#/#systemd-project:matrix.org)

Stable branches with backported patches are available in the [stable repo](https://github.com/systemd/systemd-stable).

We have a security bug bounty program sponsored by the [Sovereign Tech Fund](https://www.sovereigntechfund.de/) hosted on [YesWeHack](https://yeswehack.com/programs/systemd-bug-bounty-program)

Repositories with distribution packages built from git main are [available on OBS](https://software.opensuse.org//download.html?project=system%3Asystemd&package=systemd),
and also repositories with [packages built from the latest stable release](https://software.opensuse.org//download.html?project=system%3Asystemd%3Astable&package=systemd)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
