# Clearwave Kensa Example (Kotest)

A showcase project demonstrating [Kensa](https://kensa.dev) — BDD testing for Kotlin & Java — running on **Kotest**.

This is the Kotest counterpart of [clearwave-example](https://github.com/kensa-dev/clearwave-example) (JUnit 6) and
[clearwave-testng-example](https://github.com/kensa-dev/clearwave-testng-example) (TestNG).
Same domain, same Given-When-Then DSL, same per-test tracking-id pattern, same auto-published Kensa report —
only the test runner differs.

The project is **Kotlin only**. Kensa's Kotest base class, `dev.kensa.kotest.KensaTest`, builds on Kotest's
`AnnotationSpec` style, so tests are plain `@Test` methods that Kensa can parse into report sentences. Other
Kotest spec styles (`FunSpec`, `StringSpec`, …) are not supported.

The domain is a fictional telecoms provider ("Clearwave") with two services under test:

- **FeasibilityService** — checks whether a broadband service can be delivered to a given address
- **OrderService** — places a broadband order and coordinates with external network and tracking systems

- **System View** — auto-generated component diagram showing the relationships across all services exercised in tests. Available as a top-level page in the report sidebar.

Tests are written using the Kensa Given-When-Then DSL with [http4k](https://http4k.org) stubs standing in for downstream APIs. The HTML report generated from these tests is published as a live example at:

**[clearwave-kotest.kensa.dev](https://clearwave-kotest.kensa.dev)**

## Running locally

```bash
./gradlew test assembleKensaSite
```

Runs the http4k-driven `FeasibilityServiceTest` and `OrderServiceTest`, plus the field DSL example.
`assembleKensaSite` gathers the report into `build/kensa-site`.

To open the report:

```bash
kensa --dir build/kensa-site
```

## Kotest integration

Unlike JUnit and TestNG, the Kensa listener is not discovered automatically. Both `KensaKotestListener` and the
project's own listener are registered in the Kotest `ProjectConfig`:

```kotlin
package io.kotest.provided

object ProjectConfig : AbstractProjectConfig() {
    override val extensions = listOf(ClearwaveKotestListener(), KensaKotestListener())
}
```

`ClearwaveKotestListener` comes first because Kensa reads a few settings (its ANTLR parser options) only once, when
`KensaKotestListener` initialises it. `ClearwaveKotestListener` is a
`BeforeProjectListener` and `AfterProjectListener`: fixtures, captured outputs and Kensa settings are registered and
the stubs and services start in `beforeProject()`, then stop in `afterProject()`. The ports, stubs, services and
HTTP client live in the `ClearwaveEnvironment` object.

Test classes extend the shared base class:

```kotlin
@UseSetupStrategy(SetupStrategy.Grouped)
abstract class ClearwaveTest : KensaTest(), WithKotest
```

## Purpose

This project is a **showcase** — a realistic example of Kensa tests on Kotest that visitors to [kensa.dev](https://kensa.dev) can explore.

## Dependencies

| Library | Role |
|---|---|
| [Kensa](https://kensa.dev) | BDD test framework |
| [http4k](https://http4k.org) | HTTP client & stub server |
| [Kotest](https://kotest.io) | Test runner & assertions |
