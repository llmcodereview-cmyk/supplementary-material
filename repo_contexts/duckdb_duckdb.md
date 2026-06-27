# Technical System Context: duckdb/duckdb

**Repository URL:** https://github.com/duckdb/duckdb
**Primary Language:** C++
**Description:** DuckDB is an analytical in-process SQL database management system

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .clang-format
- .clang-tidy
- .clangd
- .codecov.yml
- .editorconfig
- .gitattributes
- .github/
  - ISSUE_TEMPLATE/
  - actionlint-matcher.json
  - actions/
  - config/
  - helper_makefile/
  - patches/
  - regression/
  - workflows/
- .gitignore
- .sanitizer-leak-suppressions.txt
- .sanitizer-thread-suppressions.txt
- CITATION.cff
- CLAUDE.md
- CMakeLists.txt
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- Doxyfile
- DuckDBConfig.cmake.in
- DuckDBConfigVersion.cmake.in
- LICENSE
- Makefile
- README.md
- SECURITY.md
- benchmark/
  - CMakeLists.txt
  - README.md
  - appian_benchmarks/
  - benchmark_runner.cpp
  - cast/
  - clickbench/
  - csv/
  - group_descriptions.list
  - h2oai/
  - imdb/
  - imdb_plan_cost/
  - include/
  - ingestion/
  - interpreted_benchmark.cpp
  - large/
  - ldbc/
  - micro/
  - parquet/
  - pivot/
  - realnest/
  - taxi/
  - tpcds/
  - tpch/
  - tpch_plan_cost/
  - trainbenchmark/
  - types/
- data/
  - 19578.csv
  - attach_test/
  - csv/
  - geoparquet/
  - json/
  - parquet-testing/
  - secrets/
  - storage/
- examples/
  - embedded-c++-windows/
  - embedded-c++/
  - embedded-c/
  - python/
- extension/
  - CMakeLists.txt
  - ExtensionDistribution.md
  - README.md
  - autocomplete/
  - core_functions/
  - delta/
  - demo_capi/
  - extension_build_tools.cmake
  - extension_config.cmake
  - generated_extension_headers.hpp.in
  - generated_extension_loader.cpp.in
  - icu/
  - jemalloc/
  - json/
  - loader/
  - parquet/
  - tpcds/
  - tpch/
- logo/
  - DuckDB.ico
  - DuckDB_Logo-horizontal-dark-mode.png
  - DuckDB_Logo-horizontal-dark-mode.svg
  - DuckDB_Logo-horizontal.png
  - DuckDB_Logo-horizontal.svg
  - DuckDB_Logo-stacked-dark-mode.png
  - DuckDB_Logo-stacked-dark-mode.svg
  - DuckDB_Logo-stacked.png
  - DuckDB_Logo-stacked.svg
  - logo-small.txt
  - logo.txt
- scripts/
  - __init__.py
  - add_git_hooks.py
  - amalgamation.py
  - append_metadata.cmake
  - apply_extension_patches.py
  - asset-upload-gha.py
  - banned_symbols_check.py
  - cancel_workflows.py
  - ccache_workflow_summary.py
  - check-issue-for-code-formatting.py
  - check_coverage.py
  - ci/
  - clang-tidy-diff.py
  - cleanup_config_skip_tests.py
  - compute-extension-hash.sh
  - coverage_check.sh
  - create_local_extension_repo.py
  - create_patch.py
  - exported_symbols_check.py
  - extension-upload-repository.sh
  - extension-upload-single.sh
  - fix_loop_iterators.py
  - format.py
  - format_test_benchmark.py
  - generate_c_api.py
  - generate_csv_header.py
  - generate_enum_util.py
  - generate_enums.py
  - generate_extensions_function.py
  - generate_functions.py
  - generate_metric_enums.py
  - generate_plan_storage_version.py
  - generate_presigned_url.sh
  - generate_serialization.py
  - generate_settings.py
  - generate_storage_info.py
  - generate_storage_version.py
  - generate_tpcds_results.py
  - generate_tpcds_schema.py
  - get_test_list.py
  - github_cache_usage.py
  - list_vcpkg_registry_packages.py
  - merge_vcpkg_deps.py
  - metrics/
  - modify_distribution_matrix.py
  - null.txt
  - osx_import_codesign_certificate.sh
  - package_build.py
  - parser/
  - parser_test.py
  - plan_cost_runner.py
  - prepare_build_artifact.sh
  - python_helpers.py
  - regression/
  - regression_check.py
  - regression_test_extension_size.py
  - regression_test_python.py
  - regression_test_storage_size.py
  - rerun_workflows.py
  - run-clang-tidy.py
  - run-clangd-tidy.py
  - run_benchmark.py
  - run_extension_medata_tests.sh
  - run_tests_one_by_one.py
  - settings_scripts/
  - sync_out_of_tree_extensions.py
  - test_compile.py
  - test_config_compare.py
  - test_docker_images.sh
  - test_peg_parser.py
  - test_serialization_bwc.py
  - test_storage_compatibility.py
  - test_zero_initialize.py
  - try_timeout.py
  - typos.toml
  - upload-assets-to-staging.sh
  - verify_enum_integrity.py
  - windows_ci.py
- src/
  - CMakeLists.txt
  - README.md
  - catalog/
  - common/
  - execution/
  - function/
  - include/
  - logging/
  - main/
  - optimizer/
  - parallel/
  - parser/
  - planner/
  - storage/
  - transaction/
  - version.rc
- test/
  - CMakeLists.txt
  - README.md
  - api/
  - appender/
  - arrow/
  - bwc/
  - catalog/
  - common/
  - configs/
  - db-benchmark/
  - encryption/
  - executions.csv
  - extension/
  - fuzzer/
  - geoparquet/
  - helpers/
  - include/
  - issues/
  - ldbc/
  - load.sql
  - logging/
  - mbedtls/
  - memoryleak/
  - optimizer/
  - ossfuzz/
  - parallel_csv/
  - parquet/
  - persistence/
  - planner/
  - sakila/
  - schema.sql
  - secrets/
  - serialize/
  - smoke_tests.list
  - sql/
  - sqlite/
  - sqlserver/
  - storage/
  - unittest.cpp
- third_party/
  - .clang-tidy
  - .clangd
  - brotli/
  - catch/
  - concurrentqueue/
  - fast_float/
  - fastpforlib/
  - fmt/
  - fsst/
  - httplib/
  - hyperloglog/
  - imdb/
  - jaro_winkler/
  - lz4/
  - mbedtls/
  - miniz/
  - parquet/
  - pcg/
  - pdqsort/
  - re2/
  - ska_sort/
  - skiplist/
  - snappy/
  - snowball/
  - tdigest/
  - thrift/
  - utf8proc/
  - vergesort/
  - yyjson/
  - zstd/
- tools/
  - CMakeLists.txt
  - juliapkg/
  - shell/
  - swift/
  - utils/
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
# Contributing

## Code of Conduct

This project and everyone participating in it is governed by a [Code of Conduct](CODE_OF_CONDUCT.md). By participating, you are expected to uphold this code. Please report unacceptable behavior to [quack@duckdb.org](mailto:quack@duckdb.org).

## **Did you find a bug?**

* **Ensure the bug was not already reported** by searching on GitHub under [Issues](https://github.com/duckdb/duckdb/issues).
* If you're unable to find an open issue addressing the problem, [open a new one](https://github.com/duckdb/duckdb/issues/new/choose). Be sure to include a **title and clear description**, as much relevant information as possible, and a **code sample** or an **executable test case** demonstrating the expected behavior that is not occurring.

## **Did you write a patch that fixes a bug?**

* Great!
* If possible, add a unit test case to make sure the issue does not occur again.
* Make sure you run the code formatter (`make format-fix`).
* Open a new GitHub pull request with the patch.
* Ensure the PR description clearly describes the problem and solution. Include the relevant issue number if applicable.

## Outside Contributors

* Discuss your intended changes with the core team on Github
* Announce that you are working or want to work on a specific issue
* Avoid large pull requests - they are much less likely to be merged as they are incredibly hard to review

## Pull Requests

* Do not commit/push directly to the main branch. Instead, create a fork and file a pull request.
* When maintaining a branch, merge frequently with the main.
* When maintaining a branch, submit pull requests to the main frequently.
* If you are working on a bigger issue try to split it up into several smaller issues.
* Please do not open "Draft" pull requests and ensure that you run CI on your fork + branch first before opening a PR (see CI section below). GH actions is free for public forks of open source projects.
* We reserve full and final discretion over whether or not we will merge a pull request. Adhering to these guidelines is not a complete guarantee that your pull request will be merged.

## CI for pull requests

* Pull requests will need to pass all continuous integration checks before merging.
* When all checks look good on your local CI, you can open a PR to run the CI on the main DuckDB repo. Submitting changes to an open pull request will move it to 'Draft' state. In that case you can mark it as "Ready for Review" once you've applied all fixes and it passes in your fork to run the public CI again ('ready for review', via the Web UI button on the bottom right).
* Note that occasionally CI failures may be unrelated. You should check whether it's related to your changes (because if it is, that means your changes are breaking something). Otherwise, you should 1) remember to merge with main frequently and run make format-fix (sometimes you need to run generate-files) 2) check if other PR CI's are failing on the same tests (that's usually a giveaway that it's a temporary problem with the CI) and generally 3) investigate that there is no overlap between your changes and the breaking CI.

## Nightly CI

* Packages creation and long running tests will be performed during a nightly run
* On your fork you can trigger long running tests (NightlyTests.yml) for any branch following information from https://docs.github.com/en/actions/using-workflows/manually-running-a-workflow#running-a-workflow

## Building

* To build the project, run `make`.
* To build the project for debugging, run `make debug`.
* For parallel builds, you can use the [Ninja](https://ninja-build.org/) build system: `GEN=ninja make`.
  * The default number of parallel processes can lock up the system depending on the CPU-to-memory ratio. If this happens, restrict the maximum number of build processes: `CMAKE_BUILD_PARALLEL_LEVEL=4 GEN=ninja make`.
  * Without using Ninja, build times can still be reduced by setting `CMAKE_BUILD_PARALLEL_LEVEL=$(nproc)`.
* To speed up rebuilds, install [ccache](https://ccache.dev/). The build system will automatically detect and use it if available.

## Testing

* Unit tests can be written either using the sqllogictest framework (`.test` files) or in C++ directly. We **strongly** prefer tests to be written using the sqllogictest framework. Only write tests in C++ if you absolutely need to (e.g. when testing concurrent connections or other exotic behavior).
* Documentation for the testing framework can be found [here](https://duckdb.org/dev/testing).
* Write many tests.
* Test with different types, especially numerics, strings and complex nested types.
* Try to test unexpected/incorrect usage as well, instead of only the happy path.
* `make unit` runs the **fast** unit tests (~one minute), `make allunit` runs **all** unit tests (~one hour).
* Make sure **all** unit tests pass before sending a PR.
* Slower tests should be added to the **all** unit tests. You can do this by naming the test file `.test_slow` in the sqllogictests, or by adding `[.]` after the test group in the C++ tests.
* Look at the code coverage report of your branch and attempt to cover all code paths in the fast unit tests. Attempt to trigger exceptions as well. It is acceptable to have some exceptions not triggered (e.g. out of memory exceptions or type switch exceptions), but large branches of code should always be either covered or removed.
* DuckDB uses GitHub Actions as its continuous integration (CI) tool. You also have the option to run GitHub Actions on your forked repository. For detailed instructions, you can refer to the [GitHub documentation](https://docs.github.com/en/repositories/managing-your-repositorys-settings-and-features/enabling-features-for-your-repository/managing-github-actions-settings-for-a-repository). Before running GitHub Actions, please ensure that you have all the Git tags from the duckdb/duckdb repository. To accomplish this, execute the following commands `git fetch <your-duckdb/duckdb-repo-remote-name> --tags` and then 
`git push --tags` These commands will fetch all the git tags from the duckdb/duckdb repository and push them to your forked repository. This ensures that you have all the necessary tags available for your GitHub Actions workflow. 

## Formatting

* Use tabs for indentation, spaces for alignment.
* Lines should not exceed 120 columns.
* To make sure the formatting is consistent, please use version 11.0.1, installable through `python3 -m pip install clang-format==11.0.1` or `pipx install clang-format==11.0.1`.
* `clang_format` and `black` enforce these rules automatically, use `make format-fix` to run the formatter.
* The project also comes with an [`.editorconfig` file](https://editorconfig.org/) that corresponds to these rules.

## C++ Guidelines

* Do not use `malloc`, prefer the use of smart pointers. Keywords `new` and `delete` are a code smell.
* Strongly prefer the use of `unique_ptr` over `shared_ptr`, only use `shared_ptr` if you **absolutely** have to.
* Use `const` whenever possible.
* Do **not** import namespaces (e.g. `using std`).
* All functions in source files in the core (`src` directory) should be part of the `duckdb` namespace.
* When overriding a virtual method, avoid repeating virtual and always use `override` or `final`.
* Use `[u]int(8|16|32|64)_t` instead of `int`, `long`, `uint` etc. Use `idx_t` instead of `size_t` for offsets/indices/counts of any kind.
* Prefer using references over pointers as arguments.
* Use `const` references for arguments of non-trivial objects (e.g. `std::vector`, ...).
* Use C++11 for loops when possible: `for (const auto& item : items) {...}`
* Use braces for indenting `if` statements and loops. Avoid single-line if statements and loops, especially nested ones.
* **Class Layout:** Start out with a `public` block containing the constructor and public variables, followed by a `public` block containing public methods of the class. After that follow any private functions and private variables. For example:
    ```cpp
    class MyClass {
    public:
    	MyClass();

    	int my_public_variable;

    public:
    	void MyFunction();

    private:
    	void MyPrivateFunction();

    private:
    	int my_private_variable;
    };
    ```
* Avoid [unnamed magic numbers](https://en.wikipedia.org/wiki/Magic_number_(programming)). Instead, use named variables that are stored in a `constexpr`.
* [Return early](https://medium.com/swlh/return-early-pattern-3d18a41bba8). Avoid deep nested branches.
* Do not include commented out code blocks in pull requests.

## Error Handling

* Use exceptions **only** when an error is encountered that terminates a query (e.g. parser error, table not found). Exceptions should only be used for **exceptional** situations. For regular errors that do not break the execution flow (e.g. errors you **expect** might occur) use a return value instead.
* Try to add test cases that trigger exceptions. If an exception cannot be easily triggered using a test case then it should probably be an assertion. This is not always true (e.g. out of memory errors are exceptions, but are very hard to trigger).
* Use `D_ASSERT` to assert. Use **assert** only when failing the assert means a programmer error. Assert should never be triggered by user input. Avoid code like `D_ASSERT(a > b + 3);` without comments or context.
* Assert liberally, but make it clear with comments next to the assert what went wrong when the assert is triggered.

## Naming Conventions

* Choose descriptive names. Avoid single-letter variable names.
* Files: lowercase separated by underscores, e.g., abstract_operator.cpp
* Types (classes, structs, enums, typedefs, using): CamelCase starting with uppercase letter, e.g., BaseColumn
* Variables: lowercase separated by underscores, e.g., chunk_size
* Functions: CamelCase starting with uppercase letter, e.g., GetChunk
* Avoid `i`, `j`, etc. in **nested** loops. Prefer to use e.g. **column_idx**, **check_idx**. In a **non-nested** loop it is permissible to use **i** as iterator index.
* These rules are partially enforced by `clang-tidy`.

## Generative AI Policy

Please do not submit pull requests generated by AI (LLMs).
Reviewing such PRs puts a considerable burden on the maintainers.

```

### Source: `README.md`
```markdown
<div align="center">
  <picture>
    <source media="(prefers-color-scheme: light)" srcset="logo/DuckDB_Logo-horizontal.svg">
    <source media="(prefers-color-scheme: dark)" srcset="logo/DuckDB_Logo-horizontal-dark-mode.svg">
    <img alt="DuckDB logo" src="logo/DuckDB_Logo-horizontal.svg" height="100">
  </picture>
</div>
<br>

<p align="center">
  <a href="https://github.com/duckdb/duckdb/actions"><img src="https://github.com/duckdb/duckdb/actions/workflows/Main.yml/badge.svg?branch=main" alt="Github Actions Badge"></a>
  <a href="https://discord.gg/tcvwpjfnZx"><img src="https://shields.io/discord/909674491309850675" alt="discord" /></a>
  <a href="https://github.com/duckdb/duckdb/releases/"><img src="https://img.shields.io/github/v/release/duckdb/duckdb?color=brightgreen&display_name=tag&logo=duckdb&logoColor=white" alt="Latest Release"></a>
</p>

## DuckDB

DuckDB is a high-performance analytical database system. It is designed to be fast, reliable, portable, and easy to use. DuckDB provides a rich SQL dialect with support far beyond basic SQL. DuckDB supports arbitrary and nested correlated subqueries, window functions, collations, complex types (arrays, structs, maps), and [several extensions designed to make SQL easier to use](https://duckdb.org/docs/current/sql/dialect/friendly_sql.html).

DuckDB is available as a [standalone CLI application](https://duckdb.org/docs/current/clients/cli/overview) and has clients for [Python](https://duckdb.org/docs/current/clients/python/overview), [R](https://duckdb.org/docs/current/clients/r), [Java](https://duckdb.org/docs/current/clients/java), [Wasm](https://duckdb.org/docs/current/clients/wasm/overview), etc., with deep integrations with packages such as [pandas](https://duckdb.org/docs/guides/python/sql_on_pandas) and [dplyr](https://duckdb.org/docs/current/clients/r#duckplyr-dplyr-api).

For more information on using DuckDB, please refer to the [DuckDB documentation](https://duckdb.org/docs/current/).

## Installation

If you want to install DuckDB, please see [our installation page](https://duckdb.org/docs/installation/) for instructions.

## Data Import

For CSV files and Parquet files, data import is as simple as referencing the file in the FROM clause:

```sql
SELECT * FROM 'myfile.csv';
SELECT * FROM 'myfile.parquet';
```

Refer to our [Data Import](https://duckdb.org/docs/current/data/overview) section for more information.

## SQL Reference

The documentation contains a [SQL introduction and reference](https://duckdb.org/docs/current/sql/introduction).

## Development

For development, DuckDB requires [CMake](https://cmake.org), Python 3 and a `C++17` compliant compiler. In the root directory, run `make` to compile the sources. For development, use `make debug` to build a non-optimized debug version. You should run `make unit` and `make allunit` to verify that your version works properly after making changes. To test performance, you can run `BUILD_BENCHMARK=1 BUILD_TPCH=1 make` and then perform several standard benchmarks from the root directory by executing `./build/release/benchmark/benchmark_runner`. The details of benchmarks are in our [Benchmark Guide](benchmark/README.md).

Please also refer to our [Build Guide](https://duckdb.org/docs/current/dev/building/overview) and [Contribution Guide](CONTRIBUTING.md).

## Support

See the [Support Options](https://duckdblabs.com/support/) page and the dedicated [`endoflife.date`](https://endoflife.date/duckdb) page.

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
