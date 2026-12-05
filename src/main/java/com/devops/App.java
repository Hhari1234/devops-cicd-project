
package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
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

public class App {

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

            exchange.sendResponseHeaders(status, responseBytes.length);

            try (OutputStream output = exchange.getResponseBody()) {
                output.write(responseBytes);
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
