# devops-cicd-project
Hands-on Java CI/CD project using Maven and GitHub Actions

## Java API runtime configuration

The API listens on `PORT` when set, then falls back to `SERVER_PORT`, and
defaults to `8080`. For Neon PostgreSQL, set `DB_SSLMODE=require` along with
the existing `DB_HOST`, `DB_PORT`, `DB_NAME`, `DB_USER`, and `DB_PASSWORD`
environment variables. Local Docker Compose can continue using
`SERVER_PORT` and `DB_PASSWORD_FILE`.
