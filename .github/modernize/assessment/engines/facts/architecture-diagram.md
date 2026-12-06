# Architecture Diagram

This diagram describes the actual Java HTTP application and its configured database targets. The application is a small JDK HTTP server, not a Spring application with separate controller, service, and repository classes.

## Application Architecture

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart TD
    subgraph Client["Client Layer"]
        HttpClient["HTTP client"]
    end
    subgraph Runtime["Java Runtime"]
        HttpServer["JDK HttpServer"]
        AppCode["Java application"]
        RouteLogic["Root and database routes"]
        JdbcDriver["PostgreSQL JDBC"]
    end
    subgraph LocalData["Local Data"]
        ComposePostgres[("Compose PostgreSQL")]
    end
    subgraph HostedData["Hosted Runtime"]
        VercelRuntime["Vercel runtime"]
        NeonDatabase[("Neon PostgreSQL")]
    end

    HttpClient -->|"HTTP request"| HttpServer
    HttpServer -->|"dispatches request"| AppCode
    AppCode -->|"handles routes"| RouteLogic
    RouteLogic -->|"database count query"| JdbcDriver
    JdbcDriver -->|"SQL over configured JDBC URL"| ComposePostgres
    VercelRuntime -->|"runs configured Java application"| AppCode
    JdbcDriver -->|"SSL when DB_SSLMODE is set"| NeonDatabase
```

### Technology Stack Summary

| Layer | Technology | Version | Purpose |
|---|---|---:|---|
| Application | Java | 21 | HTTP server and runtime configuration |
| HTTP | JDK `HttpServer` | JDK 21 | Serves `/` and `/db` |
| Database access | PostgreSQL JDBC | 42.7.12 in `pom.xml` | Executes a read-only employee-count query |
| Local database | PostgreSQL | 16 Alpine in Compose | Local `employees` table target |
| Hosted runtime/database | Vercel and Neon | External services | Existing deployment and PostgreSQL integration, configured by environment |

### Data Storage & External Services

The `/db` handler reads connection settings from environment variables, reads a password from `DB_PASSWORD_FILE` when configured, and executes `SELECT COUNT(*) FROM employees` through JDBC. Local Compose defines PostgreSQL and a Java API, but the API container was observed stopped (`Exited (127)`); PostgreSQL was healthy. Vercel and Neon are a separate hosted integration. Their credentials were not read, and this documentation run did not test a production database connection.

### Key Architectural Decisions

- The application and HTTP routes are implemented in one `App.java`; no ORM, entity/model class, service layer, or repository abstraction is present.
- Runtime port resolution prefers `PORT`, falls back to `SERVER_PORT`, then uses `8080`; optional `DB_SSLMODE` supports the hosted PostgreSQL connection.
- Database access is a direct JDBC read-only count query; the application does not implement employee CRUD endpoints.

## Component Relationships

<!-- mermaid-checked: no \n, no em-dash/en-dash, no {} in labels, subgraphs are id["label"], arrows are -->|"label"|, all subgraphs closed by end, ids unique -->
```mermaid
flowchart LR
    subgraph HttpLayer["HTTP Layer"]
        cRoot["Root route"]
        cDb["Database route"]
    end
    subgraph AppLayer["Application Logic"]
        cApp["App.java"]
        cGreeting["Greeting response"]
        cDbInfo["Database info response"]
    end
    subgraph DataLayer["Data Access"]
        cJdbc["JDBC DriverManager"]
        cDatabase[("PostgreSQL employees table")]
    end

    cRoot -->|"calls"| cApp
    cApp -->|"returns greeting"| cGreeting
    cDb -->|"calls"| cApp
    cApp -->|"runs read-only count"| cDbInfo
    cDbInfo -->|"connects"| cJdbc
    cJdbc -->|"executes SQL"| cDatabase
```

### Component Inventory

| Component | Layer | Type | Responsibility |
|---|---|---|---|
| `App.startServer` | HTTP | JDK server setup | Registers the root and database route handlers |
| Root route | HTTP | Handler lambda | Returns the greeting text and a 404 for unknown paths |
| Database route | HTTP | Handler lambda | Returns database connection status and employee count |
| `App.getDatabaseInfo` | Application/data access | Method in `App` | Resolves environment settings and runs JDBC SQL |
| `App.resolvePort` | Runtime configuration | Static method | Applies `PORT`, `SERVER_PORT`, and default precedence |
| `AppTest` | Verification | JUnit 5 test class | Tests greeting, port precedence, HTTP response, and 404 behavior |
