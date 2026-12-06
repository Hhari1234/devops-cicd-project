"""Render genuine, unmodified command-output text files into labeled HTML evidence pages.

This does NOT fabricate output: it only wraps the exact bytes captured from real
read-only commands (terraform/kubectl/helm/trivy) into a monospace evidence card so
Kilo Browser Automation can screenshot them into the repository. Each page states the
exact command and that the text is unmodified command output, not a desktop capture.
"""

import html
import os
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
TEMP = Path(os.environ.get("TEMP", ".")) / "devops_evidence"

SPECS = {
    "terraform-validation": {
        "title": "Terraform validation - genuine command output",
        "command": "terraform fmt -check -recursive  &&  terraform validate",
        "files": ["tf_fmt.txt", "tf_validate.txt"],
        "output": "docs/screenshots/10-terraform/terraform-validation.png",
    },
    "terraform-plan": {
        "title": "Terraform plan (plan-only, no apply) - genuine command output",
        "command": "terraform plan -no-color -input=false",
        "files": ["tf_plan.txt"],
        "output": "docs/screenshots/10-terraform/terraform-plan.png",
    },
    "kubernetes-nodes": {
        "title": "Kubernetes node status - genuine command output",
        "command": "kubectl get nodes -o wide",
        "files": ["k8s_nodes.txt"],
        "output": "docs/screenshots/12-kubernetes/kubernetes-nodes.png",
    },
    "kubernetes-pods": {
        "title": "Kubernetes pod status - genuine command output",
        "command": "kubectl get pods -A",
        "files": ["k8s_pods.txt"],
        "output": "docs/screenshots/12-kubernetes/kubernetes-pods.png",
    },
    "kubernetes-deployments-services": {
        "title": "Kubernetes deployments and services - genuine command output",
        "command": "kubectl get deployments,services -A",
        "files": ["k8s_deploy_svc.txt"],
        "output": "docs/screenshots/12-kubernetes/kubernetes-deployments-services.png",
    },
    "helm-release": {
        "title": "Helm release status - genuine command output",
        "command": "helm list -A",
        "files": ["helm_list.txt"],
        "output": "docs/screenshots/13-helm/helm-release.png",
    },
    "trivy-scan-results": {
        "title": "Trivy configuration scan - genuine command output (no secret values)",
        "command": "trivy config --quiet .",
        "files": ["trivy_config.txt"],
        "output": "docs/screenshots/09-trivy-security/trivy-scan-results.png",
    },
    "grafana-datasource": {
        "title": "Grafana Prometheus datasource - genuine live API output",
        "command": "GET /api/datasources  and  GET /api/datasources/1/health",
        "files": ["grafana_datasources.json"],
        "output": "docs/screenshots/15-grafana/grafana-datasource.png",
    },
}

PAGE = """<!doctype html>
<html lang="en"><head><meta charset="utf-8">
<title>{title}</title>
<style>
  body {{ margin:0; background:#0d1117; color:#c9d1d9;
         font-family:"Cascadia Mono","Consolas",monospace; }}
  .bar {{ background:#161b22; border-bottom:1px solid #30363d;
          padding:10px 16px; }}
  .cmd {{ color:#58a6ff; font-size:15px; }}
  .note {{ color:#8b949e; font-size:12px; margin-top:4px; }}
  pre {{ margin:0; padding:16px; font-size:14px; line-height:1.45;
         white-space:pre-wrap; word-break:break-word; }}
</style></head>
<body>
  <div class="bar">
    <div class="cmd">$ {command}</div>
    <div class="note">{title} &middot; unmodified read-only output &middot; not a desktop screenshot</div>
  </div>
  <pre>{body}</pre>
</body></html>
"""


def build(name, spec):
    parts = []
    for fname in spec["files"]:
        text = (TEMP / fname).read_text(encoding="utf-8", errors="replace")
        parts.append(text.rstrip("\n"))
    body = html.escape("\n\n".join(parts))
    page = PAGE.format(
        title=html.escape(spec["title"]),
        command=html.escape(spec["command"]),
        body=body,
    )
    out = TEMP / f"{name}.html"
    out.write_text(page, encoding="utf-8")
    return out


def main():
    names = sys.argv[1:] or list(SPECS)
    for name in names:
        out = build(name, SPECS[name])
        print(f"HTML {name}: {out}")


if __name__ == "__main__":
    main()