ThisBuild / organization := "org.jetbrains.scala"

ThisBuild / description :=
  "JetBrains' Nailgun server fork for the Compile Server in the IntelliJ Scala Plugin."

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
    javacOptions ++= Seq("--release", "8"),
    libraryDependencies ++= Seq(
      "net.java.dev.jna" % "jna" % "5.12.1" % Provided,
      "net.java.dev.jna" % "jna-platform" % "5.12.1" % Provided,
      "org.mockito" % "mockito-junit-jupiter" % "4.11.0" % Test,
      "net.aichler" % "jupiter-interface" % JupiterKeys.jupiterVersion.value % Test,
      "org.junit.jupiter" % "junit-jupiter-params" % JupiterKeys.junitJupiterVersion.value % Test
    )
  )
