import Dependencies._

ThisBuild / scalaVersion     := "2.13.18"
ThisBuild / version          := "0.1.0-SNAPSHOT"
ThisBuild / organization     := "com.fern"
ThisBuild / organizationName := "cachecolvermelho"

lazy val root = (project in file("."))
  .settings(
    name := "fern",

    libraryDependencies ++= Seq(
      // Apache Pekko (Actors)
      "org.apache.pekko" %% "pekko-actor-typed" % "1.4.0",
      "org.apache.pekko" %% "pekko-slf4j"        % "1.4.0",

      // Logging
      "ch.qos.logback" % "logback-classic" % "1.4.14",

      // JDA (Discord)
      "net.dv8tion" % "JDA" % "5.0.0-beta.24",

      "io.circe" %% "circe-parser" % "0.14.6"

    )
  )