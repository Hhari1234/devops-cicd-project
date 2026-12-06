# GitHub Actions

**What it does:** GitHub Actions runs automated workflows on GitHub-hosted runners. **Why here:** it is the primary CI/CD pipeline (build, test, scan, Docker publish). **Shell:** Windows PowerShell (for `gh` CLI examples).

Workflow definition: [`.github/workflows/ci.yml`](../../.github/workflows/ci.yml). Pull requests run build, tests, and source security checks. The Docker image scan and publish job is restricted to pushes on `main`.

## Inspect recent runs

```powershell
gh run list --repo Hhari1234/devops-cicd-project --workflow ci.yml --limit 10
gh run view 47642492346 --repo Hhari1234/devops-cicd-project
```

Latest verified main run `47642492346` used head `384c01e`. Build, test/source security, and image scan/publish jobs succeeded. Its secret-report sanitization step ran before artifact upload. The Docker job is not expected to run on PR events.

## Inspect workflow definition

```powershell
Get-Content .github\workflows\ci.yml
```

Review only; do not paste secret values into terminal commands or documentation. GitHub Actions receives Docker Hub credentials through configured Actions secrets.

## Security behavior

- Vulnerability/misconfiguration scanning and secret scanning are separate steps.
- The raw secret report is sanitized before artifact upload and removed from the runner.
- The image is scanned before login and push.
- Never download or print a raw secret report. Use GitHub's sanitized artifact only.
