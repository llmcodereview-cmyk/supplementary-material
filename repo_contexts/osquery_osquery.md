# Technical System Context: osquery/osquery

**Repository URL:** https://github.com/osquery/osquery
**Primary Language:** C++
**Description:** SQL powered operating system instrumentation, monitoring, and analytics.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .artifactignore
- .clang-format
- .cursor/
  - rules/
- .cursorignore
- .github/
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - workflows/
- .gitignore
- .gitmodules
- .readthedocs.yml
- .watchmanconfig
- ASSURANCE.md
- CHANGELOG.md
- CMakeLists.txt
- CODEOWNERS
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Doxyfile
- LICENSE
- LICENSE-Apache-2.0
- LICENSE-GPL-2.0
- README.md
- SECURITY.md
- SUPPORT.md
- Vagrantfile
- cmake/
  - ccache.cmake
  - flags.cmake
  - globals.cmake
  - install_directives.cmake
  - modules/
  - options.cmake
  - toolchain.cmake
  - utilities.cmake
- docs/
  - .gitignore
  - README.md
  - doxygen/
  - img/
  - requirements.txt
  - static/
  - wiki/
- external/
  - CMakeLists.txt
  - cmake/
  - examples/
- libraries/
  - CMakeLists.txt
  - cmake/
  - third_party_libraries_manifest.json
- mkdocs.yml
- osquery/
  - CMakeLists.txt
  - carver/
  - config/
  - core/
  - database/
  - devtools/
  - dispatcher/
  - distributed/
  - empty.cpp
  - events/
  - experimental/
  - extensions/
  - filesystem/
  - hashing/
  - logger/
  - main/
  - numeric_monitoring/
  - process/
  - profiler/
  - registry/
  - remote/
  - sdk/
  - sql/
  - system/
  - tables/
  - utils/
  - worker/
- packs/
  - README.md
  - hardware-monitoring.conf
  - incident-response.conf
  - it-compliance.conf
  - osquery-monitoring.conf
  - ossec-rootkit.conf
  - osx-attacks.conf
  - unwanted-chrome-extensions.conf
  - vuln-management.conf
  - windows-attacks.conf
  - windows-hardening.conf
- plugins/
  - CMakeLists.txt
  - config/
  - database/
  - distributed/
  - logger/
  - numeric_monitoring/
  - remote/
- specs/
  - CMakeLists.txt
  - arp_cache.table
  - azure_instance_metadata.table
  - azure_instance_tags.table
  - carbon_black_info.table
  - carves.table
  - certificates.table
  - chrome_extension_content_scripts.table
  - chrome_extensions.table
  - cpu_info.table
  - cpuid.table
  - curl.table
  - curl_certificate.table
  - darwin/
  - denylist
  - ec2_instance_metadata.table
  - ec2_instance_tags.table
  - etc_hosts.table
  - etc_protocols.table
  - etc_services.table
  - example.table
  - firefox_addons.table
  - groups.table
  - hash.table
  - interface_addresses.table
  - interface_details.table
  - jetbrains_plugins.table
  - kernel_info.table
  - linux/
  - linwin/
  - listening_ports.table
  - logged_in_users.table
  - macwin/
  - memory_devices.table
  - npm_packages.table
  - os_version.table
  - platform_info.table
  - posix/
  - process_memory_map.table
  - process_open_sockets.table
  - processes.table
  - python_packages.table
  - routes.table
  - secureboot.table
  - sleuthkit/
  - ssh_configs.table
  - startup_items.table
  - system_info.table
  - uptime.table
  - user_groups.table
  - user_ssh_keys.table
  - users.table
  - utility/
  - vscode_extensions.table
  - windows/
  - yara_events.table
  - yara_file.table
  - yara_process.table
  - ycloud_instance_metadata.table
- tests/
  - CMakeLists.txt
  - cppcheck/
  - integration/
  - test_util.cpp
  - test_util.h
- tools/
  - CMakeLists.txt
  - analysis/
  - ci/
  - cmake/
  - codegen/
  - deployment/
  - docker/
  - formatting/
  - harnesses/
  - osquery.manifest.in
  - testing/
  - tests/
  - vsdeploy.xml
  - vsinstall.json
  - wel/
  - windows_resources.rc.in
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
# Contributing to osquery

We want to make contributing to osquery as simple and transparent as
possible. These guidelines explain the basics of the osquery
development process and how you can contribute. Please read these
guidelines before submitting your code as they are designed to save
you time later on when your code is under review.

## Contributing 101

All contributions are submitted via pull requests (PRs) open against
the osquery's [master](https://github.com/osquery/osquery/tree/master)
branch on GitHub. After being reviewed by the _core team_ and tested
by CI, if all is well, they will be pushed to master and the
corresponding PR closed.

You can see who the _core team_ is by viewing the [team
page](https://github.com/orgs/osquery/teams) on the osquery GitHub
organization.

If you need help, both the core team and community members are on the osquery [Slack](https://osquery.slack.com).
Feel free to register using the following [shared invite](https://join.slack.com/t/osquery/shared_invite/zt-1wipcuc04-DBXmo51zYJKBu3_EP3xZPA).
The `#code-review` Slack channel has been set up to handle urgent review needs as well as questions about your PR.
Note: prefer to keep discussion about code changes in the GitHub pull request thread.

The osquery team also hosts regular office hours where the community
is invited to discuss osquery development with the core team. You are
welcome to join. Office hours are announced on our Slack on the
`#officehours` channel.

## Development Process Guidelines

For documentation on building, testing, and formatting code, please
review the ReadTheDocs article on [building
osquery](https://osquery.readthedocs.io/en/latest/development/building/).
This CONTRIBUTING guide focuses more on concepts and high level
workflow.

### Blueprints

If you plan to submit a change to the osquery core, a new big feature,
or in general a change that merits discussion, start by opening a
[Blueprint](https://github.com/osquery/osquery/issues/new?template=Blueprint.md)
issue.

A blueprint issue is a standard GitHub issue, tagged with the label
[#blueprint](https://github.com/osquery/osquery/labels/blueprint),
which describes your idea, the problem you are solving and how you
plan to implement your solution. The goal of the blueprint is to allow
both the core team and the community to discuss whether a certain
change is desirable and will be accepted, and identify possible
problems with the implementation before it even starts.

There aren't strict guidelines on when a blueprint is needed or not,
so you should use your best judgement or just ping the osquery team on
our `#core` channel on Slack. Here are some examples of changes which
**would** benefit from a blueprint:

* Change the basic functioning of the query scheduler
* Alter the thrift interfaces
* Reimplement the logger interface
* Add a new plugin type

There isn't either a strict format for the blueprints, but make sure
to include what problem you are trying to solve and how you plan to
solve it. We can go from that and ask more information if
necessary. If you have code already, even if it is only a
proof-of-concept that will be dropped later, please submit it as a PR
and associate it with the blueprint by mentioning the blueprint issue
on the pull request.

Please remember that blueprints are mostly designed to save **you**
time by preventing you from implementing code which won't be accepted
or will need to be extensively modified later on. Please use the right
[template](https://github.com/osquery/osquery/issues/new?template=Blueprint.md)
for the issue. Feel free to advertise your blueprint and ask for
feedback on Slack.

### Pull requests

**Do not submit multiple unrelated changes on the same PR.** A pull
request must represent a single body of work. If your work requires a
bug-fix, submit that first on a separate PR, the same goes for
refactors. If you can split your work into multiple smaller PRs please
also do so. This is of utmost importance to allow fast reviews and to
simplify regression tracking, reverts and references.

Start by developing your feature on a [feature
branch](https://guides.github.com/introduction/flow/), possibly
formatting your code before each commit, and when ready submit a pull
request against the osquery master branch.  The initial PR should
preferably **contain a single commit**.  If you are unfamiliar with
GitHub or how pull requests work, GitHub has a very easy to follow
guide that teaches you [how to fork the project and submit your first
PR] (https://guides.github.com/activities/forking/).

It is helpful if you tag the GitHub issues you are addressing on the
body of your PR description. If your PR is intended to close an issue
keywords (like `fixes` or `closes`) as defined on [GitHub
Help](https://help.github.com/articles/closing-issues-using-keywords/).

Once you submit your PR, a formatting check and continuous integration
tests will be triggered on the CI systems for the multiple platforms
we support. If all the required checks and tests are successful the
core team will review your PR.  If the tests fail or the reviewer
requests changes, please submit those changes by **appending new
commits** to your feature branch. **Avoid amending old commits** as
that makes it harder for the reviewer to track your updates. If you
need to keep your PR up-to-date with master the preferred way is to
[rebase your
branch](https://help.github.com/en/articles/about-git-rebase) on
`master` and `git push` with the `--force` option. Finally, the core
team might help you with getting your PR accepted by pushing directly
to your branch when that makes sense.

Once both the core team and CI are happy with the PR (remember tests
need to pass for all of the supported platforms) the PR will be
squashed into a single commit and pushed to the master branch.  Only
the core team can merge pull requests and therefore at least one core
team member will always review your PR, however reviews from the
community are highly encouraged and desirable.

Finally, we try to keep only active PRs open, and we like to merge PRs as quickly as possible.
If your PR is stale we will close it, however if you want to get back to it at a certain point feel free to re-open, or comment on it.

### A note about labels

The core team uses labels to tag each and every pull request. If you
care about their meaning take a look at
[labels](https://github.com/osquery/osquery/labels) on
GitHub. However, only the core team can label issues and PRs, so you
don't need to care too much about this.

### Milestones and release versions

We currently do not use a strict release schedule and we tag new minor versions ideally every two months.
Otherwise, we may tag a release if it makes sense according to the new features implemented or if critical bug-fixes where merged.
We keep several near-future milestones open and try to tag PRs with the milestone when appropriate.

[Milestones](https://github.com/osquery/osquery/milestones) are used for the planned minor releases.
If your PR is tagged with the next milestone you can expect it to be merged as soon as it is ready.
We may keep PRs open and wait for a major release milestone if the code changes features that are not backwards-compatible.

### Branches and tags

The osquery repo contains only the
[master](https://github.com/osquery/osquery/tree/master) branch which
we do our best to keep stable. We don't keep feature or release
branches. The master branch will always keep a linear history and no
merge commits are allowed. All our releases are tagged.

## Bug reports and feature requests

Developing code is not the only way to contribute to
osquery. Submitting bug reports and new ideas is also valuable and
appreciated.

We use GitHub issues to track bugs and feature requests. To submit a
bug report follow the [Bug
Report](https://github.com/osquery/osquery/issues/new?template=Bug_Report.md)
template, to submit a feature request use the [Feature
Request](https://github.com/osquery/osquery/issues/new?template=Feature_Request.md)
template.

**Please only use issues for bug reports or feature requests**. If you
have deployment questions or issues or a general question about
osquery use our Slack instead as you will have better support
there. For the fastest result, you should search the available
channels and choose the most appropriate one for your question. You
should post in the general channel as a last resort.

**If you are using a vendor product please use the appropriate channel
as we won't be able to support vendor deployments on the non-vendor
channels.**

## Guidelines for contributing features to osquery core

The software housed in this repo is known as osquery core. While there
are occasional exceptions, contributions to core should abide by the
following osquery guiding principles in order to be accepted:

1. osquery does not change the state of the system
2. osquery does not create network traffic to third parties
3. osquery binaries have a light memory footprint
4. osquery minimizes system overhead & maximizes performance
5. osquery does not 'shell out' to other binaries for data collection
6. The query schema for osquery seeks uniformity between operating systems

For new features that do not align with the mission principles of
core, you may build outside of osquery core in separate integrated
processes called extensions:
https://osquery.readthedocs.io/en/stable/development/osquery-sdk/.

### Does my contribution belong in Core or in an Extension?

Belongs in Core:

* Observes guiding principles
* Has been shared with and approved by osquery project maintainers
* Meets osquery's testing and quality standards

Belongs in an extension:

* Might not observe the osquery core guiding principles
* Expands the scope of use for osquery beyond endpoint monitoring
* Integrates with a proprietary or esoteric tool that is not widely applicable

## How to Make an Osquery Release

The osquery release process is split across a couple of places, and it's not 100% automated. Note that several of these steps require a high degree of permissions.

Phase 1, build a beta binary:

1. Use the GitHub Release page to make a new tag and and osquery release. Leave it in `pre-release` state
2. This will trigger a CI build, it will take 40ish minutes. 
3. Sign the release and push it to GitHub. This is done via a [codesigning action](https://github.com/osquery/osquery-codesign/actions/workflows/build-and-sign.yml)
5. Release it to the _testing_ bucket. Using another [action workflow](https://github.com/osquery/osquery-codesign/actions/workflows/release-to-buckets.yml) (make sure test is selected)
4. Announce it to slack
5. Give people time to test 1-2 weeks usually

Phase 2, release it to stable

Once the beta has been out a couple weeks, we usually discuss on office hours or slack when it's ready to launch.

1. Edit the GitHub release to make it as stable
2. Release it to the _prod_ bucket. Using the [action workflow](https://github.com/osquery/osquery-codesign/actions/workflows/release-to-buckets.yml) (make sure prod is selected)
3. Wait, it will take about 15 minutes
4. Update the website to reflect the new release. There's a [GitHub Action](https://github.com/osquery/osquery-site/actions/workflows/release-pr.yml) to make a PR
5. Approve and Merge it! (You'll need to override the CLA signoff check)



## Contributor License Agreement

You must submit a Contributor License Agreement (CLA) before we can
accept any of your pull requests. You only need to submit one CLA for
any of osquery's open source projects.

This is managed through the Linux Foundations's EasyCLA. It will
comment appropriately on your PR.

## Technical Steering Committee

As defined by the [the osquery
charter](https://github.com/osquery/foundation/blob/master/CHARTER.md),
the Technical Steering Committee (or TSC for short) is responsible for
oversight of the osquery project.

The [GitHub
Team](https://github.com/orgs/osquery/teams/technical-steering-committee)
is the authoritative source, though we maintain the list here as well.

Current Members (in alphabetical order):

* Alessandro -- [@alessandrogario](https://github.com/alessandrogario)
* Nick -- [@muffins](https://github.com/muffins)
* seph -- [@directionless](https://github.com/directionless)
* Sharvil -- [@sharvilshah](https://github.com/sharvilshah)
* Teddy -- [@theopolis](https://github.com/theopolis)
* Victor -- [@groob](https://github.com/groob)
* Zach -- [@zwass](https://github.com/zwass)

The Technical Steering Commit is chaired by seph. 

## License

By contributing to osquery you agree that your contributions will be licensed
in accordance with the terms specified in the [LICENSE](LICENSE) file.

```

### Source: `README.md`
```markdown
# osquery

<p align="center">
<img alt="osquery logo" width="200"
src="https://github.com/osquery/osquery/raw/master/docs/img/logo-2x-dark.png" />
</p>

<p align="center">
osquery is a SQL powered operating system instrumentation, monitoring, and analytics framework.
<br>
Available for Linux, macOS, and Windows.
</p>

## Information and resources

- Homepage: [osquery.io](https://osquery.io)
- Downloads: [osquery.io/downloads](https://osquery.io/downloads)
- Documentation: [ReadTheDocs](https://osquery.readthedocs.org)
- Stack Overflow: [Stack Overflow questions](https://stackoverflow.com/questions/tagged/osquery)
- Table Schema: [osquery.io/schema](https://osquery.io/schema)
- Slack: [Browse the archives](https://chat.osquery.io/c/general) or [Join the conversation](https://join.slack.com/t/osquery/shared_invite/zt-1wipcuc04-DBXmo51zYJKBu3_EP3xZPA)
- Build Status: [![GitHub Actions Build x86 Status](https://github.com/osquery/osquery/actions/workflows/hosted_runners.yml/badge.svg?branch=master)](https://github.com/osquery/osquery/actions/workflows/hosted_runners.yml) [![GitHub Actions Build AArch64 Status](https://github.com/osquery/osquery/actions/workflows/self_hosted_runners.yml/badge.svg?branch=master)](https://github.com/osquery/osquery/actions/workflows/self_hosted_runners.yml) [![Documentation Status](https://readthedocs.org/projects/osquery/badge/?version=latest)](https://osquery.readthedocs.io/en/latest/?badge=latest)
- CII Best Practices: [![CII Best Practices](https://bestpractices.coreinfrastructure.org/projects/3125/badge)](https://bestpractices.coreinfrastructure.org/projects/3125)

## What is osquery?

osquery exposes an operating system as a high-performance relational database.  This allows you to
write SQL-based queries to explore operating system data.  With osquery, SQL tables represent
abstract concepts such as running processes, loaded kernel modules, open network connections,
browser plugins, hardware events or file hashes.

SQL tables are implemented via a simple plugin and extensions API. A variety of tables already exist
and more are being written: [https://osquery.io/schema](https://osquery.io/schema/). To best
understand the expressiveness that is afforded to you by osquery, consider the following SQL
queries:

List the [`users`](https://osquery.io/schema/current#users):

```sql
SELECT * FROM users;
```

Check the [`processes`](https://osquery.io/schema/current#processes) that have a deleted executable:

```sql
SELECT * FROM processes WHERE on_disk = 0;
```

Get the process name, port, and PID, for processes listening on all interfaces:

```sql
SELECT DISTINCT processes.name, listening_ports.port, processes.pid
  FROM listening_ports JOIN processes USING (pid)
  WHERE listening_ports.address = '0.0.0.0';
```

Find every macOS LaunchDaemon that launches an executable and keeps it running:

```sql
SELECT name, program || program_arguments AS executable
  FROM launchd
  WHERE (run_at_load = 1 AND keep_alive = 1)
  AND (program != '' OR program_arguments != '');
```

Check for ARP anomalies from the host's perspective:

```sql
SELECT address, mac, COUNT(mac) AS mac_count
  FROM arp_cache GROUP BY mac
  HAVING count(mac) > 1;
```

Alternatively, you could also use a SQL sub-query to accomplish the same result:

```sql
SELECT address, mac, mac_count
  FROM
    (SELECT address, mac, COUNT(mac) AS mac_count FROM arp_cache GROUP BY mac)
  WHERE mac_count > 1;
```

These queries can be:

- performed on an ad-hoc basis to explore operating system state using the
  [osqueryi](https://osquery.readthedocs.org/en/latest/introduction/using-osqueryi/) shell
- executed via a [scheduler](https://osquery.readthedocs.org/en/latest/introduction/using-osqueryd/)
  to monitor operating system state across a set of hosts
- launched from custom applications using osquery Thrift APIs

## Download & Install

To download the latest stable builds and for repository information
and installation instructions visit
[https://osquery.io/downloads](https://osquery.io/downloads/).

We use a simple numbered versioning scheme `X.Y.Z`, where X is a major version, Y is a minor, and Z is a patch.
We plan minor releases roughly every two months. These releases are tracked on our [Milestones](https://github.com/osquery/osquery/milestones) page. A patch release is used when there are unforeseen bugs with our minor release and we need to quickly patch.
A rare 'revision' release might be used if we need to change build configurations.

Major, minor, and patch releases are tagged on GitHub and can be viewed on the [Releases](https://github.com/osquery/osquery/releases) page.
We open a new [Release Checklist](https://github.com/osquery/osquery/blob/master/.github/ISSUE_TEMPLATE/New_Release.md) issue when we prepare a minor release. If you are interested in the status of a release, please find the corresponding checklist issue, and note that the issue will be marked closed when we are finished the checklist.
We consider a release 'in testing' during the period of hosting new downloads on our website and adding them to our hosted repositories.
We will mark the release as 'stable' on GitHub when enough testing has occurred, this usually takes two weeks.

## Build from source

Building osquery from source is encouraged! Check out our [build
guide](https://osquery.readthedocs.io/en/latest/development/building/). Also
check out our [contributing guide](CONTRIBUTING.md) and join the
community on [Slack](https://join.slack.com/t/osquery/shared_invite/zt-1wipcuc04-DBXmo51zYJKBu3_EP3xZPA).

## Osquery fleet managers

There are many osquery fleet managers out there. The osquery project does not endorse, recommend, or test these. They are provided as a starting point

| Project                                                 | License     |
| ------------------------------------------------------- | ----------- |
| [Fleet](https://github.com/fleetdm/fleet)               | Open Core   |
| [Kolide](https://www.kolide.com)                        | Commercial  |
| [OSCTRL](https://github.com/jmpsec/osctrl)              | Open Source |
| [Zentral](https://github.com/zentralopensource/zentral) | Open Source |

## License

By contributing to osquery you agree that your contributions will be
licensed as defined on the LICENSE file.

## Vulnerabilities

We keep track of security announcements in our tagged version release
notes on GitHub. We aggregate these into [SECURITY.md](SECURITY.md)
too.

## Learn more

The osquery documentation is available
[online](https://osquery.readthedocs.org). Documentation for older
releases can be found by version number, [as
well](https://readthedocs.org/projects/osquery/).

If you're interested in learning more about osquery read the [launch
blog
post](https://code.facebook.com/posts/844436395567983/introducing-osquery/)
for background on the project, visit the [users
guide](https://osquery.readthedocs.org/).

Development and usage discussion is happening in the osquery Slack, grab an invite
[here](https://join.slack.com/t/osquery/shared_invite/zt-1wipcuc04-DBXmo51zYJKBu3_EP3xZPA)!


```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
