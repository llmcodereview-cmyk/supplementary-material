# Technical System Context: mozilla/pdf.js

**Repository URL:** https://github.com/mozilla/pdf.js
**Primary Language:** JavaScript
**Description:** PDF Reader in JavaScript

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .c8rc.json
- .editorconfig
- .git-blame-ignore-revs
- .gitattributes
- .github/
  - CODEOWNERS
  - CONTRIBUTING.md
  - ISSUE_TEMPLATE/
  - SECURITY.md
  - dependabot.yml
  - fluent_linter_config.yml
  - fluent_linter_requirements.txt
  - font_tests_requirements.txt
  - security.png
  - workflows/
- .gitignore
- .mailmap
- .mcp.json
- .prettierignore
- .prettierrc
- .puppeteerrc
- .stylelintignore
- .stylelintrc
- .svglintrc.js
- AGENTS.md
- AUTHORS
- CLAUDE.md
- CODE_OF_CONDUCT.md
- EXPORT
- LICENSE
- README.md
- docs/
  - contents/
  - templates/
- eslint.config.mjs
- examples/
  - components/
  - image_decoders/
  - learning/
  - mobile-viewer/
  - node/
  - text-only/
  - webpack/
- extensions/
  - chromium/
- external/
  - .gitignore
  - bcmaps/
  - brotli/
  - builder/
  - ccov/
  - check_l10n/
  - chromium/
  - cmapscompress/
  - dist/
  - eslint_plugins/
  - iccs/
  - importL10n/
  - jbig2/
  - openjpeg/
  - qcms/
  - quickjs/
  - standard_fonts/
  - stylelint/
- gulpfile.mjs
- jsdoc.json
- l10n/
  - README.md
  - ach/
  - af/
  - an/
  - ar/
  - ast/
  - az/
  - be/
  - bg/
  - bn/
  - bo/
  - bqi/
  - br/
  - brx/
  - bs/
  - ca/
  - cak/
  - ckb/
  - cs/
  - cy/
  - da/
  - de/
  - dsb/
  - el/
  - en-CA/
  - en-GB/
  - en-US/
  - eo/
  - es-AR/
  - es-CL/
  - es-ES/
  - es-MX/
  - et/
  - eu/
  - fa/
  - ff/
  - fi/
  - fr/
  - fur/
  - fy-NL/
  - ga-IE/
  - gd/
  - gl/
  - gn/
  - gu-IN/
  - he/
  - hi-IN/
  - hr/
  - hsb/
  - hu/
  - hy-AM/
  - hye/
  - ia/
  - id/
  - is/
  - it/
  - ja/
  - ka/
  - kab/
  - kk/
  - km/
  - kn/
  - ko/
  - lij/
  - lo/
  - lt/
  - ltg/
  - lv/
  - meh/
  - mk/
  - ml/
  - mr/
  - ms/
  - my/
  - nb-NO/
  - ne-NP/
  - nl/
  - nn-NO/
  - oc/
  - pa-IN/
  - pl/
  - pt-BR/
  - pt-PT/
  - rm/
  - ro/
  - ru/
  - sat/
  - sc/
  - scn/
  - sco/
  - si/
  - sk/
  - skr/
  - sl/
  - son/
  - sq/
  - sr/
  - sv-SE/
  - szl/
  - ta/
  - te/
  - tg/
  - th/
  - tl/
  - tr/
  - trs/
  - uk/
  - ur/
  - uz/
  - vi/
  - wo/
  - xh/
  - zh-CN/
  - zh-TW/
- package-lock.json
- package.json
- pdfjs.config
- src/
  - core/
  - display/
  - images/
  - license_header.js
  - license_header_libre.js
  - pdf.image_decoders.js
  - pdf.js
  - pdf.sandbox.external.js
  - pdf.sandbox.js
  - pdf.scripting.js
  - pdf.worker.js
  - scripting_api/
  - shared/
- stylelint-mozcentral.json
- test/
  - .gitignore
  - add_test.mjs
  - annotation_layer_builder_overrides.css
  - bidi/
  - chromium/
  - color_utils.mjs
  - components/
  - coverage_utils.js
  - downloadutils.mjs
  - draw_layer_test.css
  - driver.js
  - font/
  - images/
  - integration/
  - pdfs/
  - reporter.js
  - resources/
  - stats/
  - test.mjs
  - test_manifest.json
  - test_slave.html
  - testutils.mjs
  - text_layer_test.css
  - types/
  - unit/
  - webserver.mjs
  - xfa_layer_builder_overrides.css
- tsconfig.json
- web/
  - .gitignore
  - alt_text_manager.js
  - annotation_editor_layer_builder.css
  - annotation_editor_layer_builder.js
  - annotation_editor_params.js
  - annotation_layer_builder.css
  - annotation_layer_builder.js
  - app.js
  - app_options.js
  - autolinker.js
  - base_download_manager.js
  - base_pdf_page_view.js
  - base_tree_viewer.js
  - caret_browsing.js
  - chrome-i18n-allow-access-to-file-urls.json
  - chromecom.js
  - comment_manager.css
  - comment_manager.js
  - compressed.tracemonkey-pldi-09.pdf
  - debugger.css
  - debugger.mjs
  - dialog.css
  - download_manager.js
  - draw_layer_builder.css
  - draw_layer_builder.js
  - editor_undo_bar.js
  - event_utils.js
  - external_services.js
  - firefox_print_service.js
  - firefoxcom.js
  - generic_scripting.js
  - generic_signature_storage.js
  - genericcom.js
  - genericl10n.js
  - grab_to_pan.js
  - images/
  - internal/
  - l10n.js
  - menu.css
  - menu.js
  - message_bar.css
  - new_alt_text_manager.js
  - overlay_manager.js
  - password_prompt.js
  - pdf_attachment_viewer.js
  - pdf_cursor_tools.js
  - pdf_document_properties.js
  - pdf_find_bar.js
  - pdf_find_controller.js
  - pdf_find_utils.js
  - pdf_history.js
  - pdf_layer_viewer.js
  - pdf_link_service.js
  - pdf_outline_viewer.js
  - pdf_page_detail_view.js
  - pdf_page_view.js
  - pdf_presentation_mode.js
  - pdf_print_service.js
  - pdf_rendering_queue.js
  - pdf_scripting_manager.component.js
  - pdf_scripting_manager.js
  - pdf_single_page_viewer.js
  - pdf_text_extractor.js
  - pdf_thumbnail_view.js
  - pdf_thumbnail_viewer.js
  - pdf_viewer.component.js
  - pdf_viewer.css
  - pdf_viewer.js
  - pdfjs.js
  - preferences.js
  - print_utils.js
  - renderable_view.js
  - secondary_toolbar.js
  - sidebar.css
  - sidebar.js
  - signature_manager.css
  - signature_manager.js
  - struct_tree_layer_builder.js
  - stubs-geckoview.js
  - text_accessibility.js
  - text_highlighter.js
  - text_layer_builder.css
  - text_layer_builder.js
  - toggle_button.css
  - toolbar-geckoview.js
  - toolbar.js
  - tree.css
  - ui_utils.js
  - view_history.js
  - viewer-geckoview.css
  - viewer-geckoview.html
  - viewer-geckoview.js
  - viewer-snippet-chrome-extension.html
  - viewer-snippet-chrome-overlays.html
  - viewer-snippet-firefox-extension.html
  - viewer-snippet.html
  - viewer.css
  - viewer.html
  - viewer.js
  - views_manager.css
  - views_manager.js
  - xfa_layer_builder.css
  - xfa_layer_builder.js
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `package.json`
```json
{
  "name": "pdf.js",
  "type": "module",
  "devDependencies": {
    "@babel/core": "^7.29.0",
    "@babel/preset-env": "^7.29.2",
    "@babel/runtime": "^7.29.2",
    "@eslint/json": "^1.2.0",
    "@fluent/bundle": "^0.19.1",
    "@fluent/dom": "^0.10.2",
    "@metalsmith/layouts": "^3.0.0",
    "@metalsmith/markdown": "^1.10.0",
    "@napi-rs/canvas": "^0.1.100",
    "@types/node": "^25.6.0",
    "autoprefixer": "^10.5.0",
    "babel-loader": "^10.1.1",
    "babel-plugin-add-header-comment": "^1.0.3",
    "babel-plugin-istanbul": "^8.0.0",
    "cached-iterable": "^0.3.0",
    "caniuse-lite": "^1.0.30001791",
    "core-js": "^3.49.0",
    "eslint": "^10.2.1",
    "eslint-config-prettier": "^10.1.8",
    "eslint-plugin-import-x": "^4.16.2",
    "eslint-plugin-jasmine": "^4.2.2",
    "eslint-plugin-no-unsanitized": "^4.1.5",
    "eslint-plugin-perfectionist": "^5.9.0",
    "eslint-plugin-prettier": "^5.5.5",
    "eslint-plugin-unicorn": "^64.0.0",
    "globals": "^17.5.0",
    "gulp": "^5.0.1",
    "gulp-cli": "^3.1.0",
    "gulp-postcss": "^10.0.0",
    "gulp-rename": "^2.1.0",
    "gulp-replace": "^1.1.4",
    "gulp-zip": "^6.1.0",
    "highlight.js": "^11.11.1",
    "istanbul-lib-coverage": "^3.2.2",
    "istanbul-lib-report": "^3.0.1",
    "istanbul-reports": "^3.2.0",
    "jasmine": "^6.2.0",
    "jsdoc": "^4.0.5",
    "jstransformer-nunjucks": "^1.2.0",
    "kleur": "^4.1.5",
    "metalsmith": "^2.7.0",
    "metalsmith-html-relative": "^2.0.11",
    "ordered-read-streams": "^2.0.0",
    "pngjs": "^7.0.0",
    "postcss": "^8.5.10",
    "postcss-discard-comments": "^7.0.7",
    "postcss-values-parser": "^7.0.0",
    "prettier": "^3.8.3",
    "puppeteer": "^24.42.0",
    "stylelint": "^17.9.0",
    "stylelint-prettier": "^5.0.3",
    "svglint": "^4.2.1",
    "terser-webpack-plugin": "^5.5.0",
    "tsc-alias": "^1.8.16",
    "ttest": "^4.0.0",
    "typescript": "^5.9.3",
    "vinyl": "^3.0.1",
    "webpack": "^5.106.2",
    "webpack-stream": "^7.0.0"
  },
  "repository": {
    "type": "git",
    "url": "git://github.com/mozilla/pdf.js.git"
  },
  "engines": {
    "node": ">=22.13.0 || >=24"
  },
  "license": "Apache-2.0"
}

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `README.md`
```markdown
# PDF.js [![CI](https://github.com/mozilla/pdf.js/actions/workflows/ci.yml/badge.svg?query=branch%3Amaster)](https://github.com/mozilla/pdf.js/actions/workflows/ci.yml?query=branch%3Amaster) [![codecov](https://codecov.io/gh/mozilla/pdf.js/branch/master/graph/badge.svg)](https://codecov.io/gh/mozilla/pdf.js)

[PDF.js](https://mozilla.github.io/pdf.js/) is a Portable Document Format (PDF) viewer that is built with HTML5.

PDF.js is community-driven and supported by Mozilla. Our goal is to
create a general-purpose, web standards-based platform for parsing and
rendering PDFs.

## Contributing

PDF.js is an open source project and always looking for more contributors. To
get involved, visit:

+ [Issue Reporting Guide](https://github.com/mozilla/pdf.js/blob/master/.github/CONTRIBUTING.md)
+ [Code Contribution Guide](https://github.com/mozilla/pdf.js/wiki/Contributing)
+ [Frequently Asked Questions](https://github.com/mozilla/pdf.js/wiki/Frequently-Asked-Questions)
+ [Good Beginner Bugs](https://github.com/mozilla/pdf.js/issues?q=is%3Aissue%20state%3Aopen%20label%3Agood-beginner-bug)
+ [Projects](https://github.com/mozilla/pdf.js/projects)

Feel free to stop by our [Matrix room](https://chat.mozilla.org/#/room/#pdfjs:mozilla.org) for questions or guidance.

## Getting Started

### Online demo

Please note that the "Modern browsers" version assumes native support for the
latest JavaScript features; please also see [this wiki page](https://github.com/mozilla/pdf.js/wiki/Frequently-Asked-Questions#faq-support).

+ Modern browsers: https://mozilla.github.io/pdf.js/web/viewer.html

+ Older browsers: https://mozilla.github.io/pdf.js/legacy/web/viewer.html

### Browser Extensions

#### Firefox

PDF.js is built into version 19+ of Firefox.

#### Chrome

+ The official extension for Chrome can be installed from the [Chrome Web Store](https://chrome.google.com/webstore/detail/pdf-viewer/oemmndcbldboiebfnladdacbdfmadadm).
*This extension is maintained by [@Rob--W](https://github.com/Rob--W).*
+ Build Your Own - Get the code as explained below and issue `npx gulp chromium`. Then open
Chrome, go to `Tools > Extension` and load the (unpackaged) extension from the
directory `build/chromium`.

### PDF debugger

Browser the internal structure of a PDF document with https://mozilla.github.io/pdf.js/internal-viewer/web/debugger.html

## Getting the Code

To get a local copy of the current code, clone it using git:

    $ git clone https://github.com/mozilla/pdf.js.git
    $ cd pdf.js

Next, install Node.js via the [official package](https://nodejs.org) or via
[nvm](https://github.com/creationix/nvm). If everything worked out, install
all dependencies for PDF.js:

    $ npm install

Finally, you need to start a local web server as some browsers do not allow opening
PDF files using a `file://` URL. Run:

    $ npx gulp server

and then you can open:

+ http://localhost:8888/web/viewer.html

Please keep in mind that this assumes the latest version of Mozilla Firefox; refer to [Building PDF.js](https://github.com/mozilla/pdf.js/blob/master/README.md#building-pdfjs) for non-development usage of the PDF.js library.

It is also possible to view all test PDF files on the right side by opening:

+ http://localhost:8888/test/pdfs/?frame

## Building PDF.js

In order to bundle all `src/` files into two production scripts and build the generic
viewer, run:

    $ npx gulp generic

If you need to support older browsers, run:

    $ npx gulp generic-legacy

This will generate `pdf.js` and `pdf.worker.js` in the `build/generic/build/` directory (respectively `build/generic-legacy/build/`).
Both scripts are needed but only `pdf.js` needs to be included since `pdf.worker.js` will
be loaded by `pdf.js`. The PDF.js files are large and should be minified for production.

## Using PDF.js in a web application

To use PDF.js in a web application you can choose to use a pre-built version of the library
or to build it from source. We supply pre-built versions for usage with NPM under
the `pdfjs-dist` name. For more information and examples please refer to the
[wiki page](https://github.com/mozilla/pdf.js/wiki/Setup-pdf.js-in-a-website) on this subject.

## Including via a CDN

PDF.js is hosted on several free CDNs:
 - https://www.jsdelivr.com/package/npm/pdfjs-dist
 - https://cdnjs.com/libraries/pdf.js
 - https://unpkg.com/pdfjs-dist/

## Learning

You can play with the PDF.js API directly from your browser using the live demos below:

+ [Interactive examples](https://mozilla.github.io/pdf.js/examples/index.html#interactive-examples)

More examples can be found in the [examples folder](https://github.com/mozilla/pdf.js/tree/master/examples/). Some of them are using the pdfjs-dist package, which can be built and installed in this repo directory via `npx gulp dist-install` command.

For an introduction to the PDF.js code, check out the presentation by our
contributor Julian Viereck:

+ https://www.youtube.com/watch?v=Iv15UY-4Fg8

More learning resources can be found at:

+ https://github.com/mozilla/pdf.js/wiki/Additional-Learning-Resources

The API documentation can be found at:

+ https://mozilla.github.io/pdf.js/api/

## Questions

Check out our FAQs and get answers to common questions:

+ https://github.com/mozilla/pdf.js/wiki/Frequently-Asked-Questions

Talk to us on Matrix:

+ https://chat.mozilla.org/#/room/#pdfjs:mozilla.org

File an issue:

+ https://github.com/mozilla/pdf.js/issues/new/choose

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
