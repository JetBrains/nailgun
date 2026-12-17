# Releasing Nailgun

New server releases use `org.jetbrains.scala:nailgun-server` on Maven Central.
sbt derives the release version from a Git tag such as `vX.Y.Z` or `vX.Y.Z-RC1`.

## Validate the release commit

Run the tests and build the server artifacts with JDK 17.

```sh
sbt test
sbt 'project nailgunServer' package packageSrc packageDoc makePom
```

Check the generated POM for the expected group and artifact IDs. The binary,
sources, and Javadoc JARs are in `nailgun-server/target/`. Verify that each JAR
contains `META-INF/LICENSE.txt` and `META-INF/THIRD-PARTY-NOTICES.txt` matching
the files at the repository root. Verify that the server classes target Java 8
(class file major version 52).

## Publish through TeamCity

1. Push the approved version tag from `main`.
2. Run **Build & Test** for the tag, then promote the successful run to
   **Publish to Maven Central**. The publisher verifies the tested revision
   and the resolved artifact version before uploading signed artifacts.
   [sbt-ci-release](https://github.com/sbt/sbt-ci-release)
3. Verify that the POM, binary, sources, and Javadoc JARs and their signatures
   are available for that version in [Maven Central](https://repo.maven.apache.org/maven2/).
4. After the first release at the new coordinate, update `project/dependencies.scala`
   in the Scala Plugin to use the new coordinate and version. [IntelliJ Scala Plugin](https://github.com/JetBrains/intellij-scala)
