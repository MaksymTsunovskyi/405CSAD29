---
name: build-and-test
description: Build and verify the Java 21 Maven application and produce its executable JAR.
---

# Build and Test

## Inputs

- A scaffolded Java 21 Maven project with JUnit 5 tests.
- Repository root and the expected artifact name, `hello.jar`.

## Procedure

1. Inspect the Maven configuration and test/build scripts before changing them.
2. Configure packaging so the build produces an executable `hello.jar` with an appropriate entry point.
3. Provide CI script(s) that run `mvn verify`.
4. Run the tests and Maven verification; check that the packaged JAR launches and prints `Hello World`.
5. Preserve existing build files and scripts unless a focused change is required.

## Outputs

- Maven configuration that builds an executable `hello.jar`.
- CI script(s) that invoke `mvn verify`.
- Test/build results and evidence that the packaged application runs.

The later implementation stage is expected to leave a successful `mvn verify` result and runnable `hello.jar`. This skill documents that target; it does not create Java project or CI files during the documentation-only preparation phase.

## Verification

- Run the JUnit 5 `BasicAddition` test through Maven.
- Run `mvn verify` and confirm a successful exit.
- Confirm the expected JAR exists and is executable, then run it and verify its output.
- Report the exact checks performed and their results.

## Error handling

- If Maven fails, report the failing phase and relevant error output; do not mark the build successful.
- If the JAR is missing or cannot run, investigate the packaging/entry-point configuration and verify again.
- If a prerequisite is unavailable or a failure remains, stop dependent work and report the blocker instead of providing a success-shaped fallback.
