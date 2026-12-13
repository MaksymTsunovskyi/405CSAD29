---
description: Prepare Git repository initialization and the develop branch for APKS Laboratory 1.
agent: build-engineer
---

# Git initialization

Prepare repository version control for the laboratory without destroying existing history or work.

1. Inspect the repository state and current branch before taking action.
2. If the repository is already initialized, preserve it. Do not reinitialize or discard history.
3. Ensure work is on `develop`, creating or switching to that branch only when safe and necessary. If existing changes or branch state make that unsafe, stop and report the condition.
4. Do not commit or push.

**Success:** the repository is safely prepared on `develop`, or the existing state is already suitable. Report the observed state and any actions taken.

**Failure:** stop this prompt and report the blocker without resetting, deleting, or overwriting repository data.
