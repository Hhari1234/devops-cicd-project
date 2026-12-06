# Java Application

The application entry point is [`App.java`](../../src/main/java/com/devops/App.java). It uses the JDK `HttpServer` directly: `/` returns a greeting, `/db` performs a read-only PostgreSQL employee-count query, and unknown paths return 404. Port selection is `PORT`, then `SERVER_PORT`, then `8080`.

The database settings are read from environment variables. A password file is preferred when `DB_PASSWORD_FILE` is set; `DB_SSLMODE` is optional. Database access lives in the same class as the route setup. There are no separate model/entity, REST controller, service, or repository classes; do not imply those layers exist.

The historical change in commit `7890f2b` added port precedence and JDBC SSL configuration. See the [end-to-end code flow](../END_TO_END_CODE_FLOW.md).
