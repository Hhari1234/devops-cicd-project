# Technology Explanation

| Technology | What it does here | Verified integration | Limitation or status |
|---|---|---|---|
| Java 21 | Implements the HTTP application | JDK `HttpServer` in `App.java`; Maven build succeeds | No Spring Boot, ORM, or separate service/repository classes |
| Maven | Compiles, tests, packages the shaded JAR, and runs JaCoCo | `mvn -B verify` passed | Shade plugin reports overlapping resources; build still succeeds |
| JUnit 5 | Verifies application and port behavior | 8 tests passed | No live database integration test in this test suite |
| JaCoCo | Measures JVM test coverage | 23/66 lines; 2/12 branches covered | Coverage is limited and should not be represented as full behavior coverage |
| Docker | Packages the Java runtime in a two-stage image | Main GitHub Actions image job passed | The existing Compose API container is stopped |
| Docker Compose | Defines local PostgreSQL and Java API services | PostgreSQL is healthy; names and volumes preserved | `compose-java-api` is `Exited (127)`; no recreation was attempted |
| GitHub Actions | Builds/tests PRs and builds/scans/publishes on successful `main` pushes | Main run 47639520500 passed all three jobs | Its main-only Docker job does not run on PRs |
| Jenkins | SCM pipeline with an SSH Docker agent | Docker Hub tag `jenkins-5` exists | Jenkins API is not anonymously readable (403); stage-view screenshot pending |
| Trivy | Scans source, secrets, and container images | The latest main workflow completed all scan gates | Jenkins stage logs were not directly available in this audit |
| Docker Hub | Stores CI-published images | `latest` and main-SHA tags share the verified digest | Only `linux/amd64` was reported for these tags |
| Terraform | Exercises local data and an optional Kubernetes namespace resource | Formatting and validation pass | No apply; target namespace is absent |
| Ansible | Performs local tool/file preflight checks | Syntax and safe check-mode pass | It is not an application deployment playbook |
| Kind | Runs the local Kubernetes development cluster | Node Ready; API readiness `ok` | Control-plane restart counts are elevated; resource cap is unchanged |
| Helm | Renders and manages the local API release | `helm lint` passed; current release is 1/1 | The API uses a local image tag; database is not deployed to Kind |
| Prometheus | Scrapes Node Exporter every 15 seconds | One active target, `node-exporter:9100`, is up | No Kubernetes or application metrics are scraped |
| Grafana | Displays Prometheus data | Automated 11-panel dashboard loads | Host metrics describe the Docker Desktop Linux VM, not native Windows |
| Vercel and Neon | Existing hosted runtime and PostgreSQL integration | Configuration support exists in the source and past docs | This audit did not read credentials or test a production DB connection |
| AWS CLI and LocalStack | Offline infrastructure practice | AWS CLI skeleton commands are documented | No AWS calls/resources; LocalStack is not running |

For actual component relationships, see the [architecture diagrams](PROJECT_ARCHITECTURE.md) and [application architecture facts](../.github/modernize/assessment/engines/facts/architecture-diagram.md).
