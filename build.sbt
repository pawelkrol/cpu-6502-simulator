lazy val root = (project in file(".")).settings(
  javaOptions += "-Xmx1G",
  name := "cpu-6502-simulator",
  scalaVersion := "3.10.1",
  scalacOptions ++= Seq("-deprecation", "-feature", "-unchecked"),
  version := "1.0.1-SNAPSHOT",
)

libraryDependencies ++= Seq(
  "ch.qos.logback" % "logback-classic" % "1.6.10",
  "com.github.scopt" %% "scopt" % "4.2.0",
  "com.typesafe.scala-logging" %% "scala-logging" % "3.9.5",
  "org.scalatest" %% "scalatest" % "3.2.20" % "test",
  "org.scalactic" %% "scalactic" % "3.2.20" % "test",
)

// Disable using the Scala version in output paths and artifacts:
crossPaths := false

maxErrors := 1

Test / publishArtifact := false

ThisBuild / organization := "com.github.pawelkrol"
ThisBuild / organizationName := "Pawel Krol"
ThisBuild / organizationHomepage := Some(url("https://github.com/pawelkrol"))

ThisBuild / scmInfo := Some(
  ScmInfo(
    url("https://github.com/pawelkrol/cpu-6502-simulator"),
    "scm:git@github.com:pawelkrol/cpu-6502-simulator.git",
  )
)
ThisBuild / developers := List(
  Developer(
    id = "pawelkrol",
    name = "Pawel Krol",
    email = "djgruby@gmail.com",
    url = url("https://github.com/pawelkrol"),
  )
)

ThisBuild / description := "A complete MOS 6502 CPU simulator."
ThisBuild / licenses := List(
  "Apache License, Version 2.0" -> url("https://www.apache.org/licenses/LICENSE-2.0.txt"),
)
ThisBuild / homepage := Some(url("https://github.com/pawelkrol/cpu-6502-simulator"))

// Remove all additional repository other than Maven Central from POM:
ThisBuild / pomIncludeRepository := { _ => false }
ThisBuild / publishMavenStyle := true

// New setting for the Central Portal:
ThisBuild / publishTo := {
  val centralSnapshots = "https://central.sonatype.com/repository/maven-snapshots/"
  if (isSnapshot.value)
    Some("central-snapshots" at centralSnapshots)
  else
    localStaging.value
}

ThisBuild / versionScheme := Some("early-semver")

enablePlugins(SbtProguard)

Proguard / proguardFilteredInputs ++= ProguardOptions.noFilter((Compile / packageBin).value)

Proguard / proguardInputs := (Compile / dependencyClasspath).value.files

Proguard / proguardMergeStrategies += ProguardMerge.discard("META-INF/INDEX.LIST")
Proguard / proguardMergeStrategies += ProguardMerge.discard("**.tasty")
Proguard / proguardMergeStrategies += ProguardMerge.first("META-INF/services/**")

Proguard / proguardOptions += ProguardOptions.keepMain("com.github.pawelkrol.CPU6502.Application")
Proguard / proguardOptions += ProguardOptions.mappingsFile("mappings.txt")
Proguard / proguardOptions += ProguardConf.cpu6502Simulator

Proguard / proguardVersion := "7.10.0"
