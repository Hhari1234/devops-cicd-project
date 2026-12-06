# Docker Hub

**What it does:** Docker Hub is a hosted container registry that stores and distributes Docker images by tag and digest.

**Why in this project:** GitHub Actions publishes the built Java API image to [`hhmystic/java-devops-app`](https://hub.docker.com/r/hhmystic/java-devops-app) after the image scan passes. Jenkins uses a separate `jenkins-<build-number>` tag path.

**Shell:** Windows PowerShell.

**Install / version check:**

```powershell
docker version
```

Expected: Client and Server version blocks.

## Read public manifest metadata (safe)

```powershell
docker buildx imagetools inspect hhmystic/java-devops-app:latest
```

Expected: a manifest listing with `Platform: linux/amd64` and a `Digest: sha256:...`. At this verification the public `latest` image was `linux/amd64` with manifest digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`. Registry tags can move; verify the digest again when taking a dated screenshot. See [`dockerhub-published-image.png`](../screenshots/08-dockerhub/dockerhub-published-image.png) and [`dockerhub-tags.png`](../screenshots/08-dockerhub/dockerhub-tags.png).

## Troubleshooting

- `unauthorized` / `pull access denied` — the repository or tag is private or misspelled.
- `no such host` — no network/DNS; retry.
- Manifest list shows multiple platforms — inspect `--raw` for the exact digest.

## Workflow connection and safety

GitHub Actions publishes the SHA and `latest` tags only after the image scan passes; a tag's existence alone does not establish which pipeline published it. Do not run `docker login` with a literal password/token. Use the configured CI credential store or `--password-stdin` in a protected interactive environment. Never capture credential input or credential settings.