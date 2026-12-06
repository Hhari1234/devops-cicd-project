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

The Jenkins pipeline has not run as a Jenkins build because its `Jenkinsfile`
is not on the configured `main` branch. The current workflow changes split
source vulnerability/misconfiguration scans from secret scans, sanitize the
secret report before artifact upload, and remove the raw report from the
runner. The pull-request workflow has not yet run against these changes.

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
image before its main-branch publishing steps. PR #17 run
[47628331139](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47628331139)
passed the build, Maven tests, source scan, secret scan, sanitizer, and report
upload. Its main-only Docker image scan/publish job was skipped as intended.
The run reported non-fatal deprecation warnings for existing GitHub Actions
versions; those warnings did not fail the checks.
