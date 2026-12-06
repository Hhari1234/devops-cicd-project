# Git and GitHub

**What it does:** Git is version control; GitHub hosts the repository and CI. **Why here:** it is the source and trigger for the pipeline. **Shell:** Windows PowerShell.

## Review local state

```powershell
git branch --show-current
git status --short
git --no-pager log -5 --oneline
```

Keep the pre-existing untracked `DevOps_VSCode_Audit.txt` and `oracleJdk-27/` untouched and unstaged. Do not use `git add -A` for this repository.

## Update and branch from main

```powershell
git fetch origin
git switch -c feature/your-change origin/main
```

Choose a new branch name and confirm the current branch before editing. Never push directly to `main`.

## Inspect a pull request or run

```powershell
gh pr view 21 --repo Hhari1234/devops-cicd-project
gh run list --repo Hhari1234/devops-cicd-project --limit 10
gh run view 47642492346 --repo Hhari1234/devops-cicd-project
```

## Stage and commit explicitly

```powershell
git add docs\PROJECT_EVIDENCE.md docs\commands
git diff --cached --check
git diff --cached --stat
git commit -m "Document verified DevOps evidence"
```

Include `Co-authored-by: Copilot <223556219+Copilot@users.noreply.github.com>` in the commit message trailer unless the user asks otherwise. Push only the feature branch and create a PR targeting `main`; never auto-merge.
