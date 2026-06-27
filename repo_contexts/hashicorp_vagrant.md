# Technical System Context: hashicorp/vagrant

**Repository URL:** https://github.com/hashicorp/vagrant
**Primary Language:** Ruby
**Description:** Vagrant is a tool for building and distributing development environments.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .ci/
  - .ci-utility-files/
  - build
  - dev-build
  - generate-licenses
  - load-ci.sh
  - nightly-build
  - release
  - release-initiator
  - spec/
  - sync.sh
- .copywrite.hcl
- .github/
  - CODEOWNERS
  - CODE_OF_CONDUCT.md
  - CONTRIBUTING.md
  - ISSUE_TEMPLATE/
  - dependabot.yml
  - workflows/
- .gitignore
- .gitmodules
- .vimrc
- .yardopts
- CHANGELOG.md
- Gemfile
- LICENSE
- README.md
- RELEASE.md
- Rakefile
- Vagrantfile
- bin/
  - vagrant
- builtin/
  - README.md
  - configvagrant/
  - httpdownloader/
  - myplugin/
  - otherplugin/
- contrib/
  - README.md
  - bash/
  - emacs/
  - st/
  - sudoers/
  - vim/
  - zsh/
- ext/
  - vagrant/
- keys/
  - README.md
  - vagrant
  - vagrant.key.ed25519
  - vagrant.key.rsa
  - vagrant.pub
  - vagrant.pub.ed25519
  - vagrant.pub.rsa
- lib/
  - vagrant.rb
  - vagrant/
- plugins/
  - README.md
  - commands/
  - communicators/
  - guests/
  - hosts/
  - kernel_v1/
  - kernel_v2/
  - providers/
  - provisioners/
  - pushes/
  - synced_folders/
- scripts/
  - install_rvm
  - setup_tests
  - sign.sh
  - website_push_www.sh
- tasks/
  - acceptance.rake
  - bundler.rake
  - test.rake
- templates/
  - commands/
  - config/
  - guests/
  - license/
  - locales/
  - networking/
  - nfs/
  - package_Vagrantfile.erb
  - provisioners/
  - rgloader.rb
- test/
  - acceptance/
  - config/
  - support/
  - unit/
  - vagrant-spec/
- vagrant-spec.config.example.rb
- vagrant.gemspec
- version.txt
- website/
  - .editorconfig
  - .env
  - .env.production
  - .eslintrc.js
  - .gitignore
  - .nvmrc
  - .stylelintrc.js
  - LICENSE.md
  - Makefile
  - README.md
  - content/
  - data/
  - jsconfig.json
  - package-lock.json
  - package.json
  - prettier.config.js
  - public/
  - redirects.js
  - scripts/
  - vercel.json
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*

No standard dependency manifest found.

---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
# Vagrant

- Website: [https://www.vagrantup.com/](https://www.vagrantup.com/)
- Source: [https://github.com/hashicorp/vagrant](https://github.com/hashicorp/vagrant)
- HashiCorp Discuss: [https://discuss.hashicorp.com/c/vagrant/24](https://discuss.hashicorp.com/c/vagrant/24)

Vagrant is a tool for building and distributing development environments.

Development environments managed by Vagrant can run on local virtualized
platforms such as VirtualBox or VMware, in the cloud via AWS or OpenStack,
or in containers such as with Docker or raw LXC.

Vagrant provides the framework and configuration format to create and
manage complete portable development environments. These development
environments can live on your computer or in the cloud, and are portable
between Windows, Mac OS X, and Linux.

## Quick Start

Package dependencies: Vagrant requires `bsdtar` and `curl` to be available on
your system PATH to run successfully.

For the quick-start, we'll bring up a development machine on
[VirtualBox](https://www.virtualbox.org/) because it is free and works
on all major platforms. Vagrant can, however, work with almost any
system such as [OpenStack](https://www.openstack.org/), [VMware](https://www.vmware.com/), [Docker](https://docs.docker.com/), etc.

First, make sure your development machine has
[VirtualBox](https://www.virtualbox.org/)
installed. After this,
[download and install the appropriate Vagrant package for your OS](https://www.vagrantup.com/downloads.html).

To build your first virtual environment:

    vagrant init hashicorp/bionic64
    vagrant up

Note: The above `vagrant up` command will also trigger Vagrant to download the
`bionic64` box via the specified URL. Vagrant only does this if it detects that
the box doesn't already exist on your system.

## Getting Started Guide

To learn how to build a fully functional development environment, follow the
[getting started guide](https://www.vagrantup.com/docs/getting-started).

## Installing from Source

If you want the bleeding edge version of Vagrant, we try to keep main pretty stable
and you're welcome to give it a shot. Please review the installation page [here](https://www.vagrantup.com/docs/installation/source).

## Contributing to Vagrant

Please take time to read the [HashiCorp Community Guidelines](https://www.hashicorp.com/community-guidelines) and the [Vagrant Contributing Guide](https://github.com/hashicorp/vagrant/blob/main/.github/CONTRIBUTING.md).

Then you're good to go!

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
