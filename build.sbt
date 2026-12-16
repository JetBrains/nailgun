ThisBuild / organization := "org.jetbrains.scala"

ThisBuild / homepage := Some(url("https://github.com/JetBrains/nailgun"))

ThisBuild / licenses := Seq("Apache-2.0" -> new URL("https://www.apache.org/licenses/LICENSE-2.0"))

ThisBuild / crossPaths := false

ThisBuild / autoScalaLibrary := false

ThisBuild / developers := List(
  Developer("facebook", "Facebook", "", url("https://github.com/facebook")),
  Developer("jetbrains", "JetBrains", "", url("https://github.com/JetBrains"))
)

ThisBuild / scmInfo := Some(
  ScmInfo(
    url("https://github.com/JetBrains/nailgun"),
    "scm:git:git@github.com:JetBrains/nailgun.git",
    "scm:git:git@github.com:JetBrains/nailgun.git"
  )
)

lazy val nailgun = project.in(file("."))
  .settings(publish / skip := true)
  .aggregate(nailgunServer)

lazy val nailgunServer = project.in(file("nailgun-server"))
  .settings(
    name := "nailgun-server",
    description := "The Nailgun server used by the IntelliJ Scala Plugin's Compile Server " +
      "to handle requests in a long-lived JVM. JetBrains maintains this fork of Marty Lamb's Nailgun.",
    // Each JAR can be downloaded on its own, so include the license required by Apache 2.0 §4(a).
    Compile / packageBin / mappings +=
      ((LocalRootProject / baseDirectory).value / "LICENSE.txt") -> "META-INF/LICENSE.txt",
    Compile / packageSrc / mappings +=
      ((LocalRootProject / baseDirectory).value / "LICENSE.txt") -> "META-INF/LICENSE.txt",
    Compile / packageDoc / mappings +=
      ((LocalRootProject / baseDirectory).value / "LICENSE.txt") -> "META-INF/LICENSE.txt",
    javacOptions ++= Seq("--release", "8"),
    libraryDependencies ++= Seq(
      "net.java.dev.jna" % "jna" % "5.12.1" % Provided,
      "net.java.dev.jna" % "jna-platform" % "5.12.1" % Provided,
      "org.mockito" % "mockito-junit-jupiter" % "4.11.0" % Test,
      "net.aichler" % "jupiter-interface" % JupiterKeys.jupiterVersion.value % Test,
      "org.junit.jupiter" % "junit-jupiter-params" % JupiterKeys.junitJupiterVersion.value % Test
    )
  )
