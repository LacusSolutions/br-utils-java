# AGENTS.md

Orientation for AI agents working in the **BR Utils Java** repository (JVM packages of BR Utils, published to Maven Central under `solutions.lacus`).

## Status

Early pre-release scaffold (`0.0.x`). Every package exports only a placeholder `HelloWorld` class. The public APIs, architecture, and tooling are still being defined; do not treat the placeholder as a stable API.

## Layout

- `pom.xml`: parent POM (shared plugins, external test dependency management, Central publishing config). It has its own independent version.
- `packages/<pkg>/`: one Maven module per package. `commons` (`br-utils-commons`), `cpf-*`, `cnpj-*`, `br-utils`.
- Source: `packages/<pkg>/src/main/java/solutions/lacus/...`; tests: `packages/<pkg>/src/test/java/...`.
- Each package mirrors the LICENSE at its root.

## Dependency direction

`br-utils-commons → {cpf,cnpj}-dv` and `br-utils-commons → {cpf,cnpj}-fmt`; `{br-utils-commons, {cpf,cnpj}-dv} → {cpf,cnpj}-{gen,val}`; `{cpf,cnpj}-{fmt,gen,val} → {cpf,cnpj}-utils`; `{cpf,cnpj}-utils → br-utils`. Upstream modules must never depend on downstream ones. Check the sibling language repos in the workspace for domain semantics and parity expectations.

## Versioning

- Each `packages/<pkg>/pom.xml` declares its own `<version>`; packages are released independently.
- Internal dependencies declare an explicit `<version>` in each consuming package POM. Adopting a newer upstream version is an explicit change in the consumer.
- The parent POM version is independent and changes only with shared build configuration; child `<parent>` versions must match it.
- The parent POM does not manage internal dependency versions, only external build/test dependencies such as JUnit.

## Commands

Run from this repo root:

```bash
./mvnw verify                          # full build, tests, sources, Javadoc
./mvnw -pl packages/<pkg> -am test     # one package plus upstream modules
```

Do not add per-package build, lint, or format configuration; prefer the root POM. Do not add dependencies without developer approval.

## Git and releases

- Conventional Commits with the package directory as scope, for example `feat(cpf-dv): ...`; use `internal` for root-only changes when no package scope fits.
- Work on `main` only when the developer asks for direct commits; otherwise use a feature branch and PR.
- Do not run releases, `deploy`, publish to Maven Central, create tags, or create GitHub Releases. Only the maintainer dispatches the per-package `publish.yml` workflow.
- Package versions (`0.0.1`) and the parent version are pre-release placeholders; tags use `<artifactId>@<version>`. Never add `.cursor/`, `.claude/`, or other local tooling to the repository.
