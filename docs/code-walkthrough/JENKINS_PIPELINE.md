# Jenkins Pipeline

[`Jenkinsfile`](../../Jenkinsfile) checks out the configured `main` branch on the `docker-agent`, verifies Java/Maven/Docker/Trivy, runs Maven, builds an image, runs filesystem and separate secret scans, scans the image, and then pushes to Docker Hub. Its post section publishes JUnit and archives JaCoCo and sanitized scan reports.

The public Docker Hub tag `jenkins-5` exists. Jenkins' anonymous API returned HTTP 403 during this audit, so the exact build result and stage view were not directly verified and their screenshots remain pending. Do not equate an image tag with a verified successful build page. See the existing [Jenkins pipeline guide](../../JENKINS_PIPELINE.md).
