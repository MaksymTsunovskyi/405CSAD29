---
name: project-scaffold
description: Scaffold the Java 21 Maven application for APKS Laboratory 1, variant 5.
---

# Project Scaffold

## Inputs

- Repository root and the intended branch (`develop`).
- Laboratory requirement: Java 21, Maven, JUnit 5, console `Hello World`, an addition function, and a `BasicAddition` test.
- Existing repository files and any applicable project conventions.

## Procedure

1. Inspect the repository and the target files before creating or changing anything.
2. Preserve useful existing files; create only missing files and make the smallest necessary edits.
3. Configure Maven for Java 21 and JUnit 5.
4. Implement a console entry point that prints `Hello World`, an addition function, and the `BasicAddition` test.
5. Add `target/` to `.gitignore` without deleting existing ignore rules.

## Outputs

- Java 21 Maven project with the console application and addition function.
- JUnit 5 test named `BasicAddition`.
- Maven `pom.xml` and `.gitignore` containing the `target/` ignore rule.

This is the expected project-scaffold result for the later implementation stage. Do not generate any of these project files during a documentation-only preparation task.

## Verification

- Confirm the compiler target and JUnit dependency in `pom.xml`.
- Run the project test/build verification using the build-and-test skill.
- Confirm that `target/` is ignored and that the application prints `Hello World`.
- Report commands and outcomes; distinguish checks that were not run.

## Error handling

- If a required file conflicts with existing content, inspect it and preserve its unrelated configuration; do not overwrite it wholesale.
- If Java 21, Maven, or a required dependency is unavailable, report the exact blocker and stop this skill's work rather than claiming success.
- If a check fails, include the failing check and relevant diagnostic, stop dependent steps, and do not conceal the failure.
