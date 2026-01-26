@echo off
echo Creating E-Commerce Fraud Detection Project...
echo.

REM Create directory structure
mkdir spark-streaming\src\main\scala\com\fraud\detection\models
mkdir spark-streaming\src\main\scala\com\fraud\detection\algorithms
mkdir spark-streaming\src\test\scala\com\fraud\detection
mkdir spark-streaming\project
mkdir docs
mkdir scripts

REM Create .gitignore
(
echo # Compiled files
echo *.class
echo *.jar
echo target/
echo project/target/
echo .idea/
echo *.iml
) > .gitignore

REM Create README.md
(
echo # E-Commerce Real-Time Fraud Detection Pipeline
echo.
echo Real-time fraud detection system processing 100K+ transactions per hour.
echo.
echo ## Tech Stack
echo - Scala 2.12
echo - Apache Spark 3.5
echo - Apache Kafka 3.6
) > README.md

REM Create LICENSE
(
echo MIT License
echo.
echo Copyright ^(c^) 2026 Vikas
) > LICENSE

REM Create build.sbt
(
echo name := "fraud-detection-streaming"
echo version := "1.0.0"
echo scalaVersion := "2.12.18"
) > spark-streaming\build.sbt

REM Create build.properties
echo sbt.version=1.9.7 > spark-streaming\project\build.properties

REM Create plugins.sbt
echo addSbtPlugin^("com.eed3si9n" %% "sbt-assembly" %% "2.1.5"^) > spark-streaming\project\plugins.sbt

echo.
echo ✓ Project structure created!
echo.
echo Now run: git add .
echo Then run: git commit -m "Initial commit"
echo.
pause