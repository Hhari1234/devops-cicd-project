# Trivy Security Scanning

Trivy 0.77.0 was used for local repository vulnerability/misconfiguration,
secret, and OS-image scans. The completed reports had no HIGH or CRITICAL
findings at the configured threshold. This result is specific to the scanned
files and image at audit time; it is not a guarantee of future safety.

## Jenkins scans

The Jenkinsfile includes:

- `trivy fs` vulnerability and misconfiguration checks at HIGH/CRITICAL with
  unfixed findings ignored.
- A separate secret scan with `.env`, `.env.neon`, `secrets/`, `.git`,
  `target/`, and the unrelated `oracleJdk-27/` tree excluded.
- A Python report sanitizer that archives rule metadata and locations but
  omits matched secret values.
- An OS-only image scan with HIGH/CRITICAL threshold.

The `Jenkinsfile` is present on `main`, and PR #18 corrected the inline
sanitizer by replacing it with a standalone Python script. The main GitHub
Actions workflow has since completed source vulnerability/misconfiguration,
secret, and image scans. Jenkins execution remains unverified because
anonymous Jenkins API access returned HTTP 403; the public `jenkins-5` tag
does not independently verify the stage results.

## Local safe scan example

This command excludes protected local files and writes a report under ignored
build output:

```powershell
Set-Location C:\Users\harir\devops-cicd-project
trivy fs --scanners vuln,misconfig --severity HIGH,CRITICAL --ignore-unfixed `
  --skip-files .env --skip-files .env.neon --skip-dirs .git `
  --skip-dirs secrets --skip-dirs target --skip-dirs oracleJdk-27 `
  --format json --output target\trivy-fs-results.json .
```

The image scan used `--pkg-types os --skip-java-db-update` to avoid Trivy's
approximately 965 MiB first-time Java database download. Maven dependencies
are considered by the filesystem/dependency scan. Do not claim a complete
Java-library image scan from the OS-only image result.

The GitHub Actions workflow scans source on pull requests and scans the Docker
image before its main-branch publishing steps. Main run
[47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500)
passed build, tests/security, image scan, and Docker Hub publication.
