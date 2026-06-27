# Technical System Context: keras-team/keras

**Repository URL:** https://github.com/keras-team/keras
**Primary Language:** Python
**Description:** Deep Learning for humans

---

## 1. Project Map (Directory Structure)
*The following is the high-level directory structure of the project (depth 2). Use this to understand how modules and packages are organized within the codebase.*

```text
- .devcontainer/
  - README.md
  - devcontainer.json
  - setup.sh
- .gemini/
  - config.yaml
  - styleguide.md
- .github/
  - PULL_REQUEST_TEMPLATE.md
  - dependabot.yml
  - workflows/
- .gitignore
- .pre-commit-config.yaml
- CONTRIBUTING.md
- LICENSE
- README.md
- SECURITY.md
- api_gen.py
- benchmarks/
  - __init__.py
  - layer_benchmark/
  - model_benchmark/
  - torch_ctl_benchmark/
- codecov.yml
- conftest.py
- examples/
  - demo_custom_jax_workflow.py
  - demo_custom_layer_backend_agnostic.py
  - demo_custom_tf_workflow.py
  - demo_custom_torch_workflow.py
  - demo_functional.py
  - demo_jax_distributed.py
  - demo_mnist_convnet.py
  - demo_subclass.py
  - demo_torch_multi_gpu.py
- guides/
  - custom_train_step_in_jax.py
  - custom_train_step_in_tensorflow.py
  - custom_train_step_in_torch.py
  - distributed_training_with_jax.py
  - distributed_training_with_tensorflow.py
  - distributed_training_with_torch.py
  - functional_api.py
  - making_new_layers_and_models_via_subclassing.py
  - sequential_model.py
  - training_with_built_in_methods.py
  - transfer_learning.py
  - understanding_masking_and_padding.py
  - writing_a_custom_training_loop_in_jax.py
  - writing_a_custom_training_loop_in_tensorflow.py
  - writing_a_custom_training_loop_in_torch.py
  - writing_your_own_callbacks.py
- integration_tests/
  - basic_full_flow.py
  - dataset_tests/
  - import_test.py
  - jax_custom_fit_test.py
  - model_visualization_test.py
  - numerical_test.py
  - pytorch_export_test.py
  - tf_custom_fit_test.py
  - tf_distribute_training_test.py
  - torch_custom_fit_test.py
  - torch_workflow_test.py
- keras/
  - __init__.py
  - api/
  - src/
- pip_build.py
- pyproject.toml
- requirements-common.txt
- requirements-jax-cuda.txt
- requirements-jax-tpu.txt
- requirements-tensorflow-cuda.txt
- requirements-tensorflow-tpu.txt
- requirements-torch-cuda.txt
- requirements.txt
- shell/
  - api_gen.sh
  - format.sh
```

---

## 2. Core Dependencies & Tech Stack
*The dependency manifests below reveal the actual libraries, frameworks, and tools this project relies on.*


### File: `requirements.txt`
```txt
# Tensorflow.
# Note: when the version of Tensorflow is changed, the version tf_keras must be
# changed in .github/workflows/actions.yml (pip install --no-deps tf_keras).
tensorflow-cpu;sys_platform != 'darwin'
tensorflow;sys_platform == 'darwin'
ai-edge-litert

# Torch.
--extra-index-url https://download.pytorch.org/whl/cpu
torch
torch-xla;sys_platform != 'darwin'

# Jax.
# Pinned to 0.8.0 on CPU for CI compatibility with older backends.
# Note that we test against the latest JAX on GPU.
jax[cpu]
flax

# OpenVino
openvino

# Common deps.
-r requirements-common.txt

```


---

## 3. Architecture & Design Rules
*The following sections contain official documentation regarding architecture, design decisions, and contribution guidelines. Use this to ensure PRs align with project standards.*


### Source: `CONTRIBUTING.md`
```markdown
Keras 3 is a high-velocity open-source project. We welcome contributions!

Contributions can be made in a variety of ways, including coding, enriching documentation, refining docstrings, and providing code examples.

Please review our
[AI-Assisted Contribution Policy](#ai-assisted-contribution-policy).

## Current items open for contributions
At [this link](https://github.com/keras-team/keras/issues/18442), you'll find a list of items where your help is needed!


## How to contribute code

Follow these steps to submit your code contribution.

### Step 1. Open an issue

Before making any changes, we recommend opening an issue (if one doesn't already
exist) and discussing your proposed changes. This way, we can give you feedback
and validate the proposed changes. Unsolicited PRs that attempt to fix complex
issues without prior discussion in a GitHub issue may be closed.

If the changes are minor (simple bug fix or documentation fix), then feel free
to open a Pull Request (PR) without discussion.

### Step 2. Make code changes

To make code changes, you need to fork the repository. You will need to setup a
development environment and run the unit tests. This is covered in the section
"Setup environment".

### Step 3. Create a pull request

Once the change is ready, open a pull request from your branch in your fork to
the master branch in [keras-team/keras](https://github.com/keras-team/keras).

### Step 4. Sign the Contributor License Agreement

After creating the pull request, the `cla/google` check will be performed and,
if you haven't signed the Contributor License Agreement (CLA), it will fail with
instructions on how to do so. Please follow the instructions to sign the CLA and
the check will pass.

![CLA signed](https://github.com/keras-team/keras/assets/1091026/71c26353-e3b5-4135-8bae-64693c717775)


### Step 5. Code review

If the tests fail, look into the error messages and try to fix them.

![CI tests](https://github.com/keras-team/keras/assets/1091026/6f6c17ef-6bd7-4e95-9fbc-1906cde37380)

A reviewer will review the pull request and provide comments. There may be
several rounds of comments and code changes before the pull request gets
approved by the reviewer.

![Approval from reviewer](https://github.com/keras-team/keras/assets/1091026/8d28f74c-21e9-4146-b0ff-62d649a552a8)

### Step 6. Merging

Once the pull request is approved, a `ready to pull` tag will be added to the
pull request. A team member will take care of the merging.

![Ready to pull and merged](https://github.com/keras-team/keras/assets/1091026/c3908345-d7ae-44ee-a428-01f3b448b46b)

Here is an [example pull request](https://github.com/keras-team/keras/pull/18848)
for your reference.

## Setup environment

We provide two ways of setting up a development environment. One is to use a
dev container, and the other one is to set up a local environment by installing
the dev tools needed.

### Option 1: GitHub Codespace or dev container

We support GitHub Codespaces, Visual Studio Code dev containers and JetBrain dev
containers. Please see the
[Dev container documentation](https://github.com/keras-team/keras/tree/master/.devcontainer).

### Option 2: Set up a local environment

To set up your local dev environment, you will need the following tools.

1.  [git](https://github.com/) for code repository management.
2.  [python](https://www.python.org/) to build and code in Keras.

The following commands check the tools above are successfully installed. Note
that Keras requires at least Python 3.10 to run.

```shell
git --version
python --version
```

Clone your forked repo to your local machine. Go to the cloned directory to
install the dependencies.

```shell
git clone https://github.com/YOUR_GITHUB_USERNAME/keras.git
cd keras
pip install -r requirements.txt
```

You then need to configure the backend to use, see the
[Configuring your backend](https://github.com/keras-team/keras/blob/master/README.md#configuring-your-backend)
section of the README.

You can also add GPU support to your environment, see the
[Adding GPU support](https://github.com/keras-team/keras/blob/master/README.md#adding-gpu-support)
section of the README.

## Generating public API and formatting the code

For the first time you are setting up the repo, please run `pre-commit install`.
Note that this needs to be done only once at the beginning.

Now, whenever you run `git commit -m "<message>"`, three things are
automatically done:

- Public API generation
- Code formatting
- Code linting

If there's any error, the commit will not go through. Please fix the error (
most of the times, the error is fixed automatically by the formatter/linter) and
re-run the following:

```
git add .
git commit -m "<message>" # This will not get logged as a duplicate commit.
```

In case you want to run the above manually on all files, you can do the
following:

```
pre-commit run --all-files
```

KerasHub uses [Ruff](https://docs.astral.sh/ruff/) to format the code.

### Docstrings

We do not have an automated way to check docstring style, so if you write
or edit any docstring, please make sure to check them manually.
Keras docstrings follow the conventions below:

A **class docstring** may contain the following items:

* A one-line description of the class.
* Paragraph(s) of more detailed information.
* Optional `Examples` section.
* `Args` section for arguments in `__init__()`.
* If it's a layer:
    * `Call arguments` section for arguments in `Layer.call()`.
    * `Returns` section for the return values of `Layer.call()`.
    * Optional `Raises` section for possible errors.

You can check out `MultiHeadAttention` as an example
[(link)](https://github.com/keras-team/keras/blob/v3.0.0/keras/layers/attention/multi_head_attention.py#L20).

A **function docstring** may contain the following items:

* One-line description of the function.
* Paragraph(s) of more detailed information.
* Optional `Examples` section.
* `Args` section for the function arguments.
* `Returns` section for the return values.
* Optional `Raises` section for possible errors.

You can check out `text_dataset_from_directory` as an example
[(link)](https://github.com/keras-team/keras/blob/v3.0.0/keras/utils/text_dataset_utils.py#L27).

## Run tests

We use [pytest](https://pytest.org/) to run the tests.

### Run a test file

To run the tests in `keras/src/losses/losses_test.py`, use the following command
at the root directory of the repo.

```shell
pytest keras/src/losses/losses_test.py
```

### Run a single test case

You can specify a single test class to run within a file.

```shell
pytest keras/src/losses/losses_test.py::MeanSquaredErrorTest
```

You can also specify a single test method to run within a class.

```shell
pytest keras/src/losses/losses_test.py::MeanSquaredErrorTest::test_sample_weighted
```

### Run all tests

You can run all the tests locally by running the following command in the repo
root directory.

```shell
pytest keras
```

Note that you can skip the Keras applications tests using the
`SKIP_APPLICATIONS_TESTS` environment variable. This will cut down the testing
time significantly.

```shell
SKIP_APPLICATIONS_TESTS=True pytest keras
```

To run all tests using a different backend, you can simply specify it on the
command line.

```shell
KERAS_BACKEND=jax SKIP_APPLICATIONS_TESTS=True pytest keras
```

## AI-Assisted Contribution Policy

The Keras project relies on a vibrant, collaborative open-source community. As
an organization at the forefront of machine learning, we recognize and support
the use of AI-assisted coding tools to enhance developer productivity.

The ultimate responsibility for any code contributed to Keras rests entirely
with the human author. To maintain the high quality, security, and architectural
integrity of the Keras codebase, and to respect the time of our maintainers, we
require all contributors to adhere to the following policy.

### 1. Disclosure Requirements

If you used an AI coding agent in any capacity in the process of creating the
pull request, you must disclose this in the PR description. This provides
necessary context for the reviewers. By opening a pull request which includes AI
generated code, you accept all responsibility for the code in question and
guarantee that the content of the pull request complies with the terms of Keras’
open source license and intellectual property policies.

### 2. Acceptable vs. Unacceptable Use

#### Acceptable Use:

- Using AI tools while writing code you understand.
- Generating boilerplate code, documentation drafts, or unit test templates that
  you manually review, refine, and test.
- Using LLMs to help you understand a complex bug or explain a piece of the
  existing Keras codebase locally.

#### Unacceptable Use:

- **Zero-Review Agent PRs:** Allowing an autonomous AI agent to read an issue,
  generate a patch, and open a Pull Request without comprehensive manual review
  and testing by you.
- **Blind Copy-Pasting:** Submitting patches generated by an LLM where you do
  not fully grasp the underlying mechanics of the fix.
- **AI-Generated Code Review Responses:** Using an LLM to automatically generate
  replies to maintainer feedback. Code reviews require human-to-human
  communication. If a maintainer asks an architectural question, you must answer
  it yourself.

### 3. Enforcement and PR Closure

To keep the project moving efficiently, the Keras maintainer team reserves the
right to enforce this policy strictly:

- **Unaddressed Feedback:** If a maintainer leaves structural or architectural
  feedback and the PR is abandoned, or the responses demonstrate a lack of
  understanding of the submitted code, the PR will be closed.
- **Policy Violation:** Repeated submission of low-effort, poorly understood
  AI-generated code will result in PR closure and potential restriction from
  contributing to the repository.

### Acknowledgment

By submitting a Pull Request to Keras, you confirm that you have read this
policy, understand the code you are submitting, and take full responsibility for
its accuracy and integration into the codebase.

```

### Source: `README.md`
```markdown
# Keras 3: Deep Learning for Humans

Keras 3 is a multi-backend deep learning framework, with support for JAX, TensorFlow, PyTorch, and OpenVINO (for inference-only).
Effortlessly build and train models for computer vision, natural language processing, audio processing,
timeseries forecasting, recommender systems, etc.

- **Accelerated model development**: Ship deep learning solutions faster thanks to the high-level UX of Keras
and the availability of easy-to-debug runtimes like PyTorch or JAX eager execution.
- **State-of-the-art performance**: By picking the backend that is the fastest for your model architecture (often JAX!),
leverage speedups ranging from 20% to 350% compared to other frameworks. [Benchmark here](https://keras.io/getting_started/benchmarks/).
- **Datacenter-scale training**: Scale confidently from your laptop to large clusters of GPUs or TPUs.

Join nearly three million developers, from burgeoning startups to global enterprises, in harnessing the power of Keras 3.


## Installation

### Install with pip

Keras 3 is available on PyPI as `keras`. Note that Keras 2 remains available as the `tf-keras` package.

1. Install `keras`:

```
pip install keras --upgrade
```

2. Install backend package(s).

To use `keras`, you should also install the backend of choice: `tensorflow`, `jax`, or `torch`. Additionally,
The `openvino` backend is available with support for model inference only.

### Local installation

#### Minimal installation

Keras 3 is compatible with Linux and macOS systems. For Windows users, we recommend using WSL2 to run Keras.
To install a local development version:

1. Install dependencies:

```
pip install -r requirements.txt
```

2. Run installation command from the root directory.

```
python pip_build.py --install
```

3. Run API generation script when creating PRs that update `keras_export` public APIs:

```
./shell/api_gen.sh
```

## Backend Compatibility Table

The following table lists the minimum supported versions of each backend for the latest stable release of Keras (v3.x):

| Backend    | Minimum Supported Version |
|------------|---------------------------|
| TensorFlow | 2.16.1                    |
| JAX        | 0.4.20                    |
| PyTorch    | 2.1.0                     |
| OpenVINO   | 2025.3.0                  |

#### Adding GPU support

The `requirements.txt` file will install a CPU-only version of TensorFlow, JAX, and PyTorch. For GPU support, we also
provide a separate `requirements-{backend}-cuda.txt` for TensorFlow, JAX, and PyTorch. These install all CUDA
dependencies via `pip` and expect a NVIDIA driver to be pre-installed. We recommend a clean Python environment for each
backend to avoid CUDA version mismatches. As an example, here is how to create a JAX GPU environment with `conda`:

```shell
conda create -y -n keras-jax python=3.10
conda activate keras-jax
pip install -r requirements-jax-cuda.txt
python pip_build.py --install
```

## Configuring your backend

You can export the environment variable `KERAS_BACKEND` or you can edit your local config file at `~/.keras/keras.json`
to configure your backend. Available backend options are: `"tensorflow"`, `"jax"`, `"torch"`, `"openvino"`. Example:

```
export KERAS_BACKEND="jax"
```

In Colab, you can do:

```python
import os
os.environ["KERAS_BACKEND"] = "jax"

import keras
```

**Note:** The backend must be configured before importing `keras`, and the backend cannot be changed after
the package has been imported.

**Note:** The OpenVINO backend is an inference-only backend, meaning it is designed only for running model
predictions using `model.predict()` method.

## Backwards compatibility

Keras 3 is intended to work as a drop-in replacement for `tf.keras` (when using the TensorFlow backend). Just take your
existing `tf.keras` code, make sure that your calls to `model.save()` are using the up-to-date `.keras` format, and you're
done.

If your `tf.keras` model does not include custom components, you can start running it on top of JAX or PyTorch immediately.

If it does include custom components (e.g. custom layers or a custom `train_step()`), it is usually possible to convert it
to a backend-agnostic implementation in just a few minutes.

In addition, Keras models can consume datasets in any format, regardless of the backend you're using:
you can train your models with your existing `tf.data.Dataset` pipelines or PyTorch `DataLoaders`.

## Why use Keras 3?

- Run your high-level Keras workflows on top of any framework -- benefiting at will from the advantages of each framework,
e.g. the scalability and performance of JAX or the production ecosystem options of TensorFlow.
- Write custom components (e.g. layers, models, metrics) that you can use in low-level workflows in any framework.
    - You can take a Keras model and train it in a training loop written from scratch in native TF, JAX, or PyTorch.
    - You can take a Keras model and use it as part of a PyTorch-native `Module` or as part of a JAX-native model function.
- Make your ML code future-proof by avoiding framework lock-in.
- As a PyTorch user: get access to power and usability of Keras, at last!
- As a JAX user: get access to a fully-featured, battle-tested, well-documented modeling and training library.


Read more in the [Keras 3 release announcement](https://keras.io/keras_3/).

```


---

> **Note for AI Code Reviewer:** 
> When evaluating a Pull Request for this repository:
> 1. Analyze the code changes against the **Project Map** to understand module impact.
> 2. Cross-reference the tech stack in the **Core Dependencies** to validate proper usage of frameworks.
> 3. Rigorously enforce the design rules specified in the **Architecture & Design Rules** documentation.
