# Technical System Context: webpack/webpack

**Repository URL:** https://github.com/webpack/webpack
**Primary Language:** JavaScript
**Description:** A bundler for javascript and friends. Packs many modules into a few bundled assets. Code Splitting allows for loading parts of the application on demand. Through "loaders", modules can be CommonJs, AMD, ES6 modules, CSS, Images, JSON, Coffeescript, LESS, ... and your custom stuff.

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .changeset/
  - README.md
  - anonymous-default-export-name-option.md
  - anonymous-default-export-runtime-helper.md
  - changelog-generator.mjs
  - changeset-validate.mjs
  - config.json
  - css-export-type-inline-source-map.md
  - css-publicpath-hash.md
  - five-jars-join.md
  - fuzzy-pigs-hide.md
  - gentle-papayas-hope.md
  - ispure-more-expression-types.md
  - prefetch-trigger-unhandled-rejection.md
  - sour-hornets-admire.md
  - violet-news-add.md
  - webpack-sources-buffers.md
- .editorconfig
- .gitattributes
- .github/
  - dependabot.yml
  - scripts/
  - workflows/
- .gitignore
- .gitmodules
- .husky/
  - pre-commit
- .istanbul.yml
- .npmrc
- .prettierignore
- .prettierrc.js
- AGENTS.md
- CHANGELOG.md
- CLAUDE.md
- CONTRIBUTING.md
- GOVERNANCE.md
- LICENSE
- README.md
- TESTING_DOCS.md
- WORKING_GROUP.md
- _SETUP.md
- assembly/
  - hash/
  - tsconfig.json
- bin/
  - webpack.js
- codecov.yml
- cspell.json
- declarations.d.ts
- declarations.test.d.ts
- declarations/
  - LoaderContext.d.ts
  - WebpackOptions.d.ts
  - index.d.ts
  - plugins/
- eslint.config.mjs
- examples/
  - README.md
  - aggressive-merging/
  - asset-svg-data-uri/
  - asset/
  - build-common.js
  - build-http/
  - buildAll.js
  - chunkhash/
  - cjs-tree-shaking/
  - code-splitted-require.context-amd/
  - code-splitted-require.context/
  - code-splitting-bundle-loader/
  - code-splitting-depend-on-advanced/
  - code-splitting-depend-on-simple/
  - code-splitting-harmony/
  - code-splitting-native-import-context-filter/
  - code-splitting-native-import-context/
  - code-splitting-specify-chunk-name/
  - code-splitting/
  - coffee-script/
  - common-chunk-and-vendor-chunk/
  - common-chunk-grandchildren/
  - commonjs/
  - css/
  - custom-javascript-parser/
  - custom-json-modules/
  - dll-app-and-vendor/
  - dll-entry-only/
  - dll-user/
  - dll/
  - dotenv/
  - examples.js
  - explicit-vendor-chunk/
  - externals/
  - extra-async-chunk-advanced/
  - extra-async-chunk/
  - harmony-interop/
  - harmony-library/
  - harmony-unused/
  - harmony/
  - http2-aggressive-splitting/
  - hybrid-routing/
  - lazy-compilation/
  - loader/
  - manifest-plugin/
  - many-pages/
  - markdown/
  - mixed/
  - module-code-splitting/
  - module-federation/
  - module-library/
  - module-worker/
  - module/
  - multi-compiler/
  - multi-part-library/
  - multiple-entry-points/
  - named-chunks/
  - node_modules/
  - nodejs-addons/
  - persistent-caching/
  - reexport-components/
  - require.context/
  - require.resolve/
  - scope-hoisting/
  - side-effects/
  - source-map/
  - source-mapping-url/
  - stats-detailed/
  - stats-minimal/
  - stats-none/
  - stats-normal/
  - stats-summary/
  - template-common.js
  - top-level-await/
  - two-explicit-vendor-chunks/
  - typescript/
  - virtual-modules/
  - wasm-bindgen-esm/
  - wasm-complex/
  - wasm-simple-source-phase/
  - wasm-simple/
  - worker/
- generate-types-config.js
- hot/
  - dev-server.js
  - emitter-event-target.js
  - emitter.js
  - lazy-compilation-node.js
  - lazy-compilation-universal.js
  - lazy-compilation-web.js
  - load-http.js
  - log-apply-result.js
  - log.js
  - only-dev-server.js
  - poll.js
  - signal.js
- jest.config.js
- lib/
  - APIPlugin.js
  - AsyncDependenciesBlock.js
  - AutomaticPrefetchPlugin.js
  - BannerPlugin.js
  - Cache.js
  - CacheFacade.js
  - Chunk.js
  - ChunkGraph.js
  - ChunkGroup.js
  - ChunkTemplate.js
  - CleanPlugin.js
  - CodeGenerationResults.js
  - CompatibilityPlugin.js
  - Compilation.js
  - Compiler.js
  - ConcatenationScope.js
  - ConditionalInitFragment.js
  - ConstPlugin.js
  - ContextExclusionPlugin.js
  - ContextModule.js
  - ContextModuleFactory.js
  - ContextReplacementPlugin.js
  - DefinePlugin.js
  - DependenciesBlock.js
  - Dependency.js
  - DependencyTemplate.js
  - DependencyTemplates.js
  - DotenvPlugin.js
  - DynamicEntryPlugin.js
  - EntryOptionPlugin.js
  - EntryPlugin.js
  - Entrypoint.js
  - EnvironmentPlugin.js
  - ErrorHelpers.js
  - EvalDevToolModulePlugin.js
  - EvalSourceMapDevToolPlugin.js
  - ExportsInfo.js
  - ExportsInfoApiPlugin.js
  - ExternalModule.js
  - ExternalModuleFactoryPlugin.js
  - ExternalsPlugin.js
  - FileSystemInfo.js
  - FlagAllModulesAsUsedPlugin.js
  - FlagDependencyExportsPlugin.js
  - FlagDependencyUsagePlugin.js
  - FlagEntryExportAsUsedPlugin.js
  - Generator.js
  - HotModuleReplacementPlugin.js
  - HotUpdateChunk.js
  - IgnorePlugin.js
  - IgnoreWarningsPlugin.js
  - InitFragment.js
  - JavascriptMetaInfoPlugin.js
  - LibraryTemplatePlugin.js
  - LoaderOptionsPlugin.js
  - LoaderTargetPlugin.js
  - MainTemplate.js
  - ManifestPlugin.js
  - Module.js
  - ModuleFactory.js
  - ModuleFilenameHelpers.js
  - ModuleGraph.js
  - ModuleGraphConnection.js
  - ModuleInfoHeaderPlugin.js
  - ModuleProfile.js
  - ModuleSourceTypeConstants.js
  - ModuleTemplate.js
  - ModuleTypeConstants.js
  - MultiCompiler.js
  - MultiStats.js
  - MultiWatching.js
  - NoEmitOnErrorsPlugin.js
  - NodeStuffPlugin.js
  - NormalModule.js
  - NormalModuleFactory.js
  - NormalModuleReplacementPlugin.js
  - NullFactory.js
  - OptimizationStages.js
  - OptionsApply.js
  - Parser.js
  - PlatformPlugin.js
  - PrefetchPlugin.js
  - ProgressPlugin.js
  - ProvidePlugin.js
  - RawModule.js
  - RecordIdsPlugin.js
  - RequestShortener.js
  - ResolverFactory.js
  - RuntimeGlobals.js
  - RuntimeModule.js
  - RuntimePlugin.js
  - RuntimeTemplate.js
  - SelfModuleFactory.js
  - SingleEntryPlugin.js
  - SourceMapDevToolModuleOptionsPlugin.js
  - SourceMapDevToolPlugin.js
  - Stats.js
  - Template.js
  - TemplatedPathPlugin.js
  - UseStrictPlugin.js
  - WarnCaseSensitiveModulesPlugin.js
  - WarnDeprecatedOptionPlugin.js
  - WarnNoModeSetPlugin.js
  - WatchIgnorePlugin.js
  - Watching.js
  - WebpackError.js
  - WebpackIsIncludedPlugin.js
  - WebpackOptionsApply.js
  - WebpackOptionsDefaulter.js
  - asset/
  - async-modules/
  - buildChunkGraph.js
  - cache/
  - cli.js
  - config/
  - container/
  - css/
  - debug/
  - dependencies/
  - dll/
  - electron/
  - errors/
  - esm/
  - hmr/
  - ids/
  - index.js
  - javascript/
  - json/
  - library/
  - logging/
  - node/
  - optimize/
  - performance/
  - prefetch/
  - rules/
  - runtime/
  - schemes/
  - serialization/
  - sharing/
  - stats/
  - url/
  - util/
  - validateSchema.js
  - wasm-async/
  - wasm-sync/
  - wasm/
  - web/
  - webpack.js
  - webworker/
- module.d.ts
- open-bot.yaml
- package.json
- schemas/
  - WebpackOptions.check.d.ts
  - WebpackOptions.check.js
  - WebpackOptions.json
  - _container.json
  - _sharing.json
  - plugins/
- setup/
  - setup.js
- test/
  - AbstractMethodError.unittest.js
  - AppendOnlyStackedSet.unittest.js
  - ArrayHelpers.unittest.js
  - BannerPlugin.test.js
  - BenchmarkTestCases.benchmark.mjs
  - BinaryMiddleware.unittest.js
  - BuildDependencies.longtest.js
  - ChangesAndRemovals.test.js
  - Chunk.unittest.js
  - CleanPlugin.unittest.js
  - Cli.basictest.js
  - Compiler-caching.test.js
  - Compiler-filesystem-caching.test.js
  - Compiler.test.js
  - ConfigCacheTestCases.basictest.js
  - ConfigTestCases.basictest.js
  - ConfigTestCases.template.js
  - ContextModule.unittest.js
  - ContextModuleFactory.unittest.js
  - Defaults.unittest.js
  - Errors.test.js
  - Examples.test.js
  - FileSystemInfo.unittest.js
  - HotModuleReplacementPlugin.test.js
  - HotTestCases.template.js
  - HotTestCasesAsyncNode.test.js
  - HotTestCasesNode.test.js
  - HotTestCasesWeb.test.js
  - HotTestCasesWebWorker.test.js
  - JavascriptParser.unittest.js
  - LazySet.unittest.js
  - LocalModulesHelpers.unittest.js
  - MemoryLimitTestCases.test.js
  - ModuleDependencyError.unittest.js
  - MultiCompiler.test.js
  - MultiItemCache.unittest.js
  - MultiStats.test.js
  - MultiWatching.unittest.js
  - NodeTemplatePlugin.test.js
  - NormalModule.unittest.js
  - PersistentCaching.test.js
  - ProfilingPlugin.test.js
  - ProfilingPlugin.unittest.js
  - ProgressPlugin.test.js
  - Queue.unittest.js
  - README.md
  - RawModule.unittest.js
  - RequestShortener.unittest.js
  - RuntimeTemplate.unittest.js
  - SemVer.unittest.js
  - SharingUtil.unittest.js
  - SideEffectsFlagPlugin.unittest.js
  - SortableSet.unittest.js
  - Stats.test.js
  - StatsTestCases.basictest.js
  - Template.unittest.js
  - TestCases.template.js
  - TestCasesAllCombined.longtest.js
  - TestCasesCachePack.longtest.js
  - TestCasesDevelopment.test.js
  - TestCasesDevtoolCheapSourceMap.test.js
  - TestCasesDevtoolEval.test.js
  - TestCasesDevtoolEvalCheapModuleSourceMap.test.js
  - TestCasesDevtoolEvalCheapSourceMap.test.js
  - TestCasesDevtoolEvalDeterministicModuleIds.test.js
  - TestCasesDevtoolEvalNamedModules.test.js
  - TestCasesDevtoolEvalSourceMap.test.js
  - TestCasesDevtoolInlineCheapSourceMap.test.js
  - TestCasesDevtoolInlineSourceMap.longtest.js
  - TestCasesDevtoolSourceMap.longtest.js
  - TestCasesHot.test.js
  - TestCasesMinimizedSourceMap.longtest.js
  - TestCasesModule.test.js
  - TestCasesNormal.basictest.js
  - TestCasesProdGlobalUsed.test.js
  - TestCasesProduction.longtest.js
  - URLAbsoluteSpecifier.unittest.js
  - Validation.test.js
  - WasmHashes.unittest.js
  - Watch.test.js
  - WatchCacheUnaffectedTestCases.longtest.js
  - WatchClose.test.js
  - WatchDetection.test.js
  - WatchSuspend.test.js
  - WatchTestCases.longtest.js
  - WatchTestCases.template.js
  - WatcherEvents.test.js
  - WebpackError.unittest.js
  - __snapshots__/
  - benchmarkCases/
  - cases/
  - checkArrayExpectation.js
  - cleverMerge.unittest.js
  - compareLocations.unittest.js
  - compareSourceOrder.unittest.js
  - compareStringsNumeric.unittest.js
  - compileBooleanMatcher.unittest.js
  - configCases/
  - deterministicGrouping.unittest.js
  - extractSourceMap.unittest.js
  - extractUrlAndGlobal.unittest.js
  - findGraphRoots.unittest.js
  - fixtures/
  - formatLocation.unittest.js
  - formatSize.unittest.js
  - harness/
  - helpers/
  - hotCases/
  - hotPlayground/
  - identifier.unittest.js
  - memoryLimitCases/
  - mimeTypes.unittest.js
  - nonNumericOnlyHash.unittest.js
  - numberHash.unittest.js
  - objectToMap.unittest.js
  - parseJson.unittest.js
  - patch-node-env.js
  - propertyAccess.unittest.js
  - propertyName.unittest.js
  - setupTestFramework.js
  - smartGrouping.unittest.js
  - statsCases/
  - target-browserslist.unittest.js
  - test262-cases
  - test262.spectest.js
  - typesCases/
  - walkCssTokens.unittest.js
  - watchCases/
- tooling/
  - decode-debug-hash.js
  - generate-runtime-code.js
  - generate-wasm-code.js
  - print-cache-file.js
- tsconfig.hot.json
- tsconfig.json
- tsconfig.module.test.json
- tsconfig.types.benchmark.json
- tsconfig.types.json
- tsconfig.types.test.json
- tsconfig.validation.json
- types.d.ts
- yarn.lock
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "webpack",
  "version": "5.106.2",
  "description": "Packs ECMAScript/CommonJs/AMD modules for the browser. Allows you to split your codebase into multiple bundles, which can be loaded on demand. Supports loaders to preprocess files, i.e. json, jsx, es7, css, less, ... and your custom stuff.",
  "homepage": "https://github.com/webpack/webpack",
  "bugs": "https://github.com/webpack/webpack/issues",
  "repository": {
    "type": "git",
    "url": "https://github.com/webpack/webpack.git"
  },
  "funding": {
    "type": "opencollective",
    "url": "https://opencollective.com/webpack"
  },
  "license": "MIT",
  "author": "Tobias Koppers @sokra",
  "main": "lib/index.js",
  "types": "types.d.ts",
  "bin": {
    "webpack": "bin/webpack.js"
  },
  "files": [
    "lib/",
    "bin/",
    "hot/",
    "schemas/",
    "SECURITY.md",
    "module.d.ts",
    "types.d.ts"
  ],
  "scripts": {
    "prepare": "husky",
    "setup": "node ./setup/setup.js",
    "prelint": "yarn setup",
    "lint": "yarn lint:code && yarn lint:special && yarn lint:types && yarn lint:types-test && yarn lint:types-benchmark && yarn lint:types-module-test && yarn lint:types-hot && yarn fmt:check && yarn lint:spellcheck",
    "lint:code": "node node_modules/eslint/bin/eslint.js --cache .",
    "lint:special": "node node_modules/tooling/lockfile-lint && node node_modules/tooling/schemas-lint && node node_modules/tooling/inherit-types && node node_modules/tooling/format-schemas && node tooling/generate-runtime-code.js && node tooling/generate-wasm-code.js && node node_modules/tooling/compile-to-definitions && node node_modules/tooling/precompile-schemas && node node_modules/tooling/generate-types --no-template-literals",
    "lint:types": "tsc",
    "lint:types-test": "tsc -p tsconfig.types.test.json",
    "lint:types-benchmark": "tsc -p tsconfig.types.benchmark.json",
    "lint:types-hot": "tsc -p tsconfig.hot.json",
    "lint:types-module-test": "tsc -p tsconfig.module.test.json",
    "lint:spellcheck": "cspell --cache --no-must-find-files --quiet \"**/*.*\"",
    "validate:changeset": "node .changeset/changeset-validate.mjs",
    "validate:types": "tsc -p tsconfig.validation.json",
    "fmt": "yarn fmt:base --log-level warn --write",
    "fmt:check": "yarn fmt:base --check",
    "fmt:base": "node node_modules/prettier/bin/prettier.cjs --cache --ignore-unknown .",
    "fix": "yarn fix:code && yarn fix:special && yarn fmt",
    "fix:code": "yarn lint:code --fix",
    "fix:special": "node node_modules/tooling/inherit-types --write && node node_modules/tooling/format-schemas --write && node tooling/generate-runtime-code.js --write && node tooling/generate-wasm-code.js --write && node node_modules/tooling/compile-to-definitions --write && node node_modules/tooling/precompile-schemas --write && node node_modules/tooling/generate-types --no-template-literals --write",
    "build:examples": "cd examples && node buildAll.js",
    "benchmark": "node --max-old-space-size=6144 --experimental-vm-modules --trace-deprecation --hash-seed=1 --random-seed=1 --no-opt --predictable --predictable-gc-schedule --interpreted-frames-native-stack --allow-natives-syntax --expose-gc --no-concurrent-sweeping ./test/BenchmarkTestCases.benchmark.mjs",
    "pretest": "yarn lint",
    "test": "yarn test:base",
    "test:base": "node --expose-gc --max-old-space-size=4096 --experimental-vm-modules --trace-deprecation node_modules/jest-cli/bin/jest --logHeapUsage",
    "test:basic": "yarn test:base --testMatch \"<rootDir>/test/*.basictest.js\"",
    "test:basic:deno": "yarn test:base:deno --testMatch \"<rootDir>/test/*.basictest.js\"",
    "test:unit": "yarn test:base --testMatch \"<rootDir>/test/*.unittest.js\"",
    "test:integration": "yarn test:base --testMatch \"<rootDir>/test/*.{basictest,longtest,test}.js\"",
    "test:integration:a": "yarn test:base --testMatch \"<rootDir>/test/*.{basictest,test}.js\"",
    "test:integration:b": "yarn test:base --testMatch \"<rootDir>/test/*.longtest.js\"",
    "test:test262": "yarn test:base --testMatch \"<rootDir>/test/*.spectest.js\"",
    "test:base:deno": "deno --allow-read --allow-env --allow-sys --allow-ffi --allow-write --allow-run --v8-flags='--max-old-space-size=4096' ./node_modules/jest-cli/bin/jest.js --logHeapUsage",
    "test:update-snapshots": "yarn test:base -u",
    "report:cover": "nyc report --reporter=lcov  --reporter=text -t coverage",
    "report:cover:clean": "rimraf .nyc_output coverage",
    "report:cover:merge": "yarn mkdirp .nyc_output && nyc merge .nyc_output coverage/coverage-nyc.json && rimraf .nyc_output",
    "types:cover": "node node_modules/tooling/type-coverage",
    "types:cover:report": "rimraf coverage && yarn types:cover && yarn report:cover && open-cli coverage/lcov-report/index.html",
    "cover": "yarn cover:all && yarn report:cover",
    "cover:base": "node --expose-gc --max-old-space-size=4096 --experimental-vm-modules node_modules/jest-cli/bin/jest --logHeapUsage",
    "cover:all": "yarn cover:base --coverage",
    "cover:unit": "yarn cover:base --testMatch \"<rootDir>/test/*.unittest.js\" --coverage",
    "cover:basic": "yarn cover:base --testMatch \"<rootDir>/test/*.basictest.js\" --coverage",
    "cover:integration": "yarn cover:base --testMatch \"<rootDir>/test/*.{basictest,longtest,test}.js\" --coverage",
    "cover:integration:a": "yarn cover:base --testMatch \"<rootDir>/test/*.{basictest,test}.js\" --coverage",
    "cover:integration:b": "yarn cover:base --testMatch \"<rootDir>/test/*.longtest.js\" --coverage",
    "cover:test262": "yarn cover:base --testMatch \"<rootDir>/test/*.spectest.js\" --coverage"
  },
  "lint-staged": {
    "*.{js,cjs,mjs}": [
      "node node_modules/eslint/bin/eslint.js --cache --fix"
    ],
    "*": [
      "node node_modules/prettier/bin/prettier.cjs --cache --write --ignore-unknown",
      "cspell --cache --no-must-find-files"
    ]
  },
  "dependencies": {
    "@types/estree": "^1.0.8",
    "@types/json-schema": "^7.0.15",
    "
...[TRUNCATED]...
```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing

From opening a bug report to creating a pull request: every contribution is
appreciated and welcome. If you're planning to implement a new feature or change
the API please create an issue first. This way we can ensure that your precious
work is not in vain.

## Issues

Most of the time, if webpack is not working correctly for you, it is a simple configuration issue.

If you are still having difficulty after looking over your configuration carefully, please post
a question to [Discussions](https://github.com/webpack/webpack/discussions), [StackOverflow with the webpack tag](https://stackoverflow.com/tags/webpack) or ask this in our [Discord](https://discord.gg/5sxFZPdx2k). Questions
that include your webpack.config.js, relevant files, and the full error message are more likely to receive responses.

> ⚠️ Note on dependency vulnerability warnings
>
> Tools like `npm audit` may report vulnerabilities originating from development-only dependencies
> (for example `webpack-dev-server`). These warnings do not always indicate a security issue
> in your production bundle.
>
> Before opening an issue, please check whether the warning comes from a dev dependency
> and whether an update or workaround already exists.

**If you have discovered a bug or have a feature suggestion, please [create an issue on GitHub](https://github.com/webpack/webpack/issues/new).**

Do you want to fix an issue? Look at the issues with a tag of [Send a PR](https://github.com/webpack/webpack/issues?q=is%3Aissue%20state%3Aopen%20label%3A%22Send%20a%20PR%22). Here are some of the key labels you may encounter:

- **bug**: An unexpected problem or unintended behavior.
- **enhancement**: A suggestion for a new feature or improvement.
- **question**: Requests for clarification or more information.
- **documentation**: Issues related to improving or adding documentation.

## Contributing to the webpack ecosystem

If you have created your own loader/plugin please include it on the relevant documentation pages:

- [List of loaders](https://webpack.js.org/loaders/) or [awesome-webpack](https://github.com/webpack-contrib/awesome-webpack#loaders)
- [List of plugins](https://webpack.js.org/plugins) or [awesome-webpack](https://github.com/webpack-contrib/awesome-webpack#webpack-plugins)

## Setup

[Set up your local webpack repository](_SETUP.md)

## Submitting Changes

After getting some feedback, push to your fork and submit a pull request. We
may suggest some changes or improvements or alternatives, but for small changes
your pull request should be accepted quickly.

Things that will increase the chance that your pull request is accepted:

- [Write tests](./test/README.md)
- Follow the existing coding style
- Write a [good commit message](https://tbaggery.com/2008/04/19/a-note-about-git-commit-messages.html)
- For a major fix/feature make sure your PR has an issue and if it doesn't, please create one. This would help discussion with the community, and polish ideas in case of a new feature.
- Make sure your PR's description contains GitHub's special keyword references that automatically close the related issue when the PR is merged. ([More info](https://github.com/blog/1506-closing-issues-via-pull-requests))
- When you have a lot of commits in your PR, it's good practice to squash all your commits in one single commit. ([Learn how to squash here](https://davidwalsh.name/squash-commits-git))
- For a better understanding of the folder structure and testing procedures, refer to the [Testing Documentation](./TESTING_DOCS.md).

## Documentation

webpack is insanely feature rich and documentation is a huge time sink. We
greatly appreciate any time spent fixing typos or clarifying sections in the
documentation. [See a list of issues with the documentation tag](https://github.com/webpack/webpack/labels/documentation),
or [check out the issues on the documentation website's repository](https://github.com/webpack/webpack.js.org/issues).

## Types

webpack is statically typed using JSDoc annotation and TypeScript. If you would like to export a new type which doesn't belong to a public API, then you can do so by declaring it in `webpack/lib/index.js`.

`webpack/lib/index.js`

```js
/** @typedef {import("./NormalModuleFactory").ResolveData} ResolveData */
```

Then, automatically generate the type declarations by running `yarn fix` locally, and the changes you have made will be reflected in `types.d.ts`.

## Discussions

For discussions please use our [Discussions](https://github.com/webpack/webpack/discussions).

## Join the development

- Before you join development, please [set up the project](./_SETUP.md) on your local machine, run it and go through the application completely. Use any command you can find and see what it does. Explore.

  > Don't worry ... Nothing will happen to the project or to you due to the exploring. The only thing that will happen is you'll be more familiar with what is where and might even get some cool ideas on how to improve various aspects of the project.

- If you would like to work on an issue, drop in a comment at the issue. If it is already assigned to someone, but there is no sign of any work being done, please feel free to drop in a comment so that the issue can be assigned to you if the previous assignee has dropped it entirely.

```

### Source: `README.md`
```markdown
<div align="center">
  <a href="https://github.com/webpack/webpack">
    <img width="200" height="200" src="https://webpack.js.org/assets/icon-square-big.svg">
  </a>
  <br>
  <br>

[![npm][npm]][npm-url]

[![node][node]][node-url]
[![builds1][builds1]][builds1-url]
[![dependency-review][dependency-review]][dependency-review-url]
[![coverage][cover]][cover-url]
[![pkg.pr.new](https://pkg.pr.new/badge/webpack/webpack)](https://pkg.pr.new/~/webpack/webpack)
[![PR's welcome][prs]][prs-url]
[![compatibility-score](https://api.dependabot.com/badges/compatibility_score?dependency-name=webpack&package-manager=npm_and_yarn&previous-version=5.72.1&new-version=5.73.0)](https://docs.github.com/en/code-security/dependabot/dependabot-security-updates/about-dependabot-security-updates#about-compatibility-scores)
[![downloads](https://img.shields.io/npm/dm/webpack.svg)](https://npmcharts.com/compare/webpack?minimal=true)
[![install-size](https://packagephobia.com/badge?p=webpack)](https://packagephobia.com/result?p=webpack)
[![backers](https://opencollective.com/webpack/backers/badge.svg)](https://opencollective.com/webpack#backer)
[![sponsors](https://opencollective.com/webpack/sponsors/badge.svg)](https://opencollective.com/webpack#sponsors)
[![contributors](https://img.shields.io/github/contributors/webpack/webpack.svg)](https://github.com/webpack/webpack/graphs/contributors)
[![discussions](https://img.shields.io/github/discussions/webpack/webpack)](https://github.com/webpack/webpack/discussions)
[![discord](https://img.shields.io/discord/1180618526436888586?label=discord&logo=discord&logoColor=white&style=flat)](https://discord.gg/5sxFZPdx2k)
[![LFX Health Score](https://insights.linuxfoundation.org/api/badge/health-score?project=webpack)](https://insights.linuxfoundation.org/project/webpack)

  <h1>webpack</h1>
  <p>
    Webpack is a module bundler. Its main purpose is to bundle JavaScript files for usage in a browser, yet it is also capable of transforming, bundling, or packaging just about any resource or asset.
  </p>
</div>

## Table of Contents

- [Install](#install)
- [Introduction](#introduction)
- [Concepts](#concepts)
- [Contributing](#contributing)
- [Support](#support)
- [Current project members](#current-project-members)
  - [TSC (Technical Steering Committee)](#tsc-technical-steering-committee)
  - [Core Collaborators](#core-collaborators)
- [Sponsoring](#sponsoring)
  - [Premium Partners](#premium-partners)
  - [Gold Sponsors](#gold-sponsors)
  - [Silver Sponsors](#silver-sponsors)
  - [Bronze Sponsors](#bronze-sponsors)
  - [Backers](#backers)
- [Special Thanks](#special-thanks-to)

## Install

Install with npm:

```bash
npm install --save-dev webpack
```

Install with yarn:

```bash
yarn add webpack --dev
```

## Introduction

Webpack is a bundler for modules. The main purpose is to bundle JavaScript
files for usage in a browser, yet it is also capable of transforming, bundling,
or packaging just about any resource or asset.

**TL;DR**

- Bundles [ES Modules](https://www.2ality.com/2014/09/es6-modules-final.html), [CommonJS](https://wiki.commonjs.org/), and [AMD](https://github.com/amdjs/amdjs-api/wiki/AMD) modules (even combined).
- Can create a single bundle or multiple chunks that are asynchronously loaded at runtime (to reduce initial loading time).
- Dependencies are resolved during compilation, reducing the runtime size.
- Loaders can preprocess files while compiling, e.g. TypeScript to JavaScript, Handlebars strings to compiled functions, images to Base64, etc.
- Highly modular plugin system to do whatever else your application requires.

#### Learn about webpack through videos!

- [Understanding Webpack - Video 1](https://www.youtube.com/watch?v=xj93pvQIsRo)
- [Understanding Webpack - Video 2](https://www.youtube.com/watch?v=4tQiJaFzuJ8)

### Get Started

Check out webpack's quick [**Get Started**](https://webpack.js.org/guides/getting-started) guide and the [other guides](https://webpack.js.org/guides/).

### Browser Compatibility

Webpack supports all browsers that are [ES5-compliant](https://kangax.github.io/compat-table/es5/) (IE8 and below are not supported).
Webpack also needs `Promise` for `import()` and `require.ensure()`. If you want to support older browsers, you will need to [load a polyfill](https://webpack.js.org/guides/shimming/) before using these expressions.

## Concepts

### [Plugins](https://webpack.js.org/plugins/)

Webpack has a [rich plugin
interface](https://webpack.js.org/plugins/). Most of the features
within webpack itself use this plugin interface. This makes webpack very
**flexible**.

|                   Name                    |       Status       |    Install Size     | Description                                                                             |
| :---------------------------------------: | :----------------: | :-----------------: | :-------------------------------------------------------------------------------------- |
|    [mini-css-extract-plugin][mini-css]    |  ![mini-css-npm]   |  ![mini-css-size]   | Extracts CSS into separate files. It creates a CSS file per JS file which contains CSS. |
| [compression-webpack-plugin][compression] | ![compression-npm] | ![compression-size] | Prepares compressed versions of assets to serve them with Content-Encoding              |
|  [html-bundler-webpack-plugin][bundler]   |   ![bundler-npm]   |   ![bundler-size]   | Renders a template (EJS, Handlebars, Pug) with referenced source asset files into HTML. |
|    [html-webpack-plugin][html-plugin]     | ![html-plugin-npm] | ![html-plugin-size] | Simplifies creation of HTML files (`index.html`) to serve your bundles                  |
|         [pug-plugin][pug-plugin]          | ![pug-plugin-npm]  | ![pug-plugin-size]  | Renders Pug files to HTML, extracts JS and CSS from sources specified directly in Pug.  |

[common-npm]: https://img.shields.io/npm/v/webpack.svg
[mini-css]: https://github.com/webpack-contrib/mini-css-extract-plugin
[mini-css-npm]: https://img.shields.io/npm/v/mini-css-extract-plugin.svg
[mini-css-size]: https://packagephobia.com/badge?p=mini-css-extract-plugin
[component]: https://github.com/webpack-contrib/component-webpack-plugin
[component-npm]: https://img.shields.io/npm/v/component-webpack-plugin.svg
[component-size]: https://packagephobia.com/badge?p=component-webpack-plugin
[compression]: https://github.com/webpack-contrib/compression-webpack-plugin
[compression-npm]: https://img.shields.io/npm/v/compression-webpack-plugin.svg
[compression-size]: https://packagephobia.com/badge?p=compression-webpack-plugin
[bundler]: https://github.com/webdiscus/html-bundler-webpack-plugin
[bundler-npm]: https://img.shields.io/npm/v/html-bundler-webpack-plugin.svg
[bundler-size]: https://packagephobia.com/badge?p=html-bundler-webpack-plugin
[html-plugin]: https://github.com/jantimon/html-webpack-plugin
[html-plugin-npm]: https://img.shields.io/npm/v/html-webpack-plugin.svg
[html-plugin-size]: https://packagephobia.com/badge?p=html-webpack-plugin
[pug-plugin]: https://github.com/webdiscus/pug-plugin
[pug-plugin-npm]: https://img.shields.io/npm/v/pug-plugin.svg
[pug-plugin-size]: https://packagephobia.com/badge?p=pug-plugin

### [Loaders](https://webpack.js.org/loaders/)

Webpack enables the use of loaders to preprocess files. This allows you to bundle
**any static resource** way beyond JavaScript. You can easily [write your own
loaders](https://webpack.js.org/api/loaders/) using Node.js.

Loaders are activated by using `loadername!` prefixes in `require()` statements,
or are automatically applied via regex from your webpack configuration.

#### JSON

|                                                                                       Name                                                                                       |   Status    | Install Size |           Description            |
| :------------------------------------------------------------------------------------------------------------------------------------------------------------------------------: | :---------: | :----------: | :------------------------------: |
| <a href="https://github.com/awnist/cson-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/coffeescript/coffeescript-original.svg"></a> | ![cson-npm] | ![cson-size] | Loads and transpiles a CSON file |

[cson-npm]: https://img.shields.io/npm/v/cson-loader.svg
[cson-size]: https://packagephobia.com/badge?p=cson-loader

#### Transpiling

|                                                                                                                             Name                                                                                                                             |    Status     |  Install Size  | Description                                                                                       |
| :----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------: | :-----------: | :------------: | :------------------------------------------------------------------------------------------------ |
|                                   <a href="https://github.com/babel/babel-loader"><img width="48" height="48" title="babel-loader" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/babel/babel-original.svg"></a>                                    | ![babel-npm]  | ![babel-size]  | Loads ES2015+ code and transpiles to ES5 using <a href="https://github.com/babel/babel">Babel</a> |
| <a href="https://github.com/TypeStrong/ts-loader"><img width="48" height="48" src="https://raw.githubusercontent.com/microsoft/TypeScript-Website/f407e1ae19e5e990d9901ac8064a32a8cc60edf0/packages/typescriptlang-org/static/branding/ts-logo-128.svg"></a> |  ![type-npm]  |  ![type-size]  | Loads TypeScript like JavaScript                                                                  |
|                                 <a href="https://github.com/webpack-contrib/coffee-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/coffeescript/coffeescript-original.svg"></a>                                  | ![coffee-npm] | ![coffee-size] | Loads CoffeeScript like JavaScript                                                                |

[babel-npm]: https://img.shields.io/npm/v/babel-loader.svg
[babel-size]: https://packagephobia.com/badge?p=babel-loader
[coffee-npm]: https://img.shields.io/npm/v/coffee-loader.svg
[coffee-size]: https://packagephobia.com/badge?p=coffee-loader
[type-npm]: https://img.shields.io/npm/v/ts-loader.svg
[type-size]: https://packagephobia.com/badge?p=ts-loader

#### Templating

|                                                                                         Name                                                                                         |     Status      |   Install Size   | Description                                                                             |
| :----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------: | :-------------: | :--------------: | :-------------------------------------------------------------------------------------- |
|     <a href="https://github.com/webpack-contrib/html-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/html5/html5-original.svg"></a>      |   ![html-npm]   |   ![html-size]   | Exports HTML as string, requires references to static resources                         |
|      <a href="https://github.com/webdiscus/pug-loader"><img width="48" height="48" src="https://cdn.rawgit.com/pugjs/pug-logo/master/SVG/pug-final-logo-_-colour-128.svg"></a>       |   ![pug-npm]    |   ![pug-size]    | Compiles Pug to a function or HTML string, useful for use with Vue, React, Angular      |
|    <a href="https://github.com/peerigon/markdown-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/markdown/markdown-original.svg"></a>    |    ![md-npm]    |    ![md-size]    | Compiles Markdown to HTML                                                               |
|                      <a href="https://github.com/posthtml/posthtml-loader"><img width="48" height="48" src="https://posthtml.github.io/posthtml/logo.svg"></a>                       | ![posthtml-npm] | ![posthtml-size] | Loads and transforms a HTML file using [PostHTML](https://github.com/posthtml/posthtml) |
| <a href="https://github.com/pcardune/handlebars-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/handlebars/handlebars-original.svg"></a> |   ![hbs-npm]    |   ![hbs-size]    | Compiles Handlebars to HTML                                                             |

[html-npm]: https://img.shields.io/npm/v/html-loader.svg
[html-size]: https://packagephobia.com/badge?p=html-loader
[pug-npm]: https://img.shields.io/npm/v/@webdiscus/pug-loader.svg
[pug-size]: https://packagephobia.com/badge?p=@webdiscus/pug-loader
[jade-npm]: https://img.shields.io/npm/v/jade-loader.svg
[jade-size]: https://packagephobia.com/badge?p=jade-loader
[md-npm]: https://img.shields.io/npm/v/markdown-loader.svg
[md-size]: https://packagephobia.com/badge?p=markdown-loader
[posthtml-npm]: https://img.shields.io/npm/v/posthtml-loader.svg
[posthtml-size]: https://packagephobia.com/badge?p=posthtml-loader
[hbs-npm]: https://img.shields.io/npm/v/handlebars-loader.svg
[hbs-size]: https://packagephobia.com/badge?p=handlebars-loader

#### Styling

|                                                                                      Name                                                                                       |     Status     |  Install Size   | Description                                                              |
| :-----------------------------------------------------------------------------------------------------------------------------------------------------------------------------: | :------------: | :-------------: | :----------------------------------------------------------------------- |
|                                                     <a href="https://github.com/webpack-contrib/style-loader">`<style>`</a>                                                     |  ![style-npm]  |  ![style-size]  | Add exports of a module as style to DOM                                  |
|    <a href="https://github.com/webpack-contrib/css-loader"><img width="48" height="48" src="https://cdn.jsdelivr.net/gh/devicons/devicon/icons/css3/css3-original.svg"></a>     |   ![css-npm]   |   ![css-size]   | Loads CSS file with resolved imports and returns CSS code                |
| <a href="https://github.com/webpack-contrib/les
...[TRUNCATED]...
```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
