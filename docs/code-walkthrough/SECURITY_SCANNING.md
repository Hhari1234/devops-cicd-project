# Security Scanning

[`ci.yml`](../../.github/workflows/ci.yml) keeps Trivy source vulnerability/misconfiguration scanning separate from the secret scan. The raw secret report is sanitized by [`sanitize_trivy_secrets.py`](../../scripts/sanitize_trivy_secrets.py), which copies only allowlisted metadata and omits matched values. The workflow removes the raw report before uploading artifacts. The main-only Docker job scans the built image before login and push.

Run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500) completed the source, secret, and image scan steps and passed the configured finding gates. This is a result for that run, not a guarantee of future images. Jenkins scan execution is not independently verified in this documentation task.
