# Maven Build

[`pom.xml`](../../pom.xml) targets Java 21, uses PostgreSQL JDBC, and configures the compiler, Surefire, JAR, Shade, and JaCoCo plugins. The shaded JAR has `com.devops.App` as its main class. JaCoCo prepares an agent and generates a report during `verify`.

Verified on 2026-12-06 with `mvn -B verify`: `BUILD SUCCESS`. Maven emitted a non-fatal Shade warning about overlapping dependency resources. See the [Maven guide](../../DEVOPS_IMPLEMENTATION_GUIDE.md#java-build-and-coverage-powershell).
