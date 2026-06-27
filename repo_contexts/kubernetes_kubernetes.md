# Technical System Context: kubernetes/kubernetes

**Repository URL:** https://github.com/kubernetes/kubernetes
**Primary Language:** Go
**Description:** Production-Grade Container Scheduling and Management

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .generated_files
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - OWNERS
  - PULL_REQUEST_TEMPLATE.md
  - SECURITY.md
- .gitignore
- .go-version
- CHANGELOG.md
- CHANGELOG/
  - CHANGELOG-1.10.md
  - CHANGELOG-1.11.md
  - CHANGELOG-1.12.md
  - CHANGELOG-1.13.md
  - CHANGELOG-1.14.md
  - CHANGELOG-1.15.md
  - CHANGELOG-1.16.md
  - CHANGELOG-1.17.md
  - CHANGELOG-1.18.md
  - CHANGELOG-1.19.md
  - CHANGELOG-1.2.md
  - CHANGELOG-1.20.md
  - CHANGELOG-1.21.md
  - CHANGELOG-1.22.md
  - CHANGELOG-1.23.md
  - CHANGELOG-1.24.md
  - CHANGELOG-1.25.md
  - CHANGELOG-1.26.md
  - CHANGELOG-1.27.md
  - CHANGELOG-1.28.md
  - CHANGELOG-1.29.md
  - CHANGELOG-1.3.md
  - CHANGELOG-1.30.md
  - CHANGELOG-1.31.md
  - CHANGELOG-1.32.md
  - CHANGELOG-1.33.md
  - CHANGELOG-1.34.md
  - CHANGELOG-1.35.md
  - CHANGELOG-1.36.md
  - CHANGELOG-1.4.md
  - CHANGELOG-1.5.md
  - CHANGELOG-1.6.md
  - CHANGELOG-1.7.md
  - CHANGELOG-1.8.md
  - CHANGELOG-1.9.md
  - OWNERS
  - README.md
- CONTRIBUTING.md
- LICENSE
- LICENSES/
  - LICENSE
  - OWNERS
  - third_party/
  - vendor/
- Makefile
- OWNERS
- OWNERS_ALIASES
- README.md
- SECURITY_CONTACTS
- SUPPORT.md
- api/
  - OWNERS
  - api-rules/
  - discovery/
  - openapi-spec/
- build/
  - OWNERS
  - README.md
  - build-image/
  - common.sh
  - dependencies.yaml
  - lib/
  - make-clean.sh
  - package-tarballs.sh
  - pause/
  - release-images.sh
  - release-in-a-container.sh
  - release.sh
  - root/
  - run.sh
  - server-image/
  - shell.sh
  - tools.go
  - util.sh
- cluster/
  - OWNERS
  - README.md
  - addons/
  - common.sh
  - gce/
  - get-kube-binaries.sh
  - get-kube.sh
  - images/
  - kube-down.sh
  - kube-up.sh
  - kube-util.sh
  - kubectl.sh
  - kubemark/
  - log-dump/
  - pre-existing/
  - skeleton/
  - validate-cluster.sh
- cmd/
  - OWNERS
  - clicheck/
  - cloud-controller-manager/
  - dependencycheck/
  - dependencyverifier/
  - fieldnamedocscheck/
  - gendocs/
  - genfeaturegates/
  - genkubedocs/
  - genman/
  - genswaggertypedocs/
  - genutils/
  - genyaml/
  - gotemplate/
  - import-boss/
  - importverifier/
  - kube-apiserver/
  - kube-controller-manager/
  - kube-proxy/
  - kube-scheduler/
  - kubeadm/
  - kubectl-convert/
  - kubectl/
  - kubelet/
  - kubemark/
  - preferredimports/
  - prune-junit-xml/
- code-of-conduct.md
- docs/
  - .gitignore
  - OWNERS
- go.mod
- go.sum
- go.work
- go.work.sum
- hack/
  - .descriptions_failures
  - .import-aliases
  - .spelling_failures
  - OWNERS
  - README.md
  - _update-generated-proto-bindings-dockerized.sh
  - _update-generated-protobuf-dockerized.sh
  - apidiff.sh
  - benchmark-go.sh
  - boilerplate/
  - build-cross.sh
  - build-go.sh
  - cherry_pick_pull.sh
  - conformance/
  - dependency-unit-tests.conf
  - dev-build-and-push.sh
  - dev-build-and-up.sh
  - dev-push-conformance.sh
  - diff-protobuf.sh
  - e2e-internal/
  - e2e-node-test.sh
  - gen-swagger-doc/
  - generate-docs.sh
  - get-build.sh
  - ginkgo-e2e.sh
  - golangci-hints.yaml
  - golangci.yaml
  - golangci.yaml.in
  - grab-profiles.sh
  - install-etcd.sh
  - install-protoc.sh
  - jenkins/
  - kube-api-linter/
  - lib/
  - lint-dependencies.sh
  - local-up-cluster.sh
  - logcheck.conf
  - make-rules/
  - module-graph.sh
  - pin-dependency.sh
  - print-workspace-status.sh
  - run-prometheus-on-etcd-scrapes.sh
  - serve-prom-scrapes.sh
  - test-go.sh
  - testdata/
  - tools/
  - unwanted-dependencies.json
  - update-all.sh
  - update-codegen.sh
  - update-conformance-yaml.sh
  - update-featuregates.sh
  - update-generated-api-compatibility-data.sh
  - update-generated-docs.sh
  - update-generated-stable-metrics.sh
  - update-gofmt.sh
  - update-golangci-lint-config.sh
  - update-import-aliases.sh
  - update-internal-modules.sh
  - update-kustomize.sh
  - update-mocks.sh
  - update-netparse-cve.sh
  - update-openapi-spec.sh
  - update-owners-fmt.sh
  - update-translations.sh
  - update-vendor-licenses.sh
  - update-vendor.sh
  - verify-all.sh
  - verify-api-groups.sh
  - verify-boilerplate.sh
  - verify-cli-conventions.sh
  - verify-codegen.sh
  - verify-conformance-requirements.sh
  - verify-conformance-yaml.sh
  - verify-deadcode-elimination.sh
  - verify-description.sh
  - verify-e2e-images.sh
  - verify-e2e-test-ownership.sh
  - verify-external-dependencies-version.sh
  - verify-featuregates.sh
  - verify-fieldname-docs.sh
  - verify-file-sizes.sh
  - verify-flags-underscore.py
  - verify-flags/
  - verify-generated-docs.sh
  - verify-generated-stable-metrics.sh
  - verify-gofmt.sh
  - verify-golangci-lint-config.sh
  - verify-golangci-lint-pr-hints.sh
  - verify-golangci-lint.sh
  - verify-govulncheck.sh
  - verify-import-aliases.sh
  - verify-import-boss.sh
  - verify-imports.sh
  - verify-internal-modules.sh
  - verify-licenses.sh
  - verify-metrics-naming.sh
  - verify-mocks.sh
  - verify-netparse-cve.sh
  - verify-no-vendor-cycles.sh
  - verify-non-mutating-validation.sh
  - verify-openapi-docs-urls.sh
  - verify-openapi-spec.sh
  - verify-owners-fmt.sh
  - verify-pkg-names.sh
  - verify-prerelease-lifecycle-tags.sh
  - verify-prometheus-imports.sh
  - verify-publishing-bot.sh
  - verify-readonly-packages.sh
  - verify-shellcheck.sh
  - verify-spelling.sh
  - verify-staging-meta-files.sh
  - verify-test-code.sh
  - verify-test-featuregates.sh
  - verify-test-images.sh
  - verify-testing-import.sh
  - verify-typecheck.sh
  - verify-vendor-licenses.sh
  - verify-vendor.sh
- logo/
  - LICENSE
  - OWNERS
  - colors.md
  - logo.pdf
  - logo.png
  - logo.svg
  - logo_with_border.pdf
  - logo_with_border.png
  - logo_with_border.svg
  - name_blue.pdf
  - name_blue.png
  - name_blue.svg
  - name_white.pdf
  - name_white.png
  - name_white.svg
  - usage_guidelines.md
- pkg/
  - .import-restrictions
  - OWNERS
  - admission/
  - api/
  - apis/
  - auth/
  - capabilities/
  - certauthorization/
  - client/
  - cluster/
  - controller/
  - controlplane/
  - credentialprovider/
  - features/
  - fieldpath/
  - generated/
  - kubeapiserver/
  - kubectl/
  - kubelet/
  - kubemark/
  - printers/
  - probe/
  - proxy/
  - quota/
  - registry/
  - routes/
  - scheduler/
  - security/
  - securitycontext/
  - serviceaccount/
  - util/
  - volume/
  - windows/
- plugin/
  - OWNERS
  - pkg/
- staging/
  - OWNERS
  - README.md
  - publishing/
  - src/
- test/
  - OWNERS
  - cmd/
  - compatibility_lifecycle/
  - conformance/
  - e2e/
  - e2e_dra/
  - e2e_kubeadm/
  - e2e_node/
  - fixtures/
  - fuzz/
  - images/
  - integration/
  - kubemark/
  - list/
  - soak/
  - typecheck/
  - utils/
- third_party/
  - OWNERS
  - forked/
  - gimme/
  - multiarch/
  - protobuf/
- vendor/
  - OWNERS
  - bitbucket.org/
  - cel.dev/
  - cyphar.com/
  - github.com/
  - go.etcd.io/
  - go.opentelemetry.io/
  - go.uber.org/
  - go.yaml.in/
  - golang.org/
  - google.golang.org/
  - gopkg.in/
  - k8s.io/
  - modules.txt
  - sigs.k8s.io/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `go.mod`
```mod
// This is a generated file. Do not edit directly.
// Ensure you've carefully read
// https://git.k8s.io/community/contributors/devel/sig-architecture/vendor.md
// Run hack/pin-dependency.sh to change pinned dependency versions.
// Run hack/update-vendor.sh to update go.mod files and the vendor directory.

module k8s.io/kubernetes

go 1.26.0

godebug default=go1.26

require (
	bitbucket.org/bertimus9/systemstat v0.5.0
	github.com/JeffAshton/win_pdh v0.0.0-20161109143554-76bb4ee9f0ab
	github.com/Microsoft/go-winio v0.6.2
	github.com/Microsoft/hnslib v0.1.2
	github.com/blang/semver/v4 v4.0.0
	github.com/container-storage-interface/spec v1.9.0
	github.com/coredns/corefile-migration v1.0.31
	github.com/coreos/go-oidc v2.5.0+incompatible
	github.com/coreos/go-systemd/v22 v22.7.0
	github.com/cpuguy83/go-md2man/v2 v2.0.6
	github.com/cyphar/filepath-securejoin v0.6.1
	github.com/distribution/reference v0.6.0
	github.com/docker/go-units v0.5.0
	github.com/emicklei/go-restful/v3 v3.13.0
	github.com/fsnotify/fsnotify v1.9.0
	github.com/go-logr/logr v1.4.3
	github.com/go-openapi/jsonreference v0.21.4
	github.com/godbus/dbus/v5 v5.2.2
	github.com/google/cadvisor v0.56.2
	github.com/google/cel-go v0.27.0
	github.com/google/gnostic-models v0.7.0
	github.com/google/go-cmp v0.7.0
	github.com/google/uuid v1.6.0
	github.com/gorilla/websocket v1.5.4-0.20250319132907-e064f32e3674
	github.com/ishidawataru/sctp v0.0.0-20250521072954-ae8eb7fa7995
	github.com/lithammer/dedent v1.1.0
	github.com/moby/ipvs v1.1.0
	github.com/moby/sys/userns v0.1.0
	github.com/munnerz/goautoneg v0.0.0-20191010083416-a7dc8b61c822
	github.com/onsi/ginkgo/v2 v2.28.1
	github.com/onsi/gomega v1.39.1
	github.com/opencontainers/cgroups v0.0.6
	github.com/opencontainers/selinux v1.13.1
	github.com/pmezard/go-difflib v1.0.1-0.20181226105442-5d4384ee4fb2
	github.com/prometheus/client_model v0.6.2
	github.com/prometheus/common v0.67.5
	github.com/robfig/cron/v3 v3.0.1
	github.com/spf13/cobra v1.10.2
	github.com/spf13/pflag v1.0.10
	github.com/stretchr/testify v1.11.1
	github.com/vishvananda/netlink v1.3.1
	github.com/vishvananda/netns v0.0.5
	go.etcd.io/etcd/api/v3 v3.6.10
	go.etcd.io/etcd/client/pkg/v3 v3.6.10
	go.etcd.io/etcd/client/v3 v3.6.10
	go.opentelemetry.io/contrib/instrumentation/github.com/emicklei/go-restful/otelrestful v0.68.0
	go.opentelemetry.io/contrib/instrumentation/net/http/otelhttp v0.68.0
	go.opentelemetry.io/otel v1.43.0
	go.opentelemetry.io/otel/exporters/otlp/otlptrace/otlptracegrpc v1.43.0
	go.opentelemetry.io/otel/metric v1.43.0
	go.opentelemetry.io/otel/sdk v1.43.0
	go.opentelemetry.io/otel/trace v1.43.0
	go.opentelemetry.io/proto/otlp v1.10.0
	go.uber.org/goleak v1.3.0
	go.uber.org/zap v1.27.1
	go.yaml.in/yaml/v2 v2.4.3
	golang.org/x/crypto v0.50.0
	golang.org/x/net v0.53.0
	golang.org/x/oauth2 v0.35.0
	golang.org/x/sync v0.20.0
	golang.org/x/sys v0.43.0
	golang.org/x/term v0.42.0
	golang.org/x/text v0.36.0
	golang.org/x/time v0.14.0
	golang.org/x/tools v0.43.0
	google.golang.org/genproto/googleapis/rpc v0.0.0-20260406210006-6f92a3bedf2d
	google.golang.org/grpc v1.80.0
	google.golang.org/protobuf v1.36.12-0.20260120151049-f2248ac996af
	gopkg.in/evanphx/json-patch.v4 v4.13.0
	gopkg.in/go-jose/go-jose.v2 v2.6.3
	k8s.io/api v0.0.0
	k8s.io/apiextensions-apiserver v0.0.0
	k8s.io/apimachinery v0.0.0
	k8s.io/apiserver v0.0.0
	k8s.io/cli-runtime v0.0.0
	k8s.io/client-go v0.0.0
	k8s.io/cloud-provider v0.0.0
	k8s.io/cluster-bootstrap v0.0.0
	k8s.io/code-generator v0.0.0
	k8s.io/component-base v0.0.0
	k8s.io/component-helpers v0.0.0
	k8s.io/controller-manager v0.0.0
	k8s.io/cri-api v0.0.0
	k8s.io/cri-client v0.0.0
	k8s.io/cri-streaming v0.0.0
	k8s.io/csi-translation-lib v0.0.0
	k8s.io/dynamic-resource-allocation v0.0.0
	k8s.io/endpointslice v0.0.0
	k8s.io/externaljwt v0.0.0
	k8s.io/klog/v2 v2.140.0
	k8s.io/kms v0.0.0
	k8s.io/kube-aggregator v0.0.0
	k8s.io/kube-controller-manager v0.0.0
	k8s.io/kube-openapi v0.0.0-20260317180543-43fb72c5454a
	k8s.io/kube-proxy v0.0.0
	k8s.io/kube-scheduler v0.0.0
	k8s.io/kubectl v0.0.0
	k8s.io/kubelet v0.0.0
	k8s.io/metrics v0.0.0
	k8s.io/mount-utils v0.0.0
	k8s.io/pod-security-admission v0.0.0
	k8s.io/sample-apiserver v0.0.0
	k8s.io/streaming v0.0.0
	k8s.io/system-validators v1.12.1
	k8s.io/utils v0.0.0-20260210185600-b8788abfbbc2
	sigs.k8s.io/json v0.0.0-20250730193827-2d320260d730
	sigs.k8s.io/knftables v0.0.21
	sigs.k8s.io/randfill v1.0.0
	sigs.k8s.io/structured-merge-diff/v6 v6.3.2
	sigs.k8s.io/yaml v1.6.0
)

require (
	cel.dev/expr v0.25.1 // indirect
	cyphar.com/go-pathrs v0.2.2 // indirect
	github.com/Azure/go-ansiterm v0.0.0-20250102033503-faa5f7b0171c // indirect
	github.com/MakeNowJust/heredoc v1.0.0 // indirect
	github.com/Masterminds/semver/v3 v3.4.0 // indirect
	github.com/NYTimes/gziphandler v1.1.1 // indirect
	github.com/antlr4-go/antlr/v4 v4.13.1 // indirect
	github.com/beorn7/perks v1.0.1 // indirect
	github.com/cenkalti/backoff/v5 v5.0.3 // indirect
	github.com/cespare/xxhash/v2 v2.3.0 // indirect
	github.com/chai2010/gettext-go v1.0.2 // indirect
	github.com/containerd/containerd/api v1.10.0 // indirect
	github.com/containerd/errdefs v1.0.0 // indirect
	github.com/containerd/errdefs/pkg v0.3.0 // indirect
	github.com/containerd/log v0.1.0 // indirect
	github.com/containerd/ttrpc v1.2.7 // indirect
	github.com/containerd/typeurl/v2 v2.2.3 // indirect
	github.com/coredns/caddy v1.1.1 // indirect
	github.com/coreos/go-semver v0.3.1 // indirect
	github.com/davecgh/go-spew v1.1.2-0.20180830191138-d8f796af33cc // indirect
	github.com/dustin/go-humanize v1.0.1 // indirect
	github.com/euank/go-kmsg-parser v2.0.0+incompatible // indirect
	github.com/exponent-io/jsonpath v0.0.0-20210407135951-1de76d718b3f // indirect
	github.com/fatih/camelcase v1.0.0 // indirect
	github.com/felixge/httpsnoop v1.0.4 // indirect
	github.com/fxamacker/cbor/v2 v2.9.1 // indirect
	github.com/go-errors/errors v1.4.2 // indirect
	github.com/go-logr/stdr v1.2.2 // indirect
	github.com/go-logr/zapr v1.3.0 //
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing

Welcome to Kubernetes! To learn more about contributing to the [Kubernetes code repo](README.md), check out the [Contributor's Guide](https://git.k8s.io/community/contributors/guide/).

The [Kubernetes community repo](https://github.com/kubernetes/community) contains information about how to get started, how the community organizes, and more.

## Sign the CLA

You must sign the [Contributor License Agreement](https://git.k8s.io/community/contributors/guide/README.md#sign-the-cla) in order to contribute.

```

### Source: `README.md`
```markdown
# Kubernetes (K8s)

[![CII Best Practices](https://bestpractices.coreinfrastructure.org/projects/569/badge)](https://bestpractices.coreinfrastructure.org/projects/569) [![Go Report Card](https://goreportcard.com/badge/github.com/kubernetes/kubernetes)](https://goreportcard.com/report/github.com/kubernetes/kubernetes) ![GitHub release (latest SemVer)](https://img.shields.io/github/v/release/kubernetes/kubernetes?sort=semver)

<img src="https://github.com/kubernetes/kubernetes/raw/master/logo/logo.png" width="100">

----

Kubernetes, also known as K8s, is an open source system for managing [containerized applications]
across multiple hosts. It provides basic mechanisms for the deployment, maintenance,
and scaling of applications.

Kubernetes builds upon a decade and a half of experience at Google running
production workloads at scale using a system called [Borg],
combined with best-of-breed ideas and practices from the community.

Kubernetes is hosted by the Cloud Native Computing Foundation ([CNCF]).
If your company wants to help shape the evolution of
technologies that are container-packaged, dynamically scheduled,
and microservices-oriented, consider joining the CNCF.
For details about who's involved and how Kubernetes plays a role,
read the CNCF [announcement].

----

## To start using K8s

See our documentation on [kubernetes.io].

Take a free course on [Scalable Microservices with Kubernetes].

To use Kubernetes code as a library in other applications, see the [list of published components](https://git.k8s.io/kubernetes/staging/README.md).
Use of the `k8s.io/kubernetes` module or `k8s.io/kubernetes/...` packages as libraries is not supported.

## To start developing K8s

The [community repository] hosts all information about
building Kubernetes from source, how to contribute code
and documentation, who to contact about what, etc.

If you want to build Kubernetes right away there are two options:

##### You have a working [Go environment].

```
git clone https://github.com/kubernetes/kubernetes
cd kubernetes
make
```

##### You have a working [Docker environment].

```
git clone https://github.com/kubernetes/kubernetes
cd kubernetes
make quick-release
```

For the full story, head over to the [developer's documentation].

## Support

If you need support, start with the [troubleshooting guide],
and work your way through the process that we've outlined.

That said, if you have questions, reach out to us
[one way or another][communication].

[announcement]: https://cncf.io/news/announcement/2015/07/new-cloud-native-computing-foundation-drive-alignment-among-container
[Borg]: https://research.google.com/pubs/pub43438.html?authuser=1
[CNCF]: https://www.cncf.io/about
[communication]: https://git.k8s.io/community/communication
[community repository]: https://git.k8s.io/community
[containerized applications]: https://kubernetes.io/docs/concepts/overview/what-is-kubernetes/
[developer's documentation]: https://git.k8s.io/community/contributors/devel#readme
[Docker environment]: https://docs.docker.com/engine
[Go environment]: https://go.dev/doc/install
[kubernetes.io]: https://kubernetes.io
[Scalable Microservices with Kubernetes]: https://www.udacity.com/course/scalable-microservices-with-kubernetes--ud615
[troubleshooting guide]: https://kubernetes.io/docs/tasks/debug/

## Community Meetings 

The [Calendar](https://www.kubernetes.dev/resources/calendar/) has the list of all the meetings in the Kubernetes community in a single location.

## Adopters

The [User Case Studies](https://kubernetes.io/case-studies/) website has real-world use cases of organizations across industries that are deploying/migrating to Kubernetes.

## Governance 

Kubernetes project is governed by a framework of principles, values, policies and processes to help our community and constituents towards our shared goals.

The [Kubernetes Community](https://github.com/kubernetes/community/blob/master/governance.md) is the launching point for learning about how we organize ourselves.

The [Kubernetes Steering community repo](https://github.com/kubernetes/steering) is used by the Kubernetes Steering Committee, which oversees governance of the Kubernetes project.

## Roadmap 

The [Kubernetes Enhancements repo](https://github.com/kubernetes/enhancements) provides information about Kubernetes releases, as well as feature tracking and backlogs.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
