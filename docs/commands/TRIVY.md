# Trivy

**What it does:** Trivy scans filesystems, configs, and images for vulnerabilities, misconfigurations, and secrets. **Why here:** it is the security scanner in CI and Jenkins. **Shell:** Windows PowerShell.

Trivy 0.77.0 is installed locally. The Jenkins pipeline uses three distinct checks: filesystem vulnerability/misconfiguration, filesystem secret scan, and image vulnerability scan.

## Verify the CLI and sanitizer syntax

```powershell
trivy --version
python -m py_compile scripts\sanitize_trivy_secrets.py
```

## Filesystem vulnerability and configuration scan

```powershell
trivy fs --scanners vuln,misconfig --severity HIGH,CRITICAL --ignore-unfixed --skip-files .env --skip-files .env.neon --skip-dirs .git --skip-dirs secrets --skip-dirs target --skip-dirs oracleJdk-27 --format json --output trivy-fs-results.json --exit-code 1 .
```

## Secret scan handling

Keep the secret scan separate. Write its raw JSON report to a restricted temporary file, sanitize it with [`sanitize_trivy_secrets.py`](../../scripts/sanitize_trivy_secrets.py), and delete the raw file whether the scan succeeds or fails. The Jenkinsfile implements this sequence. Never print the raw report or secret values; archive only the sanitized report.

## Image scan

```powershell
trivy image --scanners vuln --pkg-types os --skip-java-db-update --severity HIGH,CRITICAL --ignore-unfixed --format json --output trivy-image-results.json --exit-code 1 devops-cicd-project:local
```

This image command is a reference. Run it only against a locally built image when authorized. Do not weaken severity thresholds or disable scans to obtain a passing screenshot.
