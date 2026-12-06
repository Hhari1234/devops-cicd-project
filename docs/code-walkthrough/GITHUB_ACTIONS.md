# GitHub Actions

The workflow [`ci.yml`](../../.github/workflows/ci.yml) runs for pushes to `main`, pull requests targeting `main`, and manual dispatch. The build job compiles and packages the JAR. The dependent test job runs `mvn clean verify`, source vulnerability/misconfiguration scans, a separate secret scan, sanitization, and artifact upload. The Docker job is limited to successful main pushes; it builds, scans, and publishes the image.

Main run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500) completed all three jobs successfully, including Docker Hub publication. Its Docker image job was not a Kubernetes deployment.
