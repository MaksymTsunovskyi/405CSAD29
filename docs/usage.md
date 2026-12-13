# Usage

## Documentation-only preparation

The current preparation consists only of the agent definition, skills, prompts, and documentation. It does not create the Java project or CI workflow, and it does not require running terminal commands.

## Run the implementation

1. Open the repository in VS Code and make sure the active branch is `feature/lab1-hello-world`.
2. In Copilot Chat, enter `/lab1-init` to run `.github/prompts/lab1-init.prompt.md`.
3. Allow the orchestrator to execute its five referenced prompts in order: `git-init`, `create-project`, `create-build`, `create-actions`, and `check`.
4. Review the final report for each step, the verification evidence, and any remaining blockers.

`lab1-init` is intentionally distinct from the built-in `init` command. The orchestrator must stop at the first failure. It must inspect existing content and avoid unnecessary overwrites; it must not commit or push.

## Expected result

Running `/lab1-init` immediately generates the implementation in `feature/lab1-hello-world`: a Java 21 Maven/JUnit 5 console application that prints `Hello World`, an addition function and `BasicAddition` test, Maven packaging for executable `hello.jar`, `target/` in `.gitignore`, CI script(s) running `mvn verify`, and GitHub Actions with Windows, Linux, and macOS matrix jobs that upload the JAR.
