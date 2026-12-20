---
name: working-in-cloud-environment
description: >-
  Use whenever an AI agent is working in a cloud environment. Make the requested changes, do not run compile, build,
  test, or any other Gradle tasks, then open a pull request and let CI perform validation.
---

# Working in a Cloud Environment

When working in a cloud environment, make the requested repository changes and hand them off through a pull request.

- Never run Gradle tasks, including compile, build, test, lint, or any other task.
- Do not invoke Gradle through `./gradlew`, `gradle`, an IDE, or another tool.
- After making the changes, commit and push the branch, then open a pull request.
- Let CI run compilation, tests, builds, and other validation. Do not run those checks locally.
