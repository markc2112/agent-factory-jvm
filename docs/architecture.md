# Architecture

An empty Spring Boot API in Kotlin, ready for the first requirement. It has one endpoint, `GET /health`, which proves the pipeline works from request to CI.

```mermaid
flowchart LR
  Client -->|GET /health| Health["HealthController"]
  App["Application.kt<br/>Spring Boot"] --> Health
  Specs["Cucumber scenarios<br/>src/test/resources/features/"] -->|SpringBootTest starts the app<br/>on a random port| App
```

## Principles

<!-- FILL IN: the rules every change must follow, each specific enough to check, with a link to its decision record in docs/adr/. Changes are checked against this section (AGENTS.md rule 10). For example:
- Event sourcing: domain state whose history matters (audit-relevant changes, anything we need to replay) is stored as events in the event store; reference data and caches stay in ordinary tables. See docs/adr/0001-....
- Domain-driven design: one bounded context per module; aggregates change state only through their own methods; the domain layer imports no infrastructure (database, HTTP, event store client); names follow the glossary in docs/glossary.md.
Delete this comment when the section is filled in. -->

## Parts

- **Application** (`src/main/kotlin/app/Application.kt`): the Spring Boot entry point. Its `main` function is left out of coverage, because the scenarios start the app through Spring instead.
- **HealthController** (`src/main/kotlin/app/HealthController.kt`): `GET /health` returns `{"status":"ok"}`.
- **Scenarios** (`src/test/resources/features/`, steps in `src/test/kotlin/app/steps/`): `RunScenariosTest` runs them on the JUnit Platform. `SpringConfiguration` starts the app once on a random port for all scenarios, and the steps call it over HTTP.

## Rules that are easy to break

- Kotlin classes are final by default. The `kotlin("plugin.spring")` Gradle plugin opens Spring-annotated classes so Spring can proxy them; keep it.
- An annotation that Spring must see on a Kotlin property needs a target, such as `@field:Value(...)`. Without one, Kotlin puts it where Spring doesn't look.
- All scenarios share one running app. A scenario that changes state must reset it, or later scenarios see the change.

The factory's close-out updates this page as requirements are added. Design decisions are recorded in `docs/adr/`.
