# APKS Laboratory 1 — Variant 5

This repository contains the agent configuration and instructions for preparing the build of APKS Laboratory 1, variant 5, targeting the `develop` branch. The current preparation phase is documentation/configuration only: it does not generate Java sources, `pom.xml`, CI scripts, or a GitHub Actions workflow.

## Later implementation target

The configured build engineer and skills describe the expected second-stage result:

- Java 21 console application that prints `Hello World`.
- Addition function and JUnit 5 test named `BasicAddition`.
- Maven `pom.xml` and executable `hello.jar`.
- `target/` ignored by Git.
- CI script(s) that run `mvn verify`.
- GitHub Actions workflow with Windows, Linux, and macOS matrix coverage and JAR artifact upload.

## Run the orchestrator

In VS Code, open this repository and enter `/lab1-init` in Copilot Chat to run the prompt. The command is intentionally called `lab1-init`, not `init`, to avoid clashing with VS Code's built-in command.

The orchestrator reads and executes, in order, `.github/prompts/git-init.prompt.md`, `create-project.prompt.md`, `create-build.prompt.md`, `create-actions.prompt.md`, and `check.prompt.md`. Each step is a gate: it stops at the first failure and reports evidence rather than continuing. It inspects existing content and avoids unnecessary overwrites. Do not treat this documentation-only preparation as a request to run the orchestrator or generate the Java project and workflow.

See [docs/architecture.md](docs/architecture.md) for the roles and flow, and [docs/usage.md](docs/usage.md) for operational details.
