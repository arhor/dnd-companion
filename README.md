# D&D Companion

D&D Companion is an Android companion for Dungeons & Dragons 5e. The project will provide a Jetpack Compose interface
for browsing bundled multi-source reference data, managing characters through guided or manual workflows, leveling
managed characters, and rolling dice.

Right now, another Android app has been taken as the foundation for the project. The Compose implementation is kept in
the `legacy/` folder while leveling logic is separated from the app. Once that separation is complete, the Compose code
will be brought back from `legacy/` and the character sheet will be integrated with the leveling logic there.

## Architecture

The project is a single-module (`:app`) Kotlin application. Application wiring, domain models and use cases, data
implementations, features, and tests are organized by package in `app`. Room stores character data, DataStore stores
preferences and favorites, and bundled JSON under `app/src/main/assets/data` supplies the reference catalog.

Repeatable agent workflows live as repository skills under [.agents/skills](.agents/skills).

## Getting started

The project requires JDK 17 and the Android SDK configured by `app/build.gradle.kts`. Linux environments can use
`run/setup.sh` to bootstrap command-line Android tools. See [CONTRIBUTING.md](CONTRIBUTING.md) for setup, focused tests,
the CI-equivalent check, device-test constraints, and pull-request guidance.
