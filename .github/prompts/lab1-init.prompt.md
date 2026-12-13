---
description: Orchestrate APKS Laboratory 1 initialization for variant 5 in a safe, ordered sequence.
agent: build-engineer
---

# Lab 1 initialization

This prompt is named `lab1-init` rather than `init` to avoid conflict with VS Code's built-in command.

Act as an orchestrator. Read and execute the instructions in these five prompt files in exactly this order:

1. [git-init](./git-init.prompt.md)
2. [create-project](./create-project.prompt.md)
3. [create-build](./create-build.prompt.md)
4. [create-actions](./create-actions.prompt.md)
5. [check](./check.prompt.md)

Treat each prompt's success conditions as a gate. Start the next prompt only after the current one succeeds. Stop immediately at the first failure, identify the prompt and failed check, provide available diagnostic evidence, and do not continue with dependent steps.

Before creating or changing files, inspect the repository. Preserve existing work and configuration; do not overwrite a file when a focused edit or no change is sufficient. Do not commit or push.

Running `/lab1-init` immediately executes these five steps and generates the Java 21 Maven/JUnit 5 console application in `feature/lab1-hello-world`: the addition and `BasicAddition` test, executable `hello.jar`, ignored `target/`, `mvn verify` CI scripts, and GitHub Actions matrix for Windows/Linux/macOS with JAR artifact upload.

Finish by summarizing completed prompts, checks and outcomes, files changed, and any remaining blockers.
