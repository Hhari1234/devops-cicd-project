# Docker Hub

Published repository: [hhmystic/java-devops-app](https://hub.docker.com/r/hhmystic/java-devops-app).

## Read public manifest metadata

```powershell
docker buildx imagetools inspect hhmystic/java-devops-app:latest
```

At this verification the public `latest` image was `linux/amd64` with manifest digest `sha256:0f80a2b37921226405b4a57d6fba9e02e2ad08b84f97d2eca9e9e6e3547a6007`. Registry tags can move; verify the digest again when taking a dated screenshot.

## Publication boundary

GitHub Actions publishes the SHA and `latest` tags only after the image scan passes. Jenkins uses a separate `jenkins-<build-number>` tag path. A tag's existence alone does not establish which pipeline published it.

Do not run `docker login` with a literal password/token. Use the configured CI credential store or `--password-stdin` in a protected interactive environment. Never capture credential input or credential settings.
