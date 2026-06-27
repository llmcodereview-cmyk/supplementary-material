# Technical System Context: rails/rails

**Repository URL:** https://github.com/rails/rails
**Primary Language:** Ruby
**Description:** Ruby on Rails

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .devcontainer/
  - Dockerfile
  - boot.sh
  - compose.yaml
  - devcontainer-lock.json
  - devcontainer.json
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - ISSUE_TEMPLATE/
  - labeler.yml
  - pull_request_template.md
  - security.md
  - workflows/
- .gitignore
- .mdlrc
- .mdlrc.rb
- .rubocop.yml
- .yardopts
- .yarnrc
- AGENTS.md
- Brewfile
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Gemfile
- Gemfile.lock
- MIT-LICENSE
- RAILS_VERSION
- README.md
- RELEASING_RAILS.md
- Rakefile
- actioncable/
  - .babelrc
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.md
  - Rakefile
  - actioncable.gemspec
  - app/
  - bin/
  - karma.conf.js
  - lib/
  - package.json
  - rollup.config.js
  - rollup.config.test.js
  - test/
- actionmailbox/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.md
  - Rakefile
  - actionmailbox.gemspec
  - app/
  - bin/
  - config/
  - db/
  - lib/
  - test/
- actionmailer/
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - Rakefile
  - actionmailer.gemspec
  - bin/
  - lib/
  - test/
- actionpack/
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - Rakefile
  - actionpack.gemspec
  - bin/
  - lib/
  - test/
- actiontext/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.md
  - Rakefile
  - actiontext.gemspec
  - app/
  - bin/
  - db/
  - lib/
  - package.json
  - rollup.config.js
  - test/
- actionview/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - RUNNING_UNIT_TESTS.rdoc
  - Rakefile
  - actionview.gemspec
  - bin/
  - lib/
  - test/
- activejob/
  - CHANGELOG.md
  - MIT-LICENSE
  - README.md
  - Rakefile
  - activejob.gemspec
  - bin/
  - lib/
  - test/
- activemodel/
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - Rakefile
  - activemodel.gemspec
  - bin/
  - lib/
  - test/
- activerecord/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - RUNNING_UNIT_TESTS.rdoc
  - Rakefile
  - activerecord.gemspec
  - bin/
  - examples/
  - lib/
  - test/
- activestorage/
  - .babelrc
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.md
  - Rakefile
  - activestorage.gemspec
  - app/
  - bin/
  - config/
  - db/
  - lib/
  - package.json
  - rollup.config.js
  - test/
- activesupport/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - README.rdoc
  - Rakefile
  - activesupport.gemspec
  - bin/
  - lib/
  - test/
- bin/
  - test
- eslint.config.mjs
- guides/
  - .document
  - .rubocop.yml
  - CHANGELOG.md
  - README.md
  - Rakefile
  - assets/
  - bin/
  - bug_report_templates/
  - rails_guides.rb
  - rails_guides/
  - source/
  - test/
  - w3c_validator.rb
- package.json
- rails.gemspec
- railties/
  - .gitignore
  - CHANGELOG.md
  - MIT-LICENSE
  - RDOC_MAIN.md
  - README.rdoc
  - Rakefile
  - bin/
  - exe/
  - lib/
  - railties.gemspec
  - test/
- tasks/
  - release.rb
  - release_announcement_draft.erb
- tools/
  - README.md
  - console
  - cve_announcement.rb
  - devcontainer
  - line_statistics
  - preview_docs.rb
  - preview_docs/
  - rail_inspector/
  - railspect
  - rdoc-to-md
  - releaser/
  - strict_warnings.rb
  - support/
  - test.rb
  - test_common.rb
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "private": true,
  "workspaces": [
    "actioncable",
    "actiontext",
    "activestorage"
  ]
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
[![Build Status](https://badge.buildkite.com/ab1152b6a1f6a61d3ea4ec5b3eece8d4c2b830998459c75352.svg?branch=main)](https://buildkite.com/rails/rails)
[![Code Triage Badge](https://www.codetriage.com/rails/rails/badges/users.svg)](https://www.codetriage.com/rails/rails)
[![Version](https://img.shields.io/gem/v/rails)](https://rubygems.org/gems/rails)
[![License](https://img.shields.io/github/license/rails/rails)](https://github.com/rails/rails)

## How to contribute to Ruby on Rails

#### **Did you find a bug?**

* **Do not open up a GitHub issue if the bug is a security vulnerability
  in Rails**, and instead to refer to our [security policy](https://rubyonrails.org/security).

* **Ensure the bug was not already reported** by searching on GitHub under [Issues](https://github.com/rails/rails/issues).

* If you're unable to find an open issue addressing the problem, [open a new one](https://github.com/rails/rails/issues/new). Be sure to include a **title and clear description**, as much relevant information as possible, and a **code sample** or an **executable test case** demonstrating the expected behavior that is not occurring.

* If possible, use the relevant bug report templates to create the issue. Simply copy the content of the appropriate template into a .rb file, make the necessary changes to demonstrate the issue, and **paste the content into the issue description**:
  * [**Active Record** (models, encryption, database) issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/active_record.rb)
  * [**Active Record Migrations** issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/active_record_migrations.rb)
  * [**Action View** (views, helpers) issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/action_view.rb)
  * [**Active Job** issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/active_job.rb)
  * [**Active Storage** issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/active_storage.rb)
  * [**Action Mailer** issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/action_mailer.rb)
  * [**Action Mailbox** issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/action_mailbox.rb)
  * [**Action Pack** (controllers, routing) issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/action_controller.rb)
  * [**Generic template** for other issues](https://github.com/rails/rails/blob/main/guides/bug_report_templates/generic.rb)

* For more detailed information on submitting a bug report and creating an issue, visit our [reporting guidelines](https://edgeguides.rubyonrails.org/contributing_to_ruby_on_rails.html#reporting-an-issue).

#### **Did you write a patch that fixes a bug?**

* Open a new GitHub pull request with the patch.

* Ensure the PR description clearly describes the problem and solution. Include the relevant issue number if applicable.

* Before submitting, please read the [Contributing to Ruby on Rails](https://edgeguides.rubyonrails.org/contributing_to_ruby_on_rails.html) guide to know more about coding conventions and benchmarks.

#### **Did you fix whitespace, format code, or make a purely cosmetic patch?**

Changes that are cosmetic in nature and do not add anything substantial to the stability, functionality, or testability of Rails will generally not be accepted (read more about [our rationales behind this decision](https://github.com/rails/rails/pull/13771#issuecomment-32746700)).

#### **Do you intend to add a new feature or change an existing one?**

* Suggest your change in the [rubyonrails-core forum](https://discuss.rubyonrails.org/c/rubyonrails-core) and start writing code.

* Do not open an issue on GitHub until you have collected positive feedback about the change. GitHub issues are primarily intended for bug reports and fixes.

* We generally reject changes to Active Support core extensions. Those change should be proposed in the [Ruby issue tracker instead](https://bugs.ruby-lang.org/issues), as we don't want to conflict with future versions of Ruby.

#### **Do you have questions about the source code?**

* Ask any question about how to use Ruby on Rails in the [rubyonrails-talk mailing list](https://discuss.rubyonrails.org/c/rubyonrails-talk).

#### **Do you want to contribute to the Rails documentation?**

* Please read [Contributing to the Rails Documentation](https://edgeguides.rubyonrails.org/contributing_to_ruby_on_rails.html#contributing-to-the-rails-documentation).

Ruby on Rails is a volunteer effort. We encourage you to pitch in and join [the team](https://contributors.rubyonrails.org)!

Thanks! :heart: :heart: :heart:

Rails Team

```

### Source: `README.md`
```markdown
# Welcome to Rails

## What's Rails?

Rails is a web application framework that includes everything needed to
create database-backed web applications according to the
[Model-View-Controller (MVC)](https://en.wikipedia.org/wiki/Model-view-controller)
pattern.

Understanding the MVC pattern is key to understanding Rails. MVC divides your
application into three layers: Model, View, and Controller, each with a specific responsibility.

## Model layer

The _**Model layer**_ represents the domain model (such as Account, Product,
Person, Post, etc.) and encapsulates the business logic specific to
your application. In Rails, database-backed model classes are derived from
`ActiveRecord::Base`. [Active Record](activerecord/README.rdoc) allows you to present the data from
database rows as objects and embellish these data objects with business logic
methods.
Although most Rails models are backed by a database, models can also be ordinary
Ruby classes, or Ruby classes that implement a set of interfaces as provided by
the [Active Model](activemodel/README.rdoc) module.

## View layer

The _**View layer**_ is composed of "templates" that are responsible for providing
appropriate representations of your application's resources. Templates can
come in a variety of formats, but most view templates are HTML with embedded
Ruby code (ERB files). Views are typically rendered to generate a controller response
or to generate the body of an email. In Rails, View generation is handled by [Action View](actionview/README.rdoc).

## Controller layer

The _**Controller layer**_ is responsible for handling incoming HTTP requests and
providing a suitable response. Usually, this means returning HTML, but Rails controllers
can also generate XML, JSON, PDFs, mobile-specific views, and more. Controllers load and
manipulate models, and render view templates in order to generate the appropriate HTTP response.
In Rails, incoming requests are routed by Action Dispatch to an appropriate controller, and
controller classes are derived from `ActionController::Base`. Action Dispatch and Action Controller
are bundled together in [Action Pack](actionpack/README.rdoc).

## Frameworks and libraries

[Active Record](activerecord/README.rdoc), [Active Model](activemodel/README.rdoc), [Action Pack](actionpack/README.rdoc), and [Action View](actionview/README.rdoc) can each be used independently outside Rails.

In addition to that, Rails also comes with:

- [Action Mailer](actionmailer/README.rdoc), a library to generate and send emails
- [Action Mailbox](actionmailbox/README.md), a library to receive emails within a Rails application
- [Active Job](activejob/README.md), a framework for declaring jobs and making them run on a variety of queuing backends
- [Action Cable](actioncable/README.md), a framework to integrate WebSockets with a Rails application
- [Active Storage](activestorage/README.md), a library to attach cloud and local files to Rails applications
- [Action Text](actiontext/README.md), a library to handle rich text content
- [Active Support](activesupport/README.rdoc), a collection of utility classes and standard library extensions that are useful for Rails, and may also be used independently outside Rails

## Getting Started

1. Install Rails at the command prompt if you haven't yet:

	```bash
	$ gem install rails
	```

2. At the command prompt, create a new Rails application:

	```bash
	$ rails new myapp
	```

   where "myapp" is the application name.

3. Change directory to `myapp` and start the web server:

	```bash
	$ cd myapp
	$ bin/rails server
	```
   Run with `--help` or `-h` for options.

4. Go to `http://localhost:3000` and you'll see the Rails bootscreen with your Rails and Ruby versions.

5. Follow the guidelines to start developing your application. You may find
   the following resources handy:
    * [Getting Started with Rails](https://guides.rubyonrails.org/getting_started.html)
    * [Ruby on Rails Guides](https://guides.rubyonrails.org)
    * [The API Documentation](https://api.rubyonrails.org)

## Contributing

We encourage you to contribute to Ruby on Rails! Please check out the
[Contributing to Ruby on Rails guide](https://edgeguides.rubyonrails.org/contributing_to_ruby_on_rails.html) for guidelines about how to proceed. [Join us!](https://contributors.rubyonrails.org)

Trying to report a possible security vulnerability in Rails? Please
check out our [security policy](https://rubyonrails.org/security) for
guidelines about how to proceed.

Everyone interacting in Rails and its sub-projects' codebases, issue trackers, chat rooms, and mailing lists is expected to follow the Rails [code of conduct](https://rubyonrails.org/conduct).

## License

Ruby on Rails is released under the [MIT License](https://opensource.org/licenses/MIT).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
