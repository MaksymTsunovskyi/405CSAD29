---
description: Perform final checks for APKS Laboratory 1, variant 5.
agent: build-engineer
---

# Final check

Perform the final verification of the outputs from the preceding prompts:

- Confirm Java 21, Maven, JUnit 5, the console `Hello World`, addition function, and `BasicAddition` test.
- Run `mvn verify` and confirm that `hello.jar` is executable and prints `Hello World`.
- Confirm `target/` is ignored and CI scripts invoke `mvn verify`.
- Confirm GitHub Actions has Windows, Linux, and macOS matrix coverage and uploads the JAR.
- Review the change list for unrelated or overwritten files and report all checks with their actual results.

**Success:** each required outcome is confirmed, with evidence.

**Failure:** report the first failed check and its evidence; do not claim overall success.
