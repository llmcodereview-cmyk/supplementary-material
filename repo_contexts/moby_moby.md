# Technical System Context: moby/moby

**Repository URL:** https://github.com/moby/moby
**Primary Language:** Go
**Description:** The Moby Project - a collaborative project for the container ecosystem to assemble container-based systems

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .codecov.yml
- .devcontainer/
  - devcontainer.json
- .dockerignore
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - actions/
  - labeler.yml
  - renovate.json5
  - workflows/
- .gitignore
- .golangci.yml
- .mailmap
- AUTHORS
- CONTRIBUTING.md
- Dockerfile
- Dockerfile.simple
- Dockerfile.windows
- LICENSE
- MAINTAINERS
- Makefile
- NOTICE
- README.md
- ROADMAP.md
- SECURITY.md
- TESTING.md
- api/
  - Dockerfile
  - LICENSE
  - Makefile
  - README.md
  - doc.go
  - docs/
  - go.mod
  - go.sum
  - pkg/
  - releases/
  - scripts/
  - swagger-gen.yaml
  - swagger.yaml
  - templates/
  - types/
  - validate/
- client/
  - LICENSE
  - README.md
  - auth.go
  - build_cancel.go
  - build_prune.go
  - checkpoint_create.go
  - checkpoint_create_test.go
  - checkpoint_list.go
  - checkpoint_list_test.go
  - checkpoint_remove.go
  - checkpoint_remove_test.go
  - client.go
  - client_example_test.go
  - client_interfaces.go
  - client_mock_test.go
  - client_options.go
  - client_options_test.go
  - client_responsehook.go
  - client_test.go
  - client_unix.go
  - client_windows.go
  - config_create.go
  - config_create_test.go
  - config_inspect.go
  - config_inspect_test.go
  - config_list.go
  - config_list_test.go
  - config_remove.go
  - config_remove_test.go
  - config_update.go
  - config_update_test.go
  - container_attach.go
  - container_commit.go
  - container_commit_test.go
  - container_copy.go
  - container_copy_test.go
  - container_create.go
  - container_create_opts.go
  - container_create_test.go
  - container_diff.go
  - container_diff_opts.go
  - container_diff_test.go
  - container_exec.go
  - container_exec_test.go
  - container_export.go
  - container_export_test.go
  - container_inspect.go
  - container_inspect_test.go
  - container_kill.go
  - container_kill_test.go
  - container_list.go
  - container_list_test.go
  - container_logs.go
  - container_logs_example_test.go
  - container_logs_test.go
  - container_pause.go
  - container_pause_test.go
  - container_prune.go
  - container_prune_test.go
  - container_remove.go
  - container_remove_test.go
  - container_rename.go
  - container_rename_test.go
  - container_resize.go
  - container_resize_test.go
  - container_restart.go
  - container_restart_test.go
  - container_start.go
  - container_start_test.go
  - container_stats.go
  - container_stats_test.go
  - container_stop.go
  - container_stop_test.go
  - container_top.go
  - container_top_test.go
  - container_unpause.go
  - container_unpause_test.go
  - container_update.go
  - container_update_test.go
  - container_wait.go
  - container_wait_example_test.go
  - container_wait_test.go
  - distribution_inspect.go
  - distribution_inspect_test.go
  - envvars.go
  - errors.go
  - filters.go
  - filters_test.go
  - go.mod
  - go.sum
  - hijack.go
  - hijack_test.go
  - image_build.go
  - image_build_opts.go
  - image_build_test.go
  - image_history.go
  - image_history_opts.go
  - image_history_test.go
  - image_import.go
  - image_import_opts.go
  - image_import_test.go
  - image_inspect.go
  - image_inspect_opts.go
  - image_inspect_test.go
  - image_list.go
  - image_list_opts.go
  - image_list_test.go
  - image_load.go
  - image_load_opts.go
  - image_load_test.go
  - image_prune.go
  - image_prune_test.go
  - image_pull.go
  - image_pull_opts.go
  - image_pull_test.go
  - image_push.go
  - image_push_opts.go
  - image_push_test.go
  - image_remove.go
  - image_remove_opts.go
  - image_remove_test.go
  - image_save.go
  - image_save_opts.go
  - image_save_test.go
  - image_search.go
  - image_search_opts.go
  - image_search_test.go
  - image_tag.go
  - image_tag_test.go
  - internal/
  - login.go
  - network_connect.go
  - network_connect_test.go
  - network_create.go
  - network_create_test.go
  - network_disconnect.go
  - network_disconnect_test.go
  - network_inspect.go
  - network_inspect_opts.go
  - network_inspect_test.go
  - network_list.go
  - network_list_opts.go
  - network_list_test.go
  - network_prune.go
  - network_prune_test.go
  - network_remove.go
  - network_remove_test.go
  - node_inspect.go
  - node_inspect_test.go
  - node_list.go
  - node_list_test.go
  - node_remove.go
  - node_remove_test.go
  - node_update.go
  - node_update_test.go
  - ping.go
  - ping_test.go
  - pkg/
  - plugin_create.go
  - plugin_disable.go
  - plugin_disable_test.go
  - plugin_enable.go
  - plugin_enable_test.go
  - plugin_inspect.go
  - plugin_inspect_test.go
  - plugin_install.go
  - plugin_list.go
  - plugin_list_test.go
  - plugin_push.go
  - plugin_push_test.go
  - plugin_remove.go
  - plugin_remove_test.go
  - plugin_set.go
  - plugin_set_test.go
  - plugin_upgrade.go
  - releases/
  - request.go
  - request_test.go
  - secret_create.go
  - secret_create_test.go
  - secret_inspect.go
  - secret_inspect_test.go
  - secret_list.go
  - secret_list_test.go
  - secret_remove.go
  - secret_remove_test.go
  - secret_update.go
  - secret_update_test.go
  - service_create.go
  - service_create_test.go
  - service_inspect.go
  - service_inspect_test.go
  - service_list.go
  - service_list_test.go
  - service_logs.go
  - service_logs_example_test.go
  - service_logs_test.go
  - service_remove.go
  - service_remove_test.go
  - service_update.go
  - service_update_test.go
  - swarm_get_unlock_key.go
  - swarm_get_unlock_key_test.go
  - swarm_init.go
  - swarm_init_test.go
  - swarm_inspect.go
  - swarm_inspect_test.go
  - swarm_join.go
  - swarm_join_test.go
  - swarm_leave.go
  - swarm_leave_test.go
  - swarm_unlock.go
  - swarm_unlock_test.go
  - swarm_update.go
  - swarm_update_test.go
  - system_disk_usage.go
  - system_disk_usage_test.go
  - system_events.go
  - system_events_test.go
  - system_info.go
  - system_info_test.go
  - task_inspect.go
  - task_inspect_test.go
  - task_list.go
  - task_list_test.go
  - task_logs.go
  - testdata/
  - utils.go
  - utils_test.go
  - version.go
  - volume_create.go
  - volume_create_test.go
  - volume_inspect.go
  - volume_inspect_test.go
  - volume_list.go
  - volume_list_test.go
  - volume_prune.go
  - volume_prune_test.go
  - volume_remove.go
  - volume_remove_test.go
  - volume_update.go
  - volume_update_test.go
- cmd/
  - docker-proxy/
  - dockerd/
- contrib/
  - README.md
  - apparmor/
  - busybox/
  - check-config.sh
  - dockerd-rootless-setuptool.sh
  - dockerd-rootless.sh
  - dockerize-disk.sh
  - download-frozen-image-v2.sh
  - init/
  - nnp-test/
  - nuke-graph-directory.sh
  - otel/
  - selinux/
  - syscall-test/
  - systemd-sysusers/
  - wireshark/
- daemon/
  - apparmor_default.go
  - apparmor_default_unsupported.go
  - archive.go
  - archive_tarcopyoptions.go
  - archive_tarcopyoptions_unix.go
  - archive_unix.go
  - archive_windows.go
  - attach.go
  - auth.go
  - build.go
  - builder/
  - cdi.go
  - changes.go
  - checkpoint.go
  - cluster.go
  - cluster/
  - command/
  - commit.go
  - config/
  - configs.go
  - container.go
  - container/
  - container_linux.go
  - container_operations.go
  - container_operations_test.go
  - container_operations_unix.go
  - container_operations_windows.go
  - container_unix_test.go
  - container_windows.go
  - containerd/
  - containerfs_linux.go
  - containerfs_linux_test.go
  - content.go
  - create.go
  - create_unix.go
  - create_windows.go
  - daemon.go
  - daemon_linux.go
  - daemon_linux_test.go
  - daemon_test.go
  - daemon_unix.go
  - daemon_unix_test.go
  - daemon_unsupported.go
  - daemon_windows.go
  - daemon_windows_test.go
  - debugtrap_unix.go
  - debugtrap_unsupported.go
  - debugtrap_windows.go
  - delete.go
  - delete_test.go
  - dependency.go
  - devices.go
  - devices_amd_linux.go
  - devices_linux.go
  - devices_nonlinux.go
  - devices_nvidia_linux.go
  - devices_test.go
  - disk_usage.go
  - errors.go
  - errors_test.go
  - events.go
  - events/
  - events_test.go
  - exec.go
  - exec_linux.go
  - exec_linux_test.go
  - exec_windows.go
  - export.go
  - graphdriver/
  - health.go
  - health_test.go
  - hosts.go
  - hosts_test.go
  - id.go
  - image_service.go
  - image_store_choice.go
  - image_store_choice_test.go
  - images/
  - info.go
  - info_unix.go
  - info_unix_test.go
  - info_windows.go
  - initlayer/
  - inspect.go
  - inspect_test.go
  - internal/
  - keys.go
  - keys_unsupported.go
  - kill.go
  - libnetwork/
  - licensing.go
  - licensing_test.go
  - links.go
  - links/
  - list.go
  - list_test.go
  - list_unix.go
  - list_windows.go
  - listeners/
  - logdrivers_linux.go
  - logdrivers_windows.go
  - logger/
  - logs.go
  - logs_test.go
  - migration.go
  - migration_test.go
  - monitor.go
  - mounts.go
  - names.go
  - names/
  - network.go
  - network/
  - network_test.go
  - network_windows.go
  - oci_linux.go
  - oci_linux_test.go
  - oci_opts.go
  - oci_utils.go
  - oci_windows.go
  - oci_windows_test.go
  - pause.go
  - pkg/
  - prune.go
  - reload.go
  - reload_test.go
  - reload_unix.go
  - reload_windows.go
  - rename.go
  - resize.go
  - resize_test.go
  - restart.go
  - runtime_unix.go
  - runtime_unix_test.go
  - runtime_windows.go
  - seccomp_linux.go
  - seccomp_linux_test.go
  - seccomp_unsupported.go
  - secrets.go
  - server/
  - snapshotter/
  - start.go
  - start_linux.go
  - start_notlinux.go
  - start_unix.go
  - start_windows.go
  - stats.go
  - stats/
  - stats_collector.go
  - stats_unix.go
  - stats_unix_test.go
  - stats_windows.go
  - stop.go
  - testdata/
  - top_unix.go
  - top_unix_test.go
  - top_windows.go
  - unpause.go
  - update.go
  - update_linux.go
  - update_linux_test.go
  - update_windows.go
  - volume/
  - volumes.go
  - volumes_linux.go
  - volumes_linux_test.go
  - volumes_unit_test.go
  - volumes_unix.go
  - volumes_windows.go
  - wait.go
  - workdir.go
- docker-bake.hcl
- dockerversion/
  - useragent.go
  - useragent_test.go
  - version_lib.go
- docs/
  - api/
  - cluster_volumes.md
  - contributing/
  - static_files/
- errdefs/
  - defs.go
  - doc.go
  - helpers.go
  - helpers_test.go
- go.mod
- go.sum
- hack/
  - README.md
  - buildkit-ref
  - dev.sh
  - dind
  - dind-systemd
  - dockerfile/
  - dockerfiles/
  - generate-authors.sh
  - generate-test-certs.sh
  - generate-test-rogue-certs.sh
  - make.ps1
  - make.sh
  - make/
  - test/
  - validate/
  - vendor.sh
- integration-cli/
  - benchmark_test.go
  - check_test.go
  - checker/
  - cli/
  - daemon/
  - daemon_swarm_hack_test.go
  - docker_api_attach_test.go
  - docker_api_build_test.go
  - docker_api_build_windows_test.go
  - docker_api_containers_test.go
  - docker_api_containers_unix_test.go
  - docker_api_containers_windows_test.go
  - docker_api_exec_resize_test.go
  - docker_api_exec_test.go
  - docker_api_images_test.go
  - docker_api_inspect_test.go
  - docker_api_logs_test.go
  - docker_api_network_test.go
  - docker_api_stats_test.go
  - docker_api_swarm_node_test.go
  - docker_api_swarm_service_test.go
  - docker_api_swarm_test.go
  - docker_api_test.go
  - docker_cli_attach_test.go
  - docker_cli_attach_unix_test.go
  - docker_cli_build_test.go
  - docker_cli_build_unix_test.go
  - docker_cli_by_digest_test.go
  - docker_cli_commit_test.go
  - docker_cli_cp_from_container_test.go
  - docker_cli_cp_test.go
  - docker_cli_cp_to_container_test.go
  - docker_cli_cp_to_container_unix_test.go
  - docker_cli_cp_utils_test.go
  - docker_cli_create_test.go
  - docker_cli_daemon_plugins_test.go
  - docker_cli_daemon_test.go
  - docker_cli_events_test.go
  - docker_cli_events_unix_test.go
  - docker_cli_exec_test.go
  - docker_cli_exec_unix_test.go
  - docker_cli_external_volume_driver_test.go
  - docker_cli_health_test.go
  - docker_cli_history_test.go
  - docker_cli_images_test.go
  - docker_cli_import_test.go
  - docker_cli_info_test.go
  - docker_cli_info_unix_test.go
  - docker_cli_inspect_test.go
  - docker_cli_links_test.go
  - docker_cli_login_test.go
  - docker_cli_logout_test.go
  - docker_cli_logs_test.go
  - docker_cli_netmode_test.go
  - docker_cli_network_test.go
  - docker_cli_network_unix_test.go
  - docker_cli_plugins_logdriver_test.go
  - docker_cli_plugins_test.go
  - docker_cli_port_test.go
  - docker_cli_proxy_test.go
  - docker_cli_prune_test.go
  - docker_cli_prune_unix_test.go
  - docker_cli_ps_test.go
  - docker_cli_pull_local_test.go
  - docker_cli_pull_test.go
  - docker_cli_push_test.go
  - docker_cli_registry_user_agent_test.go
  - docker_cli_restart_test.go
  - docker_cli_rmi_test.go
  - docker_cli_run_test.go
  - docker_cli_run_unix_test.go
  - docker_cli_save_load_test.go
  - docker_cli_save_load_unix_test.go
  - docker_cli_search_test.go
  - docker_cli_service_create_test.go
  - docker_cli_service_health_test.go
  - docker_cli_service_logs_test.go
  - docker_cli_service_scale_test.go
  - docker_cli_sni_test.go
  - docker_cli_start_test.go
  - docker_cli_stats_test.go
  - docker_cli_swarm_test.go
  - docker_cli_swarm_unix_test.go
  - docker_cli_top_test.go
  - docker_cli_update_test.go
  - docker_cli_update_unix_test.go
  - docker_cli_userns_test.go
  - docker_cli_v2_only_test.go
  - docker_cli_volume_test.go
  - docker_hub_pull_suite_test.go
  - docker_utils_test.go
  - environment/
  - events_utils_test.go
  - fixtures/
  - fixtures_linux_daemon_test.go
  - requirements_test.go
  - requirements_unix_test.go
  - requirements_windows_test.go
  - test_vars_test.go
  - test_vars_unix_test.go
  - test_vars_windows_test.go
  - testdata/
  - utils_test.go
  - utils_unix_test.go
  - utils_windows_test.go
- integration/
  - build/
  - capabilities/
  - config/
  - container/
  - daemon/
  - doc.go
  - image/
  - internal/
  - network/
  - networking/
  - plugin/
  - secret/
  - service/
  - session/
  - system/
  - testdata/
  - volume/
- internal/
  - iterutil/
  - namesgenerator/
  - sliceutil/
  - test/
  - testutil/
  - tools/
- man/
  - .gitignore
  - Makefile
  - README.md
  - dockerd.8.md
  - go.mod
  - go.sum
  - tools.go
  - vendor/
- otelcol-ci-config.yml
- pkg/
  - README.md
  - authorization/
  - homedir/
  - ioutils/
  - longpath/
  - meminfo/
  - parsers/
  - pidfile/
  - plugingetter/
  - plugins/
  - pools/
  - process/
  - sysinfo/
  - tailfile/
  - useragent/
- project/
  - BRANCHES-AND-TAGS.md
  - GOVERNANCE.md
  - ISSUE-TRIAGE.md
  - PACKAGERS.md
  - PATCH-RELEASES.md
  - PRINCIPLES.md
  - README.md
  - RELEASE-PROCESS.md
  - REVIEWING.md
- releases/
  - versions.yaml
- vendor/
  - cloud.google.com/
  - code.cloudfoundry.org/
  - cyphar.com/
  - dario.cat/
  - github.com/
  - go.etcd.io/
  - go.opencensus.io/
  - go.opentelemetry.io/
  - go.uber.org/
  - go.yaml.in/
  - golang.org/
  - google.golang.org/
  - gopkg.in/
  - gotest.tools/
  - modules.txt
  - pgregory.net/
  - resenje.org/
  - sigs.k8s.io/
  - tags.cncf.io/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `go.mod`
```mod
module github.com/moby/moby/v2

go 1.25.5

require (
	cloud.google.com/go/compute/metadata v0.9.0
	cloud.google.com/go/logging v1.13.2
	dario.cat/mergo v1.0.2
	github.com/AdaLogics/go-fuzz-headers v0.0.0-20240806141605-e8a1dd7889d6
	github.com/Azure/go-ansiterm v0.0.0-20250102033503-faa5f7b0171c
	github.com/Graylog2/go-gelf v0.0.0-20191017102106-1550ee647df0 // head of v2 branch
	github.com/Microsoft/go-winio v0.6.2
	github.com/Microsoft/hcsshim v0.14.1
	github.com/RackSec/srslog v0.0.0-20180709174129-a4725f04ec91
	github.com/aws/aws-sdk-go-v2 v1.41.6
	github.com/aws/aws-sdk-go-v2/config v1.32.16
	github.com/aws/aws-sdk-go-v2/credentials v1.19.15
	github.com/aws/aws-sdk-go-v2/feature/ec2/imds v1.18.22
	github.com/aws/aws-sdk-go-v2/service/cloudwatchlogs v1.71.0
	github.com/aws/smithy-go v1.25.1
	github.com/cloudflare/cfssl v1.6.5
	github.com/containerd/cgroups/v3 v3.1.3
	github.com/containerd/containerd/api v1.10.0
	github.com/containerd/containerd/v2 v2.2.3
	github.com/containerd/continuity v0.5.0
	github.com/containerd/errdefs v1.0.0
	github.com/containerd/fifo v1.1.0
	github.com/containerd/log v0.1.0
	github.com/containerd/nri v0.11.0
	github.com/containerd/platforms v1.0.0-rc.2
	github.com/containerd/typeurl/v2 v2.2.3
	github.com/coreos/go-systemd/v22 v22.7.0
	github.com/cpuguy83/tar2go v0.3.1
	github.com/creack/pty v1.1.24
	github.com/distribution/reference v0.6.0
	github.com/docker/distribution v2.8.3+incompatible
	github.com/docker/go-connections v0.7.0
	github.com/docker/go-events v0.0.0-20250808211157-605354379745
	github.com/docker/go-metrics v0.0.1
	github.com/docker/go-units v0.5.0
	github.com/fluent/fluent-logger-golang v1.10.1
	github.com/godbus/dbus/v5 v5.2.2
	github.com/gogo/protobuf v1.3.2
	github.com/golang/gddo v0.0.0-20210115222349-20d68f94ee1f
	github.com/golang/protobuf v1.5.4
	github.com/google/go-cmp v0.7.0
	github.com/google/uuid v1.6.0
	github.com/gorilla/mux v1.8.1
	github.com/hashicorp/go-immutable-radix/v2 v2.1.0
	github.com/hashicorp/go-memdb v1.3.5
	github.com/hashicorp/memberlist v0.5.4
	github.com/hashicorp/serf v0.10.2
	github.com/in-toto/in-toto-golang v0.10.0
	github.com/ishidawataru/sctp v0.0.0-20251114114122-19ddcbc6aae2
	github.com/miekg/dns v1.1.72
	github.com/mistifyio/go-zfs/v4 v4.0.0
	github.com/mitchellh/copystructure v1.2.0
	github.com/moby/buildkit v0.29.0
	github.com/moby/docker-image-spec v1.3.1
	github.com/moby/go-archive v0.2.0
	github.com/moby/ipvs v1.1.0
	github.com/moby/locker v1.0.1
	github.com/moby/moby/api v1.54.2
	github.com/moby/moby/client v0.4.1
	github.com/moby/patternmatcher v0.6.1
	github.com/moby/policy-helpers v0.0.0-20260324161837-b7c0b994300b
	github.com/moby/profiles/apparmor v0.2.0
	github.com/moby/profiles/seccomp v0.2.2
	github.com/moby/pubsub v1.0.0
	github.com/moby/swarmkit/v2 v2.1.2
	github.com/moby/sys/atomicwriter v0.1.0
	github.com/moby/sys/mount v0.3.4
	github.com/moby/sys/mountinfo v0.7.2
	github.com/moby/sys/reexec v0.1.0
	github.com/moby/sys/sequential v0.6.0
	github.com/moby/sys/signal v0.7.1
	github.com/moby/sys/symlink v0.3.0
	github.com/moby/sys/user v0.4.0
	github.com/moby/sys/userns v0.1.0
	github.com/moby/term v0.5.2
	github.com/opencontainers/cgroups v0.0.6
	github.com/opencontainers/go-digest v1.0.0
	github.com/opencontainers/image-spec v1.1.1
	github.com/opencontainers/runtime-spec v1.3.0
	github.com/opencontainers/selinux v1.13.1
	github.com/pelletier/go-toml/v2 v2.3.0
	github.com/pkg/errors v0.9.1
	github.com/prometheus/client_golang v1.23.2
	github.com/rootless-containers/rootlesskit/v3 v3.0.0
	github.com/sirupsen/logrus v1.9.4
	github.com/spf13/cobra v1.10.2
	github.com/spf13/pflag v1.0.10
	github.com/tonistiigi/go-archvariant v1.0.0
	github.com/vbatts/tar-split v0.12.3
	github.com/vishvananda/netlink v1.3.1
	github.com/vishvananda/netns v0.0.5
	go.etcd.io/bbolt v1.4.3
	go.opentelemetry.io/contrib/instrumentation/google.golang.org/grpc/otelgrpc v0.68.0
	go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp v0.68.0
	go.opentelemetry.io/contrib/processors/baggagecopy v0.16.0
	go.opentelemetry.io/otel v1.43.0
	go.opentelemetry.io/otel/bridge/opencensus v1.43.0
	go.opentelemetry.io/otel/exporters/otlp/otlptrace/otlptracehttp v1.43.0
	go.opentelemetry.io/otel/sdk v1.43.0
	go.opentelemetry.io/otel/trace v1.43.0
	golang.org/x/net v0.53.0
	golang.org/x/sync v0.20.0
	golang.org/x/sys v0.43.0
	golang.org/x/text v0.36.0
	golang.org/x/time v0.15.0
	google.golang.org/genproto/googleapis/api v0.0.0-20260401024825-9d38bb4040a9
	google.golang.org/grpc v1.80.0
	google.golang.org/protobuf v1.36.11
	gotest.tools/v3 v3.5.2
	pgregory.net/rapid v1.2.0
	resenje.org/singleflight v0.4.3
	tags.cncf.io/container-device-interface v1.1.0
)

require (
	cloud.google.com/go v0.123.0 // indirect
	cloud.google.com/go/auth v0.18.2 // indirect
	cloud.google.com/go/auth/oauth2adapt v0.2.8 // indirect
	cloud.google.com/go/longrunning v0.8.0 // indirect
	code.cloudfoundry.org/clock v1.60.0 // indirect
	cyphar.com/go-pathrs v0.2.1 // indirect
	github.com/Azure/azure-sdk-for-go/sdk/azcore v1.21.0 // indirect
	github.com/Azure/azure-sdk-for-go/sdk/internal v1.11.2 // indirect
	github.com/Azure/azure-sdk-for-go/sdk/storage/azblob v1.5.0 // indirect
	github.com/ProtonMail/go-crypto v1.3.0 // indirect
	github.com/agext/levenshtein v1.2.3 // indirect
	github.com/anchore/go-struct-converter v0.1.0 // indirect
	github.com/armon/circbuf v0.0.0-20190214190532-5111143e8da2 // indirect
	github.com/armon/go-metrics v0.4.1 // indirect
	github.com/asaskevich/govalidator v0.0.0-20230301143203-a9d515a09cc2 // indirect
	github.com/aws/aws-sdk-go-v2/aws/protocol/eventstream v1.7.9 // indirect
	github.com/aws/aws-sdk-go-v2/internal/configsources v1.4.22 // indirect
	github.com/aws/aws-sdk-go-v2/internal/endpoints/v2 v2.7.22 // indirect
	github.com/aws/aws-sdk-go-v2/internal/v4a v1.4.23 // indirect
	github.com/aws/aws-sdk-go-v2/service/internal/accept-encoding v1.13.8 // indirect
	github.com/aws/aws-sdk-go-v2/service/internal/presigned-url v1.13.
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contribute to the Moby Project

Want to hack on the Moby Project? Awesome! We have a contributor's guide that explains
[setting up a development environment and the contribution
process](docs/contributing/). 

[![Contributors guide](docs/static_files/contributors.png)](docs/contributing/who-written-for.md)

This page contains information about reporting issues as well as some tips and
guidelines useful to experienced open source contributors. Finally, make sure
you read our [community guidelines](#moby-community-guidelines) before you
start participating.

## Topics

* [Reporting Security Issues](#reporting-security-issues)
* [Design and Cleanup Proposals](#design-and-cleanup-proposals)
* [Reporting Issues](#reporting-other-issues)
* [Quick Contribution Tips and Guidelines](#quick-contribution-tips-and-guidelines)
* [Community Guidelines](#moby-community-guidelines)

## Reporting security issues

The Moby maintainers take security seriously. If you discover a security
issue, please bring it to their attention right away!

Please **DO NOT** file a public issue, instead send your report privately to
[security@docker.com](mailto:security@docker.com).

Security reports are greatly appreciated and we will publicly thank you for it,
although we keep your name confidential if you request it. We also like to send
gifts&mdash;if you're into schwag, make sure to let us know. We currently do not
offer a paid security bounty program, but are not ruling it out in the future.


## Reporting other issues

A great way to contribute to the project is to send a detailed report when you
encounter an issue. We always appreciate a well-written, thorough bug report,
and will thank you for it!

Check that [our issue database](https://github.com/moby/moby/issues)
doesn't already include that problem or suggestion before submitting an issue.
If you find a match, you can use the "subscribe" button to get notified on
updates. Do *not* leave random "+1" or "I have this too" comments, as they
only clutter the discussion, and don't help resolving it. However, if you
have ways to reproduce the issue or have additional information that may help
resolving the issue, please leave a comment.

When reporting issues, always include:

* The output of `docker version`.
* The output of `docker info`.

Also include the steps required to reproduce the problem if possible and
applicable. This information will help us review and fix your issue faster.
When sending lengthy log-files, consider posting them as a gist (https://gist.github.com).
Don't forget to remove sensitive data from your logfiles before posting (you can
replace those parts with "REDACTED").

## Quick contribution tips and guidelines

This section gives the experienced contributor some tips and guidelines.

### Pull requests are always welcome

Not sure if that typo is worth a pull request? Found a bug and know how to fix
it? Do it! We will appreciate it. Any significant improvement should be
documented as [a GitHub issue](https://github.com/moby/moby/issues) before
anybody starts working on it.

We are always thrilled to receive pull requests. We do our best to process them
quickly. If your pull request is not accepted on the first try,
don't get discouraged! Our [contributor's guide](docs/contributing/README.md) explains [the review process we
use for simple changes](project/REVIEWING.md).

### Design and cleanup proposals

You can propose new designs for existing Docker features. You can also design
entirely new features. We really appreciate contributors who want to refactor or
otherwise cleanup our project. For information on making these types of
contributions, see [the advanced contribution
section](#design-and-cleanup-proposals) in
the contributors guide.

### Where to put your changes

You can make changes to any Go package within Moby outside of the vendor directory. There are no
restrictions on packages but a few guidelines to follow for deciding on making these changes.
When adding new packages, first consider putting them in an internal directory to prevent
unintended importing from other modules. Code changes should either go under `api`, `client`,
or `daemon` modules, or one of the integration test directories.

Try to put a new package under the appropriate directories. The root directory is reserved for
configuration and build files, no source files will be accepted in the root.

- `api` - All types shared by client and daemon along with swagger definitions.
- `client` - All Go files for the docker client
- `contrib` - Files, configurations, and packages related to external tools or libraries
- `daemon` - All Go files and packages for building the daemon
- `docs` - All Moby technical documentation using markdown
- `hack` - All scripts used for testing, development, and CI
- `integration` - Testing the integration of the API, client, and daemon
- `integration-cli` - Deprecated integration tests of the docker cli with the daemon, no new tests allowed
- `pkg` - Legacy Go packages used externally, no new packages should be added here
- `project` - All files related to Moby project governance
- `vendor` - Autogenerated vendor files from `make vendor` command, do not manually edit files here

The daemon module has many subpackages. Consider putting new packages under one of these
directories.

- `daemon/cmd` - All Go main packages and the packages used only for that main package
- `daemon/internal` - All utility packages used by daemon and not intended for external use
- `daemon/man`- All Moby reference manuals used for the `man` command
- `daemon/plugins` - All included daemon plugins which are intended to be registered via init
- `daemon/pkg` - All libraries used by daemon and for integration testing
- `daemon/version` - Version package with the current daemon version

### Connect with other Moby Project contributors

<table class="tg">
  <col width="45%">
  <col width="65%">
  <tr>
    <td>Forums</td>
    <td>
      A public forum for users to discuss questions and explore current design patterns and
      best practices about all the Moby projects. To participate, log in with your Github
      account or create an account at <a href="https://forums.mobyproject.org" target="_blank">https://forums.mobyproject.org</a>.
    </td>
  </tr>
  <tr>
    <td>Slack</td>
    <td>
      <p>
        Register for the Docker Community Slack at
	<a href="https://dockr.ly/comm-slack" target="_blank">https://dockr.ly/comm-slack</a>.
        We use the #moby-project channel for general discussion, and there are separate channels for other Moby projects such as #containerd.
      </p>
    </td>
  </tr>
  <tr>
    <td>Twitter</td>
    <td>
      You can follow <a href="https://twitter.com/moby/" target="_blank">Moby Project Twitter feed</a>
      to get updates on our products. You can also tweet us questions or just
      share blogs or stories.
    </td>
  </tr>
</table>


### Conventions

Fork the repository and make changes on your fork in a feature branch:

- If it's a bug fix branch, name it XXXX-something where XXXX is the number of
	the issue. 
- If it's a feature branch, create an enhancement issue to announce
	your intentions, and name it XXXX-something where XXXX is the number of the
	issue.

Submit tests for your changes. See [TESTING.md](./TESTING.md) for details.

If your changes need integration tests, write them against the API. The `cli`
integration tests are slowly either migrated to API tests or moved away as unit
tests in `docker/cli` and end-to-end tests for Docker.

Update the documentation when creating or modifying features. Test your
documentation changes for clarity, concision, and correctness, as well as a
clean documentation build. See our contributors guide for [our style
guide](https://github.com/docker/docs/blob/main/STYLE.md) and instructions on [building
the documentation](https://docs.docker.com/).

Write clean code. Universally formatted code promotes ease of writing, reading,
and maintenance. Always run `gofmt -s -w file.go` on each changed file before
committing your changes. Most editors have plug-ins that do this automatically.

Pull request descriptions should be as clear as possible and include a reference
to all the issues that they address.

### Successful Changes

Before contributing large or high impact changes, make the effort to coordinate
with the maintainers of the project before submitting a pull request. This
prevents you from doing extra work that may or may not be merged.

Large PRs that are just submitted without any prior communication are unlikely
to be successful.

While pull requests are the methodology for submitting changes to code, changes
are much more likely to be accepted if they are accompanied by additional
engineering work. While we don't define this explicitly, most of these goals
are accomplished through communication of the design goals and subsequent
solutions. Often times, it helps to first state the problem before presenting
solutions.

Typically, the best methods of accomplishing this are to submit an issue,
stating the problem. This issue can include a problem statement and a
checklist with requirements. If solutions are proposed, alternatives should be
listed and eliminated. Even if the criteria for elimination of a solution is
frivolous, say so.

Larger changes typically work best with design documents. These are focused on
providing context to the design at the time the feature was conceived and can
inform future documentation contributions.

### Commit Messages

Commit messages must start with a capitalized and short summary (max. 50 chars)
written in the imperative, followed by an optional, more detailed explanatory
text which is separated from the summary by an empty line.

Commit messages should follow best practices, including explaining the context
of the problem and how it was solved, including in caveats or follow up changes
required. They should tell the story of the change and provide readers
understanding of what led to it.

If you're lost about what this even means, please see [How to Write a Git
Commit Message](http://chris.beams.io/posts/git-commit/) for a start.

In practice, the best approach to maintaining a nice commit message is to
leverage a `git add -p` and `git commit --amend` to formulate a solid
changeset. This allows one to piece together a change, as information becomes
available.

If you squash a series of commits, don't just submit that. Re-write the commit
message, as if the series of commits was a single stroke of brilliance.

That said, there is no requirement to have a single commit for a PR, as long as
each commit tells the story. For example, if there is a feature that requires a
package, it might make sense to have the package in a separate commit then have
a subsequent commit that uses it.

Remember, you're telling part of the story with the commit message. Don't make
your chapter weird.

### Review

Code review comments may be added to your pull request. Discuss, then make the
suggested modifications and push additional commits to your feature branch. Post
a comment after pushing. New commits show up in the pull request automatically,
but the reviewers are notified only when you comment.

Pull requests must be cleanly rebased on top of master without multiple branches
mixed into the PR.

**Git tip**: If your PR no longer merges cleanly, use `rebase master` in your
feature branch to update your pull request rather than `merge master`.

Before you make a pull request, squash your commits into logical units of work
using `git rebase -i` and `git push -f`. A logical unit of work is a consistent
set of patches that should be reviewed together: for example, upgrading the
version of a vendored dependency and taking advantage of its now available new
feature constitute two separate units of work. Implementing a new function and
calling it in another file constitute a single logical unit of work. The very
high majority of submissions should have a single commit, so if in doubt: squash
down to one.

After every commit, [make sure the test suite passes](./TESTING.md). Include
documentation changes in the same pull request so that a revert would remove
all traces of the feature or fix.

Include an issue reference like `Closes #XXXX` or `Fixes #XXXX` in commits that
close an issue. Including references automatically closes the issue on a merge.

Please do not add yourself to the `AUTHORS` file, as it is regenerated regularly
from the Git history.

Please see the [Coding Style](#coding-style) for further guidelines.

### Merge approval

Moby maintainers use LGTM (Looks Good To Me) in comments on the code review to
indicate acceptance, or use the Github review approval feature.

For an explanation of the review and approval process see the
[REVIEWING](project/REVIEWING.md) page.

### Sign your work

The sign-off is a simple line at the end of the explanation for the patch. Your
signature certifies that you wrote the patch or otherwise have the right to pass
it on as an open-source patch. The rules are pretty simple: if you can certify
the below (from [developercertificate.org](http://developercertificate.org/)):

```
Developer Certificate of Origin
Version 1.1

Copyright (C) 2004, 2006 The Linux Foundation and its contributors.
1 Letterman Drive
Suite D4700
San Francisco, CA, 94129

Everyone is permitted to copy and distribute verbatim copies of this
license document, but changing it is not allowed.

Developer's Certificate of Origin 1.1

By making a contribution to this project, I certify that:

(a) The contribution was created in whole or in part by me and I
    have the right to submit it under the open source license
    indicated in the file; or

(b) The contribution is based upon previous work that, to the best
    of my knowledge, is covered under an appropriate open source
    license and I have the right under that license to submit that
    work with modifications, whether created in whole or in part
    by me, under the same open source license (unless I am
    permitted to submit under a different license), as indicated
    in the file; or

(c) The contribution was provided directly to me by some other
    person who certified (a), (b) or (c) and I have not modified
    it.

(d) I understand and agree that this project and the contribution
    are public and that a record of the contribution (including all
    personal information I submit with it, including my sign-off) is
    maintained indefinitely and may be redistributed consistent with
    this project or the open source license(s) involved.
```

Then you just add a line to every git commit message:

    Signed-off-by: Joe Smith <joe.smith@email.com>

Use your real name (sorry, no pseudonyms or anonymous contributions.)

If you set your `user.name` and `user.email` git configs, you can sign your
commit automatically with `git commit -s`.

### How can I become a maintainer?

The procedures for adding new maintainers are explaine
...[TRUNCATED]...
```

### Source: `README.md`
```markdown
The Moby Project
================

[![PkgGoDev](https://pkg.go.dev/badge/github.com/moby/moby/v2)](https://pkg.go.dev/github.com/moby/moby/v2)
![GitHub License](https://img.shields.io/github/license/moby/moby)
[![Go Report Card](https://goreportcard.com/badge/github.com/moby/moby/v2)](https://goreportcard.com/report/github.com/moby/moby/v2)
[![OpenSSF Scorecard](https://api.scorecard.dev/projects/github.com/moby/moby/badge)](https://scorecard.dev/viewer/?uri=github.com/moby/moby)
[![OpenSSF Best Practices](https://www.bestpractices.dev/projects/10989/badge)](https://www.bestpractices.dev/projects/10989)


![Moby Project logo](docs/static_files/moby-project-logo.png "The Moby Project")

Moby is an open-source project created by Docker to enable and accelerate software containerization.

It provides a "Lego set" of toolkit components, the framework for assembling them into custom container-based systems, and a place for all container enthusiasts and professionals to experiment and exchange ideas.
Components include container build tools, a container registry, orchestration tools, a runtime and more, and these can be used as building blocks in conjunction with other tools and projects.

## Principles

Moby is an open project guided by strong principles, aiming to be modular, flexible and without too strong an opinion on user experience.
It is open to the community to help set its direction.

- Modular: the project includes lots of components that have well-defined functions and APIs that work together.
- Batteries included but swappable: Moby includes enough components to build fully featured container systems, but its modular architecture ensures that most of the components can be swapped by different implementations.
- Usable security: Moby provides secure defaults without compromising usability.
- Developer focused: The APIs are intended to be functional and useful to build powerful tools.
They are not necessarily intended as end user tools but as components aimed at developers.
Documentation and UX is aimed at developers not end users.

## Audience

The Moby Project is intended for engineers, integrators and enthusiasts looking to modify, hack, fix, experiment, invent and build systems based on containers.
It is not for people looking for a commercially supported system, but for people who want to work and learn with open source code.

## Relationship with Docker

The components and tools in the Moby Project are initially the open source components that Docker and the community have built for the Docker Project.
New projects can be added if they fit with the community goals. Docker is committed to using Moby as the upstream for the Docker Product.
However, other projects are also encouraged to use Moby as an upstream, and to reuse the components in diverse ways, and all these uses will be treated in the same way. External maintainers and contributors are welcomed.

The Moby project is not intended as a location for support or feature requests for Docker products, but as a place for contributors to work on open source code, fix bugs, and make the code more useful.
The releases are supported by the maintainers, community and users, on a best efforts basis only. For customers who want enterprise or commercial support, [Docker Desktop](https://www.docker.com/products/docker-desktop/) and [Mirantis Container Runtime](https://www.mirantis.com/software/mirantis-container-runtime/) are the appropriate products for these use cases.

## Go modules

> [!IMPORTANT]
> Starting with Docker v29 (released November 2025), the Go module `github.com/docker/docker` is **deprecated** and won't be updated.

The supported public Go modules are:

| Module | Description |
|---|---|
| [`github.com/moby/moby/client`](client/) | Go client for the Docker Engine API |
| [`github.com/moby/moby/api`](api/) | API types shared between client and server |

The root module `github.com/moby/moby/v2` is the codebase for building container engines based on Moby (such as Docker Engine).
It produces binaries only - it is **not intended to be imported as a Go library** and has no API stability guarantees.

### Release tags

Docker Engine releases are tagged with a **`docker-`** prefix (e.g. `docker-v29.0.0` for Docker Engine 29.0.0).

These tags are only used to build the Docker Engine binary from the root module - they must not be consumed via `go get`.

The `client` and `api` modules are versioned independently with their own tags (e.g. `client/v1.x.x`, `api/v1.x.x`).

### Migrating from `github.com/docker/docker`

Replace the old import paths:

```diff
- import "github.com/docker/docker/client"
+ import "github.com/moby/moby/client"

- import "github.com/docker/docker/api/types"
+ import "github.com/moby/moby/api/types"
```

Note that v29 includes many breaking API changes (option structs, renamed methods, moved types).
See the [v29.0.0 release notes](https://github.com/moby/moby/releases/tag/docker-v29.0.0) for the full list of Go SDK changes.

-----

Legal
=====

*Brought to you courtesy of our legal counsel. For more context,
please see the [NOTICE](https://github.com/moby/moby/blob/master/NOTICE) document in this repo.*

Use and transfer of Moby may be subject to certain restrictions by the
United States and other governments.

It is your responsibility to ensure that your use and/or transfer does not
violate applicable laws.

For more information, please see https://www.bis.doc.gov

Licensing
=========
Moby is licensed under the Apache License, Version 2.0. See
[LICENSE](https://github.com/moby/moby/blob/master/LICENSE) for the full
license text.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
