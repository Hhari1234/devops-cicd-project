## SBOM and image tagging (Jenkins)

- Resolve Image Tag stage runs \git rev-parse HEAD\ and stores \IMAGE_SHA\.
- Generate SBOM stage produces \sbom.spdx.json\ (anchore/syft) when available; absent locally it is marked implemented-but-not-executed.
- Images are pushed with tags \${IMAGE_SHA}\ and \latest\; archive includes \sbom.spdx.json\.
- Rollback: redeploy the previous \${IMAGE_SHA}\ tag via Helm \--set image.tag=<sha>\.
