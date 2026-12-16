# Contributing to Nailgun

*This file was modified by JetBrains.*

Open issues and pull requests in the [JetBrains Nailgun repository](https://github.com/JetBrains/nailgun).

## Repository layout

- [`nailgun-server/`](nailgun-server/) contains the Java server in `src/main` and its JUnit tests in `src/test`.
- [`nailgun-client/`](nailgun-client/) contains the C and Python clients.
- [`nailgun-examples/`](nailgun-examples/) contains sample Nail implementations from upstream.

## Development workflow

Follow the [build instructions](README.md#build-and-test) to set up JDK 17 and sbt.
Run `sbt test` before submitting changes. The GitHub Actions workflow is configured
to run the same command on JDK 17 for pushes to `main`, pull requests targeting
`main`, and manual runs from the Actions tab. [Build workflow](.github/workflows/build.yml)

In IntelliJ IDEA, open the repository root as an sbt project. Follow the
surrounding code style when editing Java sources.
