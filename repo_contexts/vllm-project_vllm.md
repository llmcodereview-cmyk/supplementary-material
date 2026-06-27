# Technical System Context: vllm-project/vllm

**Repository URL:** https://github.com/vllm-project/vllm
**Primary Language:** Python
**Description:** A high-throughput and memory-efficient inference and serving engine for LLMs

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .buildkite/
  - .pipeline_gen_v2
  - check-wheel-size.py
  - ci_config.yaml
  - ci_config_intel.yaml
  - hardware_tests/
  - image_build/
  - intel_jobs/
  - lm-eval-harness/
  - performance-benchmarks/
  - release-pipeline.yaml
  - scripts/
  - test-amd.yaml
  - test-pipeline.yaml
  - test_areas/
- .clang-format
- .coveragerc
- .dockerignore
- .gemini/
  - config.yaml
- .git-blame-ignore-revs
- .github/
  - CODEOWNERS
  - FUNDING.yml
  - ISSUE_TEMPLATE/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - mergify.yml
  - scale-config.yml
  - workflows/
- .gitignore
- .markdownlint.yaml
- .pre-commit-config.yaml
- .readthedocs.yaml
- .shellcheckrc
- .yapfignore
- AGENTS.md
- CLAUDE.md
- CMakeLists.txt
- CODE_OF_CONDUCT.md
- CONTRIBUTING.md
- DCO
- LICENSE
- MANIFEST.in
- README.md
- RELEASE.md
- SECURITY.md
- benchmarks/
  - README.md
  - __init__.py
  - attention_benchmarks/
  - auto_tune/
  - backend_request_func.py
  - benchmark_batch_invariance.py
  - benchmark_block_pool.py
  - benchmark_hash.py
  - benchmark_latency.py
  - benchmark_long_document_qa_throughput.py
  - benchmark_ngram_proposer.py
  - benchmark_prefix_block_hash.py
  - benchmark_prefix_caching.py
  - benchmark_prioritization.py
  - benchmark_serving.py
  - benchmark_serving_structured_output.py
  - benchmark_throughput.py
  - benchmark_topk_topp.py
  - benchmark_utils.py
  - cutlass_benchmarks/
  - disagg_benchmarks/
  - fused_kernels/
  - kernels/
  - multi_turn/
  - overheads/
  - run_structured_output_benchmark.sh
  - sonnet.txt
  - structured_schemas/
- cmake/
  - cpu_extension.cmake
  - external_projects/
  - hipify.py
  - utils.cmake
- codecov.yml
- csrc/
  - activation_kernels.cu
  - async_util.cuh
  - attention/
  - cache.h
  - cache_kernels.cu
  - cache_kernels_fused.cu
  - concat_mla_q.cuh
  - core/
  - cpu/
  - cub_helpers.h
  - cuda_compat.h
  - cuda_utils.h
  - cuda_utils_kernels.cu
  - cuda_vec_utils.cuh
  - cuda_view.cu
  - cumem_allocator.cpp
  - cumem_allocator_compat.h
  - custom_all_reduce.cu
  - custom_all_reduce.cuh
  - custom_all_reduce_test.cu
  - custom_quickreduce.cu
  - cutlass_extensions/
  - dispatch_utils.h
  - dsv3_fused_a_gemm.cu
  - fused_deepseek_v4_qnorm_rope_kv_insert_kernel.cu
  - fused_qknorm_rope_kernel.cu
  - launch_bounds_utils.h
  - layernorm_kernels.cu
  - layernorm_quant_kernels.cu
  - libtorch_stable/
  - mamba/
  - minimax_reduce_rms_kernel.cu
  - minimax_reduce_rms_kernel.h
  - moe/
  - nvfp4_kv_cache_kernels.cu
  - ops.h
  - persistent_topk.cuh
  - pos_encoding_kernels.cu
  - quantization/
  - quickreduce/
  - rocm/
  - sampler.cu
  - topk.cu
  - torch_bindings.cpp
  - type_convert.cuh
- docker/
  - Dockerfile
  - Dockerfile.cpu
  - Dockerfile.nightly_torch
  - Dockerfile.ppc64le
  - Dockerfile.rocm
  - Dockerfile.rocm_base
  - Dockerfile.s390x
  - Dockerfile.tpu
  - Dockerfile.xpu
  - docker-bake.hcl
  - versions.json
- docs/
  - .nav.yml
  - README.md
  - api/
  - assets/
  - benchmarking/
  - cli/
  - community/
  - configuration/
  - contributing/
  - deployment/
  - design/
  - examples/
  - features/
  - getting_started/
  - governance/
  - maybe_skip_pr_build.sh
  - mkdocs/
  - models/
  - serving/
  - training/
  - usage/
- examples/
  - basic/
  - features/
  - generate/
  - observability/
  - offline_inference/
  - online_serving/
  - others/
  - pooling/
  - reasoning/
  - rl/
  - speech_to_text/
  - template_alpaca.jinja
  - template_baichuan.jinja
  - template_chatglm.jinja
  - template_chatglm2.jinja
  - template_chatml.jinja
  - template_falcon.jinja
  - template_falcon_180b.jinja
  - template_inkbot.jinja
  - template_teleflm.jinja
  - tool_calling/
  - tool_chat_template_deepseekr1.jinja
  - tool_chat_template_deepseekv3.jinja
  - tool_chat_template_deepseekv31.jinja
  - tool_chat_template_functiongemma.jinja
  - tool_chat_template_gemma3_pythonic.jinja
  - tool_chat_template_gemma4.jinja
  - tool_chat_template_glm4.jinja
  - tool_chat_template_granite.jinja
  - tool_chat_template_granite_20b_fc.jinja
  - tool_chat_template_hermes.jinja
  - tool_chat_template_hunyuan_a13b.jinja
  - tool_chat_template_internlm2_tool.jinja
  - tool_chat_template_llama3.1_json.jinja
  - tool_chat_template_llama3.2_json.jinja
  - tool_chat_template_llama3.2_pythonic.jinja
  - tool_chat_template_llama4_json.jinja
  - tool_chat_template_llama4_pythonic.jinja
  - tool_chat_template_minimax_m1.jinja
  - tool_chat_template_mistral.jinja
  - tool_chat_template_mistral3.jinja
  - tool_chat_template_mistral_parallel.jinja
  - tool_chat_template_phi4_mini.jinja
  - tool_chat_template_qwen3coder.jinja
  - tool_chat_template_toolace.jinja
  - tool_chat_template_xlam_llama.jinja
  - tool_chat_template_xlam_qwen.jinja
- mkdocs.yaml
- pyproject.toml
- requirements/
  - build/
  - common.txt
  - cpu.txt
  - cuda.txt
  - dev.txt
  - docs.txt
  - kv_connectors.txt
  - kv_connectors_rocm.txt
  - lint.txt
  - rocm.txt
  - test/
  - tpu.txt
  - xpu.txt
- scripts/
  - autotune_helion_kernels.py
- setup.py
- tests/
  - __init__.py
  - basic_correctness/
  - benchmarks/
  - ci_envs.py
  - compile/
  - config/
  - conftest.py
  - cuda/
  - detokenizer/
  - distributed/
  - engine/
  - entrypoints/
  - evals/
  - ir/
  - kernels/
  - lora/
  - model_executor/
  - models/
  - multimodal/
  - plugins/
  - plugins_tests/
  - prompts/
  - quantization/
  - reasoning/
  - renderers/
  - rocm/
  - samplers/
  - standalone_tests/
  - system_messages/
  - test_access_log_filter.py
  - test_attention_backend_registry.py
  - test_config.py
  - test_embedded_commit.py
  - test_envs.py
  - test_fxgraphcache_pickle_patch.py
  - test_inputs.py
  - test_logger.py
  - test_logprobs.py
  - test_outputs.py
  - test_pooling_params.py
  - test_ray_env.py
  - test_ray_env_utils.py
  - test_regression.py
  - test_scalartype.py
  - test_seed_behavior.py
  - test_sequence.py
  - test_triton_utils.py
  - test_version.py
  - test_vllm_port.py
  - test_zen_cpu_platform_detection.py
  - tokenizers_/
  - tool_parsers/
  - tool_use/
  - tools/
  - tracing/
  - transformers_utils/
  - utils.py
  - utils_/
  - v1/
  - vllm_test_utils/
  - weight_loading/
- tools/
  - check_repo.sh
  - ep_kernels/
  - flashinfer-build.sh
  - generate_cmake_presets.py
  - generate_versions_json.py
  - install_deepgemm.sh
  - install_gdrcopy.sh
  - install_nixl_from_source_ubuntu.py
  - install_torchcodec_rocm.sh
  - pre_commit/
  - profiler/
  - report_build_time_ninja.py
  - vllm-rocm/
  - vllm-tpu/
- use_existing_torch.py
- vllm/
  - __init__.py
  - _aiter_ops.py
  - _custom_ops.py
  - _oink_ops.py
  - _xpu_ops.py
  - assets/
  - beam_search.py
  - benchmarks/
  - collect_env.py
  - compilation/
  - config/
  - connections.py
  - device_allocator/
  - distributed/
  - engine/
  - entrypoints/
  - env_override.py
  - envs.py
  - exceptions.py
  - forward_context.py
  - inputs/
  - ir/
  - kernels/
  - logger.py
  - logging_utils/
  - logits_process.py
  - logprobs.py
  - lora/
  - model_executor/
  - model_inspection.py
  - multimodal/
  - outputs.py
  - parser/
  - platforms/
  - plugins/
  - pooling_params.py
  - profiler/
  - py.typed
  - ray/
  - reasoning/
  - renderers/
  - sampling_params.py
  - scalar_type.py
  - scripts.py
  - sequence.py
  - tasks.py
  - third_party/
  - tokenizers/
  - tool_parsers/
  - tracing/
  - transformers_utils/
  - triton_utils/
  - usage/
  - utils/
  - v1/
  - version.py
  - vllm_flash_attn/
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `pyproject.toml`
```toml
[build-system]
# Should be mirrored in requirements/build/cuda.txt
requires = [
    "cmake>=3.26.1",
    "ninja",
    "packaging>=24.2",
    "setuptools>=77.0.3,<81.0.0",
    "setuptools-scm>=8.0",
    "torch == 2.11.0",
    "wheel",
    "jinja2",
]
build-backend = "setuptools.build_meta"

[project]
name = "vllm"
authors = [{name = "vLLM Team"}]
license = "Apache-2.0"
license-files = ["LICENSE"]
readme = "README.md"
description = "A high-throughput and memory-efficient inference and serving engine for LLMs"
classifiers = [
    "Programming Language :: Python :: 3.10",
    "Programming Language :: Python :: 3.11",
    "Programming Language :: Python :: 3.12",
    "Programming Language :: Python :: 3.13",
    "Programming Language :: Python :: 3.14",
    "Intended Audience :: Developers",
    "Intended Audience :: Information Technology",
    "Intended Audience :: Science/Research",
    "Topic :: Scientific/Engineering :: Artificial Intelligence",
    "Topic :: Scientific/Engineering :: Information Analysis",
]
requires-python = ">=3.10,<3.15"
dynamic = [ "version", "dependencies", "optional-dependencies"]

[project.urls]
Homepage="https://github.com/vllm-project/vllm"
Documentation="https://docs.vllm.ai/en/latest/"
Slack="https://slack.vllm.ai/"

[project.scripts]
vllm = "vllm.entrypoints.cli.main:main"

[project.entry-points."vllm.general_plugins"]
lora_filesystem_resolver = "vllm.plugins.lora_resolvers.filesystem_resolver:register_filesystem_resolver"
lora_hf_hub_resolver = "vllm.plugins.lora_resolvers.hf_hub_resolver:register_hf_hub_resolver"

[tool.setuptools_scm]
# no extra settings needed, presence enables setuptools-scm

[tool.setuptools.packages.find]
where = ["."]
include = ["vllm*"]

[tool.ruff.lint.per-file-ignores]
"vllm/third_party/**" = ["ALL"]
"vllm/version.py" = ["F401"]
"vllm/_version.py" = ["ALL"]

[tool.ruff.lint]
select = [
    # pycodestyle
    "E",
    # Pyflakes
    "F",
    # pyupgrade
    "UP",
    # flake8-bugbear
    "B",
    # flake8-implicit-str-concat
    "ISC",
    # flake8-simplify
    "SIM",
    # isort
    "I",
    # flake8-logging-format
    "G",
]
ignore = [
    # star imports
    "F405", "F403",
    # lambda expression assignment
    "E731",
    # zip without `strict=`
    "B905",
    # Loop control variable not used within loop body
    "B007",
    # f-string format
    "UP032",
]

[tool.ruff.format]
docstring-code-format = true

[tool.mypy]
plugins = ['pydantic.mypy']
ignore_missing_imports = true
check_untyped_defs = true
follow_imports = "silent"

[tool.pytest.ini_options]
markers = [
    "slow_test",
    "skip_global_cleanup",
    "core_model: enable this model test in each PR instead of only nightly",
    "hybrid_model: models that contain mamba layers (including pure SSM and hybrid architectures)",
    "cpu_model: enable this model test in CPU tests",
    "cpu_test: mark test as CPU-only test",
    "split: run this test as part of a split",
    "distributed: run this test only in distributed GPU tests",
    "optional: optional tests that are automatically skipped, include --optional to run them",
]

[tool.ty.src]
respect-ignore-files = true

[tool.ty.environment]
python = "./.venv"

[tool.typos.files]
# these files may be written in non english words
extend-exclude = ["tests/models/fixtures/*", "tests/prompts/*", "tests/tokenizers_/*",
    "benchmarks/sonnet.txt", "tests/lora/data/*", "build/*",
    "examples/pooling/token_embed/*", "tests/models/language/pooling/*",
    "vllm/third_party/*", "vllm/entrypoints/serve/instrumentator/static/*", "tests/entrypoints/openai/speech_to_text/test_transcription_validation.py",
    "docs/governance/process.md", "docs/assets/contributing/vllm_bench_serve_timeline.html", 
    "tests/v1/engine/test_fast_incdec_prefix_err.py", ".git/*"]
ignore-hidden = false

[tool.typos.default]
extend-ignore-identifiers-re = [".*[Uu][Ee][0-9][Mm][0-9].*"]

[tool.typos.default.extend-identifiers]
bbc5b7ede = "bbc5b7ede"
NOOPs = "NOOPs"
nin_shortcut = "nin_shortcut"
cudaDevAttrMaxSharedMemoryPerBlockOptin = "cudaDevAttrMaxSharedMemoryPerBlockOptin"

depthwise_seperable_out_channel = "depthwise_seperable_out_channel"
pard_token = "pard_token"
ptd_token_id = "ptd_token_id"
ser_de = "ser_de"
shared_memory_per_block_optin = "shared_memory_per_block_optin"
FoPE = "FoPE"
k_ot = "k_ot"
view_seperator = "view_seperator"
inverse_std_variences = "inverse_std_variences"

[tool.typos.default.extend-words]
iy = "iy"
indx = "indx"
# intel cpu features
tme = "tme"
dout = "dout"
Pn = "Pn"
arange = "arange"
thw = "thw"
subtile = "subtile"
HSA = "HSA"
setp = "setp"
CPY = "CPY"
thr = "thr"
Thr = "Thr"
PARD = "PARD"
pard = "pard"
AKS = "AKS"
ba = "ba"
fo = "fo"
nd = "nd"
eles = "eles"
datas = "datas"
ser = "ser"
ure = "ure"
VALU = "VALU"
# Walsh-Hadamard Transform
wht = "wht"
WHT = "WHT"

[tool.uv]
no-build-isolation-package = ["torch"]

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
# Contributing to vLLM

You may find information about contributing to vLLM on [docs.vllm.ai](https://docs.vllm.ai/en/latest/contributing).

```

### Source: `README.md`
```markdown
<!-- markdownlint-disable MD001 MD041 -->
<p align="center">
  <picture>
    <source media="(prefers-color-scheme: dark)" srcset="https://raw.githubusercontent.com/vllm-project/vllm/main/docs/assets/logos/vllm-logo-text-dark.png">
    <img alt="vLLM" src="https://raw.githubusercontent.com/vllm-project/vllm/main/docs/assets/logos/vllm-logo-text-light.png" width=55%>
  </picture>
</p>

<h3 align="center">
Easy, fast, and cheap LLM serving for everyone
</h3>

<p align="center">
| <a href="https://docs.vllm.ai"><b>Documentation</b></a> | <a href="https://blog.vllm.ai/"><b>Blog</b></a> | <a href="https://arxiv.org/abs/2309.06180"><b>Paper</b></a> | <a href="https://x.com/vllm_project"><b>Twitter/X</b></a> | <a href="https://discuss.vllm.ai"><b>User Forum</b></a> | <a href="https://slack.vllm.ai"><b>Developer Slack</b></a> |
</p>

🔥 We have built a vLLM website to help you get started with vLLM. Please visit [vllm.ai](https://vllm.ai) to learn more.
For events, please visit [vllm.ai/events](https://vllm.ai/events) to join us.

---

## About

vLLM is a fast and easy-to-use library for LLM inference and serving.

Originally developed in the [Sky Computing Lab](https://sky.cs.berkeley.edu) at UC Berkeley, vLLM has grown into one of the most active open-source AI projects built and maintained by a diverse community of many dozens of academic institutions and companies from over 2000 contributors.

vLLM is fast with:

- State-of-the-art serving throughput
- Efficient management of attention key and value memory with [**PagedAttention**](https://blog.vllm.ai/2023/06/20/vllm.html)
- Continuous batching of incoming requests, chunked prefill, prefix caching
- Fast and flexible model execution with piecewise and full CUDA/HIP graphs
- Quantization: FP8, MXFP8/MXFP4, NVFP4, INT8, INT4, GPTQ/AWQ, GGUF, compressed-tensors, ModelOpt, TorchAO, and [more](https://docs.vllm.ai/en/latest/features/quantization/index.html)
- Optimized attention kernels including FlashAttention, FlashInfer, TRTLLM-GEN, FlashMLA, and Triton
- Optimized GEMM/MoE kernels for various precisions using CUTLASS, TRTLLM-GEN, CuTeDSL
- Speculative decoding including n-gram, suffix, EAGLE, DFlash
- Automatic kernel generation and graph-level transformations using torch.compile
- Disaggregated prefill, decode, and encode

vLLM is flexible and easy to use with:

- Seamless integration with popular Hugging Face models
- High-throughput serving with various decoding algorithms, including *parallel sampling*, *beam search*, and more
- Tensor, pipeline, data, expert, and context parallelism for distributed inference
- Streaming outputs
- Generation of structured outputs using xgrammar or guidance
- Tool calling and reasoning parsers
- OpenAI-compatible API server, plus Anthropic Messages API and gRPC support
- Efficient multi-LoRA support for dense and MoE layers
- Support for NVIDIA GPUs, AMD GPUs, and x86/ARM/PowerPC CPUs. Additionally, diverse hardware plugins such as Google TPUs, Intel Gaudi, IBM Spyre, Huawei Ascend, Rebellions NPU, Apple Silicon, MetaX GPU, and more.

vLLM seamlessly supports 200+ model architectures on Hugging Face, including:

- Decoder-only LLMs (e.g., Llama, Qwen, Gemma)
- Mixture-of-Expert LLMs (e.g., Mixtral, DeepSeek-V3, Qwen-MoE, GPT-OSS)
- Hybrid attention and state-space models (e.g., Mamba, Qwen3.5)
- Multi-modal models (e.g., LLaVA, Qwen-VL, Pixtral)
- Embedding and retrieval models (e.g., E5-Mistral, GTE, ColBERT)
- Reward and classification models (e.g., Qwen-Math)

Find the full list of supported models [here](https://docs.vllm.ai/en/latest/models/supported_models.html).

## Getting Started

Install vLLM with [`uv`](https://docs.astral.sh/uv/) (recommended) or `pip`:

```bash
uv pip install vllm
```

Or [build from source](https://docs.vllm.ai/en/latest/getting_started/installation/gpu/index.html#build-wheel-from-source) for development.

Visit our [documentation](https://docs.vllm.ai/en/latest/) to learn more.

- [Installation](https://docs.vllm.ai/en/latest/getting_started/installation.html)
- [Quickstart](https://docs.vllm.ai/en/latest/getting_started/quickstart.html)
- [List of Supported Models](https://docs.vllm.ai/en/latest/models/supported_models.html)

## Contributing

We welcome and value any contributions and collaborations.
Please check out [Contributing to vLLM](https://docs.vllm.ai/en/latest/contributing/index.html) for how to get involved.

## Citation

If you use vLLM for your research, please cite our [paper](https://arxiv.org/abs/2309.06180):

```bibtex
@inproceedings{kwon2023efficient,
  title={Efficient Memory Management for Large Language Model Serving with PagedAttention},
  author={Woosuk Kwon and Zhuohan Li and Siyuan Zhuang and Ying Sheng and Lianmin Zheng and Cody Hao Yu and Joseph E. Gonzalez and Hao Zhang and Ion Stoica},
  booktitle={Proceedings of the ACM SIGOPS 29th Symposium on Operating Systems Principles},
  year={2023}
}
```

## Contact Us

<!-- --8<-- [start:contact-us] -->
- For technical questions and feature requests, please use GitHub [Issues](https://github.com/vllm-project/vllm/issues)
- For discussing with fellow users, please use the [vLLM Forum](https://discuss.vllm.ai)
- For coordinating contributions and development, please use [Slack](https://slack.vllm.ai)
- For security disclosures, please use GitHub's [Security Advisories](https://github.com/vllm-project/vllm/security/advisories) feature
- For collaborations and partnerships, please contact us at [collaboration@vllm.ai](mailto:collaboration@vllm.ai)
<!-- --8<-- [end:contact-us] -->

## Media Kit

- If you wish to use vLLM's logo, please refer to [our media kit repo](https://github.com/vllm-project/media-kit)

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
