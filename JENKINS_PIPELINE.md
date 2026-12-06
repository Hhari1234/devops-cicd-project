# Jenkins Pipeline

The repository-root [Jenkinsfile](./Jenkinsfile) targets the `docker-agent`
label and intentionally builds and scans without publishing an image or
deploying to production.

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
8. Publish JUnit results and archive JaCoCo, build, and security reports.
9. Print the build result and remove only the job workspace.

The image is not pushed to Docker Hub, no runtime container is created by the
pipeline, and no deployment is performed. The generated local image remains
on the agent after the build.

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
and failed on indentation in the inline sanitizer. The correction is proposed
in [PR #18](https://github.com/Hhari1234/devops-cicd-project/pull/18). The
local Jenkins linter endpoint requires authentication, so a real Jenkins run
after review and merge remains necessary to verify the updated pipeline,
JUnit results, and archived reports.
