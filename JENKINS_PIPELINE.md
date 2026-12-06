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
6. Scan secrets and write a sanitized report that omits matched values.
7. Scan OS packages in the built image. The Trivy Java DB update is skipped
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
The Jenkins Declarative Pipeline Model Converter also validated the current
Jenkinsfile successfully.

Jenkins build #2 failed before any pipeline stage because `Jenkinsfile` was
missing from `main`. The local Jenkinsfile must be merged through the reviewed
feature-branch PR before an actual Jenkins build is triggered. Once approved
and merged, inspect the real build for JUnit and archive evidence; do not
substitute local validation for Jenkins evidence.
