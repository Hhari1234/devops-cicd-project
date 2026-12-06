# Project Architecture

This is the observed repository architecture. The two build-and-publish paths are separate, and the local Kind lab is not automatically deployed from Docker Hub.

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart LR
    Developer["Developer"]
    Source["Java source and Maven files"]
    GitHub["GitHub repository"]
    Actions["GitHub Actions"]
    Maven["Maven build and JUnit"]
    SourceScan["Source and secret scans"]
    ImageBuild["Docker image build"]
    ImageScan["Trivy image scan"]
    Hub["Docker Hub"]
    Jenkins["Jenkins pipeline from main"]
    Agent["SSH Docker agent"]
    JenkinsBuild["Jenkins Docker build"]
    JenkinsScans["Jenkins Trivy scans"]
    LocalImage["Local image build and load"]
    Kind["Kind devops-lab"]
    Helm["Helm devops-api release"]
    Terraform["Terraform plan only"]
    Ansible["Ansible read-only preflight"]
    Host["Local workstation"]
    Exporter["Node Exporter"]
    Prometheus["Prometheus"]
    Grafana["Grafana dashboard"]
    Vercel["Vercel hosted runtime"]
    Neon[("Neon PostgreSQL")]

    Developer -->|"edits"| Source
    Source -->|"commit and push"| GitHub
    GitHub -->|"pull request or main push"| Actions
    Actions -->|"compile and test"| Maven
    Maven -->|"source checks"| SourceScan
    SourceScan -->|"main-only image job"| ImageBuild
    ImageBuild -->|"scan before publish"| ImageScan
    ImageScan -->|"successful main workflow"| Hub
    GitHub -->|"SCM checkout from main"| Jenkins
    Jenkins -->|"pinned SSH host key"| Agent
    Agent -->|"builds image"| JenkinsBuild
    JenkinsBuild -->|"scan before push"| JenkinsScans
    JenkinsScans -->|"push after configured scans"| Hub
    Developer -->|"local build and image load"| LocalImage
    LocalImage -->|"local lab image"| Kind
    Kind -->|"Helm release"| Helm
    Terraform -.->|"plan only; namespace absent"| Kind
    Ansible -.->|"read-only checks"| Host
    Exporter -->|"scrape target"| Prometheus
    Prometheus -->|"PromQL queries"| Grafana
    Vercel -->|"configured database integration"| Neon
```

## Verified boundaries

- The GitHub Actions `docker` job runs only for a successful push to `main`, not a pull request. Run [47639520500](https://github.com/Hhari1234/devops-cicd-project/actions/runs/47639520500) completed all three jobs successfully.
- Jenkins checks out `main`, builds through its SSH Docker agent, scans, and has a Docker Hub push stage. The `jenkins-5` tag exists, but Jenkins' anonymous API returned HTTP 403 during this audit; its run and stage view remain pending authenticated verification.
- The Kind release uses `devops-cicd-project:local`. No automated edge from the Docker Hub image to the Kind deployment is configured.
- Terraform validates locally, but the `devops-iac-lab` namespace is absent and no apply was run. Ansible's default playbook checks the local host and does not deploy the application.
- Prometheus currently scrapes only Node Exporter. The dashboard does not show Kubernetes or application-specific metrics.
- Vercel and Neon are a separate existing hosted integration; neither is a step in the repository's GitHub Actions workflow.

For the application-only component diagrams and inventory, see the [architecture facts](../.github/modernize/assessment/engines/facts/architecture-diagram.md).
