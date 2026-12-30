# BR Utils for the JVM

Brazilian document utilities (CPF and CNPJ) for the JVM, published to Maven Central under the `solutions.lacus` namespace.

> **Status:** early pre-release scaffold (`0.0.x`). Every package currently exports a placeholder `HelloWorld` class while the architecture and public APIs are defined.

## Packages

| Artifact | Description |
| -------- | ----------- |
| `solutions.lacus:br-utils-commons` | Shared internals and utilities for the BR Utils packages |
| `solutions.lacus:cpf-dv` | Utility to calculate check digits on CPF (Brazilian Individual Taxpayer ID) |
| `solutions.lacus:cpf-fmt` | Utility to format CPF (Brazilian Individual Taxpayer ID) |
| `solutions.lacus:cpf-gen` | Utility to generate valid CPF (Brazilian Individual Taxpayer ID) |
| `solutions.lacus:cpf-val` | Utility to validate CPF (Brazilian Individual Taxpayer ID) |
| `solutions.lacus:cpf-utils` | Utilities to deal with CPF (Brazilian Individual Taxpayer ID) |
| `solutions.lacus:cnpj-dv` | Utility to calculate check digits on CNPJ (Brazilian Business Tax ID) |
| `solutions.lacus:cnpj-fmt` | Utility to format CNPJ (Brazilian Business Tax ID) |
| `solutions.lacus:cnpj-gen` | Utility to generate valid CNPJ (Brazilian Business Tax ID) |
| `solutions.lacus:cnpj-val` | Utility to validate CNPJ (Brazilian Business Tax ID) |
| `solutions.lacus:cnpj-utils` | Utilities to deal with CNPJ (Brazilian Business Tax ID) |
| `solutions.lacus:br-utils` | Utilities to deal with Brazilian documents (CPF and CNPJ) |

Each package is versioned independently. The parent POM (`solutions.lacus:br-utils-parent`) carries its own version for shared build configuration, and every package pins the exact version of each internal package it depends on. Dependency direction follows the other BR Utils repositories:

```text
br-utils-commons → {cpf,cnpj}-dv, {cpf,cnpj}-fmt
{br-utils-commons, {cpf,cnpj}-dv} → {cpf,cnpj}-{gen,val}
{cpf,cnpj}-{fmt,gen,val} → {cpf,cnpj}-utils
{cpf,cnpj}-utils → br-utils
```

## Usage

Maven:

```xml
<dependency>
  <groupId>solutions.lacus</groupId>
  <artifactId>cpf-dv</artifactId>
  <version>0.0.1</version>
</dependency>
```

Gradle:

```groovy
implementation("solutions.lacus:cpf-dv:0.0.1")
```

## Development

The monorepo uses Maven (`./mvnw`, wrapper pinned to Maven 3.9.16) with Java 17 as the compilation baseline. Shared build, compiler, test, source, Javadoc, and publishing configuration lives in the root `pom.xml`; each package is a module under `packages/<pkg>/`.

```bash
./mvnw verify                          # compile, test, and build source/Javadoc jars for all packages
./mvnw -pl packages/cpf-dv -am test    # run one package and its upstream dependencies
./mvnw clean verify
```

Source lives under `packages/<pkg>/src/main/java`, tests under `packages/<pkg>/src/test/java`. Do not add per-package copies of shared build configuration.

## Publishing

The `solutions.lacus` namespace is verified in the Sonatype Central Portal. The `release` profile signs artifacts with GPG, and the `central-publishing-maven-plugin` uploads the selected package as one bundle to Maven Central with auto-publishing enabled.

Releases run manually, one package at a time, through the `Release and Publish to Maven Central` GitHub Actions workflow (`.github/workflows/publish.yml`), which requires these repository secrets:

| Secret | Purpose |
| ------ | ------- |
| `MAVEN_CENTRAL_USERNAME` | Central Portal user-token username |
| `MAVEN_CENTRAL_PASSWORD` | Central Portal user-token password |
| `MAVEN_GPG_PRIVATE_KEY` | ASCII-armored GPG private key for signing |
| `MAVEN_GPG_PASSPHRASE` | Passphrase for the GPG key |

The workflow takes the package directory name under `packages/` (for example `cpf-val`, `commons`, or `br-utils`). It reads the artifactId, version, and parent coordinates from that package's POM; rejects `-SNAPSHOT` versions, versions already published on Maven Central, and existing tags; deploys only that module (including the parent POM in the same bundle when its exact version is not yet on Central); and creates a GitHub Release tagged `<artifactId>@<version>`.

To release a package:

1. Bump `<version>` in `packages/<pkg>/pom.xml`.
2. If it adopts a newer version of an internal package, update that dependency's `<version>` in the package POM and publish the upstream package first.
3. Commit and push to `main`, then dispatch the workflow with the package directory name.

The parent POM version only changes when shared build configuration changes; update all packages' `<parent>` version in that case, and the next package release publishes the new parent POM automatically.

## License

[MIT](LICENSE)
