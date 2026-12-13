---
description: Add the GitHub Actions matrix and JAR artifact upload for APKS Laboratory 1.
agent: build-engineer
---

# Create GitHub Actions

Follow [the github-actions skill](../skills/github-actions/SKILL.md).

Add a Java 21 workflow with Windows, Linux, and macOS matrix coverage, run `mvn verify`, and upload the generated `hello.jar`. Preserve unrelated workflow configuration and validate the resulting workflow as far as the repository's available checks allow.

**Success:** all required matrix, verification, and artifact-upload configuration is present and checked.

**Failure:** stop and report the first failed check or unresolved workflow issue. Do not proceed to the next orchestration prompt.
