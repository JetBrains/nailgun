nailgun
=======

JetBrains maintains this Nailgun server fork for the Compile Server in the
[IntelliJ Scala Plugin](https://github.com/JetBrains/intellij-scala).

New server releases use the Maven coordinate `org.jetbrains.scala:nailgun-server`.
The previous coordinate was `org.jetbrains:nailgun-server-for-scala-plugin`.
See the [release guide](RELEASE.md) for build and publishing steps.

---

**Note:**  Nailgun is based on original code developed by <a href="http://martylamb.com/">Marty Lamb</a>.
In October 2017, Marty transferred the repository to Facebook, where the Buck team maintained it.
The upstream repository is now archived. Nailgun is available under the Apache License 2.0.
[Upstream Nailgun](https://github.com/facebookarchive/nailgun)

JetBrains adapted the server for the Scala Plugin in 2022, including removing
the unused heartbeat mechanism. [2022 fork changes](https://github.com/JetBrains/nailgun/compare/a41d7cc...346aa4b)

---

Build and test
--------------

### Java server

Use JDK 17 and sbt. Run both commands from the repository root.

```sh
sbt test
sbt package
```

The server JAR is written to `nailgun-server/target/` and targets Java 8.
See [Contributing](CONTRIBUTING.md) for the development workflow.

### Clients

Run `make` to build the C client at `nailgun-client/target/ng`. Run
`sudo make install` to install it in `/usr/local/bin`. To cross-compile the
Windows client, run `make ng.exe` with the MinGW compiler configured in the
[Makefile](Makefile).

The repository also contains a [Python client](nailgun-client/py/).

For additional client implementations in other languages, see:

- [snailgun](https://github.com/jvican/snailgun), a client implementation written in Scala that compiles to native.
- [railgun](https://github.com/timuralp/railgun), a client implementation written in Ruby.

License
-------
Apache License 2.0

Legal
-----
- [Privacy](https://opensource.facebook.com/legal/privacy)
- [Terms](https://opensource.facebook.com/legal/terms)
