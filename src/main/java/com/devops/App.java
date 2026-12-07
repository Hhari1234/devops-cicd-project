
package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.lang.management.GarbageCollectorMXBean;
import java.lang.management.ManagementFactory;
import java.lang.management.MemoryMXBean;
import java.lang.management.RuntimeMXBean;
import java.lang.management.ThreadMXBean;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Map;
import java.util.Properties;
import java.util.concurrent.atomic.AtomicLong;

public class App {

    private final AtomicLong requestCount = new AtomicLong(0);
    private final AtomicLong errorCount = new AtomicLong(0);
    private static final double[] LATENCY_BUCKETS = {0.005, 0.01, 0.025, 0.05, 0.1, 0.25, 0.5, 1.0, 2.5, 5.0, 10.0};
    private final java.util.concurrent.atomic.AtomicLongArray latencyBuckets = new java.util.concurrent.atomic.AtomicLongArray(LATENCY_BUCKETS.length + 1);
    private final java.util.concurrent.atomic.AtomicReference<Double> latencySum = new java.util.concurrent.atomic.AtomicReference<>(0.0);
    private final AtomicLong latencyCount = new AtomicLong(0);
    private final long startedAtMillis = System.currentTimeMillis();

    public String greet(String name) {
        return "Hello, " + name + "! Welcome to DevOps CI/CD.";
    }

    private String getDatabaseInfo() {

        String host = System.getenv().getOrDefault("DB_HOST", "localhost");
        String port = System.getenv().getOrDefault("DB_PORT", "5432");
        String database = System.getenv().getOrDefault("DB_NAME", "devopsdb");
        String username = System.getenv().getOrDefault("DB_USER", "devops");

        String passwordFile = System.getenv("DB_PASSWORD_FILE");
        String password;

        try {
            if (passwordFile != null && !passwordFile.isBlank()) {
                password = Files.readString(Path.of(passwordFile)).trim();
            } else {
                password = System.getenv().getOrDefault("DB_PASSWORD", "");
            }
        } catch (IOException e) {
            return "Database secret file could not be read.";
        }

        String url = "jdbc:postgresql://" + host + ":" + port + "/" + database;
        Properties connectionProperties = new Properties();
        connectionProperties.setProperty("user", username);
        connectionProperties.setProperty("password", password);

        String sslMode = System.getenv("DB_SSLMODE");
        if (sslMode != null && !sslMode.isBlank()) {
            connectionProperties.setProperty("sslmode", sslMode);
        }

        try (Connection connection =
                 DriverManager.getConnection(url, connectionProperties);
             Statement statement = connection.createStatement();
             ResultSet resultSet =
                 statement.executeQuery("SELECT COUNT(*) FROM employees")) {

            resultSet.next();

            return "Database connected successfully! Employee count: "
                + resultSet.getInt(1);

        } catch (Exception e) {
            return "Database connection failed: " + e.getMessage();
        }
    }

    public HttpServer startServer(int port) throws IOException {

        App app = this;

        HttpServer server = HttpServer.create(
            new InetSocketAddress("0.0.0.0", port), 0
        );

        server.createContext("/", exchange -> {

            if (!exchange.getRequestURI().getPath().equals("/")) {
                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }

            long requestStart = System.nanoTime();
            app.requestCount.incrementAndGet();

            String response = app.greet("Hariraj")
                + " Welcome to Java HTTP Server.";

            byte[] responseBytes =
                response.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8"
            );

            exchange.sendResponseHeaders(200, responseBytes.length);

            try (OutputStream output = exchange.getResponseBody()) {
                output.write(responseBytes);
            }
            double dur = (System.nanoTime() - requestStart) / 1_000_000_000.0;
            app.latencySum.set(app.latencySum.get() + dur);
            app.latencyCount.incrementAndGet();
            for (int i = 0; i < LATENCY_BUCKETS.length; i++) {
                if (dur <= LATENCY_BUCKETS[i]) {
                    app.latencyBuckets.incrementAndGet(i);
                    break;
                }
            }
            app.latencyBuckets.incrementAndGet(LATENCY_BUCKETS.length);
        });

        server.createContext("/db", exchange -> {

            String response = app.getDatabaseInfo();

            byte[] responseBytes =
                response.getBytes(StandardCharsets.UTF_8);

            exchange.getResponseHeaders().set(
                "Content-Type", "text/plain; charset=UTF-8"
            );

            int status = response.startsWith("Database connected")
                ? 200 : 503;

            if (status != 200) {
                app.errorCount.incrementAndGet();
            }

            exchange.sendResponseHeaders(status, responseBytes.length);

            try (OutputStream output = exchange.getResponseBody()) {
                output.write(responseBytes);
            }
        });

        server.createContext("/health", exchange -> {
            byte[] body = "OK".getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; charset=UTF-8");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(body);
            }
        });

        server.createContext("/metrics", exchange -> {
            MemoryMXBean memory = ManagementFactory.getMemoryMXBean();
            ThreadMXBean threads = ManagementFactory.getThreadMXBean();
            RuntimeMXBean runtime = ManagementFactory.getRuntimeMXBean();

            StringBuilder metrics = new StringBuilder();
            metrics.append("# HELP http_requests_total Total HTTP requests served on /\n");
            metrics.append("# TYPE http_requests_total counter\n");
            metrics.append("http_requests_total ").append(requestCount.get()).append("\n\n");

            metrics.append("# HELP http_errors_total Total HTTP error responses (non-2xx)\n");
            metrics.append("# TYPE http_errors_total counter\n");
            metrics.append("http_errors_total ").append(errorCount.get()).append("\n\n");

            metrics.append("# HELP http_request_duration_seconds Request duration for / in seconds\n");
            metrics.append("# TYPE http_request_duration_seconds histogram\n");
            long cumulative = 0;
            for (int i = 0; i < LATENCY_BUCKETS.length; i++) {
                cumulative += latencyBuckets.get(i);
                metrics.append("http_request_duration_seconds_bucket{le=\"").append(LATENCY_BUCKETS[i]).append("\"} ").append(cumulative).append("\n");
            }
            cumulative += latencyBuckets.get(LATENCY_BUCKETS.length);
            metrics.append("http_request_duration_seconds_bucket{le=\"+Inf\"} ").append(cumulative).append("\n");
            metrics.append("http_request_duration_seconds_sum ").append(latencySum.get()).append("\n");
            metrics.append("http_request_duration_seconds_count ").append(latencyCount.get()).append("\n\n");

            metrics.append("# HELP jvm_memory_used_bytes JVM memory currently used\n");
            metrics.append("# TYPE jvm_memory_used_bytes gauge\n");
            metrics.append("jvm_memory_used_bytes{area=\"heap\"} ")
                .append(memory.getHeapMemoryUsage().getUsed()).append("\n");
            metrics.append("jvm_memory_used_bytes{area=\"nonheap\"} ")
                .append(memory.getNonHeapMemoryUsage().getUsed()).append("\n\n");

            metrics.append("# HELP jvm_threads_live_threads Number of live threads\n");
            metrics.append("# TYPE jvm_threads_live_threads gauge\n");
            metrics.append("jvm_threads_live_threads ").append(threads.getThreadCount()).append("\n\n");

            metrics.append("# HELP process_uptime_seconds Process uptime in seconds\n");
            metrics.append("# TYPE process_uptime_seconds gauge\n");
            metrics.append("process_uptime_seconds ")
                .append(runtime.getUptime() / 1000.0).append("\n");

            byte[] body = metrics.toString().getBytes(StandardCharsets.UTF_8);
            exchange.getResponseHeaders().set("Content-Type", "text/plain; version=0.0.4; charset=utf-8");
            exchange.sendResponseHeaders(200, body.length);
            try (OutputStream output = exchange.getResponseBody()) {
                output.write(body);
            }
        });

        server.start();
        return server;
    }

    static int resolvePort(Map<String, String> environment) {
        String port = environment.getOrDefault(
            "PORT",
            environment.getOrDefault("SERVER_PORT", "8080")
        );
        return Integer.parseInt(port);
    }

    public static void main(String[] args) throws IOException {

        int port = resolvePort(System.getenv());

        App app = new App();
        app.startServer(port);

        System.out.println("Java HTTP Server running on port " + port);
    }
}
