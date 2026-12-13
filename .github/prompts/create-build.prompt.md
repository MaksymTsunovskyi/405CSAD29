---
description: Configure Maven packaging and CI verification for APKS Laboratory 1.
agent: build-engineer
---

# Create build

Follow [the build-and-test skill](../skills/build-and-test/SKILL.md).

Configure the project to produce an executable `hello.jar`, add CI script(s) that run `mvn verify`, and run the skill's build and runtime checks. Preserve existing build configuration wherever possible.

**Success:** `mvn verify` succeeds and the generated JAR runs and prints `Hello World`.

**Failure:** stop and report the first failed check with diagnostic evidence. Do not proceed to the next orchestration prompt.
