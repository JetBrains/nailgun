nailgun
=======

JetBrains maintains this Nailgun server fork for the Compile Server in the
[IntelliJ Scala Plugin](https://github.com/JetBrains/intellij-scala).

New server releases use the Maven coordinate `org.jetbrains.scala:nailgun-server`.
The previous coordinate was `org.jetbrains:nailgun-server-for-scala-plugin`.

---

**Note:**  Nailgun is based on original code developed by <a href="http://martylamb.com/">Marty Lamb</a>.
In October 2017, Marty transferred the repository to Facebook, where the Buck team maintained it.
The upstream repository is now archived. Nailgun is available under the Apache License 2.0.
[Upstream Nailgun](https://github.com/facebookarchive/nailgun)

JetBrains adapted the server for the Scala Plugin in 2022, including removing
the unused heartbeat mechanism. [2022 fork changes](https://github.com/JetBrains/nailgun/compare/a41d7cc...346aa4b)

---

Build and Installation
----------------------

Nailgun is a client, protocol, and server for running Java programs from
the command line without incurring the JVM startup overhead.

Programs run in the server (which is implemented in Java), and are 
triggered by the client (written in C), which handles all I/O.

The server and examples are built using maven.  From the project directory,
"mvn clean install" will do it.

The client is built using make.  From the project directory, 
"make && sudo make install" will do it.  To create the windows client
you will additionally need to "make ng.exe".

This repository contains implementations of a nailgun client in Python and in C.

For additional client implementations in other languages, see:

- [snailgun](https://github.com/jvican/snailgun), a client implementation written in Scala that compiles to native.
- [railgun](https://github.com/timuralp/railgun), a client implementation written in Ruby.

For more information, see [the nailgun website](https://github.com/facebook/nailgun).

License
-------
Apache License 2.0

Legal
-----
- [Privacy](https://opensource.facebook.com/legal/privacy)
- [Terms](https://opensource.facebook.com/legal/terms)
