# Java, Maven, JUnit, and JaCoCo

**What it does:** Java is the language; Maven builds; JUnit tests; JaCoCo measures coverage. **Why here:** they build and test the application in CI. **Shell:** Windows PowerShell.

## Inspect tool versions

```powershell
java -version
javac -version
mvn -version
```

The project targets Java 21. JUnit 5.11.4 and JaCoCo 0.8.14 are configured in [`pom.xml`](../../pom.xml).

## Build and test

```powershell
mvn -B verify
```

`verify` compiles, runs the JUnit suite, packages the application, and creates the JaCoCo report at `target/site/jacoco/index.html`. Verified locally: build success; 8 tests, 0 failures, 0 errors, 0 skipped; 23/66 lines and 2/12 branches covered.

`mvn -B clean verify` also removes the existing `target` directory before building. Use `clean` only when intentionally regenerating artifacts.

## Focus a test run

```powershell
mvn -B -Dtest=AppTest test
```

Surefire XML reports are written under `target/surefire-reports/`. Do not treat a generated report as a screenshot; save a real terminal or report-window capture separately.

## Application JAR

```powershell
mvn -B package
Get-ChildItem target\devops-cicd-project-1.0-SNAPSHOT.jar
```

The shaded JAR has `com.devops.App` as its main class. Maven Shade emits nonfatal overlapping-class/resource warnings in this project; they did not fail verification.
