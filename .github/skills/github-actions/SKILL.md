---
name: github-actions
description: Configure and verify GitHub Actions for the Java 21 Maven build.
---

# GitHub Actions

## Inputs

- A Java 21 Maven project with a verified `mvn verify` command.
- The executable artifact `hello.jar` and the repository's existing CI configuration.

## Procedure

1. Inspect existing workflows and reuse their conventions where applicable.
2. Add or update a GitHub Actions workflow with a Windows, Linux, and macOS matrix.
3. Have each matrix job use Java 21 and run Maven verification.
4. Upload the generated JAR as a workflow artifact, with a clear artifact name and path.
5. Avoid replacing unrelated workflow jobs or settings.

## Outputs

- GitHub Actions workflow with Windows, Linux, and macOS matrix coverage.
- Workflow jobs that run `mvn verify`.
- Artifact upload for the generated `hello.jar`.

This is the expected CI result for the later implementation stage. Do not create a workflow during the documentation-only preparation phase.

## Verification

- Review the workflow structure for valid matrix operating systems, Java 21 setup, Maven verification, and JAR upload.
- Use available local validation for workflow syntax if configured; otherwise state that syntax was reviewed but not executed.
- Confirm that artifact upload depends on a successful build and points to the expected JAR path.
- Report checks and their outcomes accurately.

## Error handling

- If an existing workflow conflicts with the requested matrix, make a focused compatible change and preserve unrelated jobs.
- If workflow syntax or required paths cannot be verified, report the uncertainty and the exact affected configuration.
- If a required build step fails, do not present artifact upload or the overall workflow as successful; stop and report the failure.
