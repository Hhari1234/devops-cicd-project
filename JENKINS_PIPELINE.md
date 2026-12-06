# Jenkins Pipeline

The repository-root [Jenkinsfile](./Jenkinsfile) targets the `docker-agent`
label, builds and scans the application, and publishes versioned and `latest`
tags to Docker Hub only after all configured scans succeed. It does not
deploy the application.

## Stages

1. Checkout SCM and clear only the job workspace.
2. Verify Java 21, Maven running on Java 21, Docker Engine, and Trivy.
3. Run `mvn -B clean verify` (compile, JUnit, package, and JaCoCo verify
   lifecycle).
4. Build `devops-cicd-project:jenkins-${BUILD_NUMBER}` locally.
5. Scan repository vulnerabilities and misconfiguration at HIGH/CRITICAL.
6. Run a separate secret scan, sanitize its report with an allowlist that
   omits matched values, and remove the raw report before the stage exits.
7. Scan OS packages in the built image after the filesystem and secret scans
   succeed. The Trivy Java DB update is skipped
   because it requires a very large initial download; dependency vulnerability
   checks are performed from the Maven project files.
8. Push the scanned image to `hhmystic/java-devops-app` using the Jenkins
   credential `dockerhub-credentials`, with a `jenkins-${BUILD_NUMBER}` tag
   and `latest`. Login uses standard input and a temporary Docker config
   directory that is removed on exit.
9. Publish JUnit results and archive JaCoCo, build, and sanitized security
   reports.
10. Print the build result and remove only the job workspace.

No runtime container is created by the pipeline, and no Kubernetes deployment
is performed. The Docker Hub push requires a Jenkins Username with password
credential (`dockerhub-credentials`) containing a Docker Hub access token.
Credential presence and the Jenkins stage result were not verified in the
latest audit because anonymous Jenkins API access returned HTTP 403. A
`jenkins-5` Docker Hub tag exists, but does not independently prove a
successful Jenkins stage.

## Verification

The agent-equivalent steps were run in an isolated temporary workspace:
Java/Maven preflight, Maven lifecycle, eight JUnit tests (zero failures),
JaCoCo report, package, and Docker build all succeeded. The temporary
workspace and validation image were removed. This is not a Jenkins build.
The standalone sanitizer passed Python syntax checks, synthetic-secret
redaction checks, and an isolated benign Trivy secret-scan smoke test.
PR #18's GitHub Actions run 47630909392 passed its build, tests, source and
secret scans, sanitizer, and artifact upload; it does not execute this
Jenkins pipeline.
Jenkins build #2 failed before any stage because `Jenkinsfile` was missing
from `main`; PR #17 later added it. Build #3 reached the Trivy Filesystem Scan
and failed on indentation in the inline sanitizer. Merged PR #18 corrected
the sanitizer. The local Jenkins linter endpoint requires authentication, and
anonymous Jenkins API access currently returns 403, so authenticated
verification of the pipeline, JUnit results, archived reports, and push
remains necessary.
