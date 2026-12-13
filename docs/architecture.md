# Architecture and agent workflow

## Scope

The repository configuration separates responsibility among one agent, three skills, and six prompts. This phase prepares those instructions only; project sources, Maven files, CI scripts, and GitHub Actions are later-stage outputs.

## Agent

`.github/agents/build-engineer.agent.md` defines the build engineer's role, constraints, and success criteria. The agent targets Java 21, Maven, JUnit 5, and branch `develop`; preserves existing content; reports checks honestly; and avoids commits or pushes unless requested.

## Skills

- `project-scaffold` defines inputs, outputs, verification, and failure handling for the Java application, addition test, Maven scaffold, and `target/` ignore rule.
- `build-and-test` defines inputs, outputs, verification, and failure handling for `mvn verify`, CI scripts, and the executable `hello.jar`.
- `github-actions` defines inputs, outputs, verification, and failure handling for the Java 21 Windows/Linux/macOS matrix and JAR artifact upload.

Together, the skills document the expected second-stage implementation. They do not generate it during the documentation-only preparation phase.

## Prompt flow

`lab1-init.prompt.md` is the orchestrator and deliberately uses a name other than `init` to avoid conflict with VS Code's built-in command. It reads and executes these prompts, strictly in order:

1. `git-init` — safely prepare Git and `develop` without discarding history or changes.
2. `create-project` — apply the project-scaffold skill.
3. `create-build` — apply the build-and-test skill.
4. `create-actions` — apply the github-actions skill.
5. `check` — verify the complete expected result.

Each prompt's success conditions gate the next prompt. The orchestrator stops at the first failure and reports the step and evidence. It inspects existing files and makes focused changes rather than overwriting content unnecessarily.
