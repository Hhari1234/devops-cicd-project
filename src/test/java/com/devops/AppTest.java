
package com.devops;

import org.junit.jupiter.api.Test;
import com.sun.net.httpserver.HttpServer;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

    @Test
    void portEnvironmentVariableTakesPrecedence() {
        assertEquals(
            3000,
            App.resolvePort(Map.of("PORT", "3000", "SERVER_PORT", "8080"))
        );
    }

    @Test
    void serverPortRemainsTheFallbackForLocalDeployments() {
        assertEquals(
            8082,
            App.resolvePort(Map.of("SERVER_PORT", "8082"))
        );
    }

    @Test
    void portDefaultsTo8080() {
        assertEquals(8080, App.resolvePort(Map.of()));
    }

    @Test
    void testGreetingWithHariraj() {
        App app = new App();

        String result = app.greet("Hariraj");

        assertEquals(
            "Hello, Hariraj! Welcome to DevOps CI/CD.",
            result
        );
    }

    @Test
    void testGreetingWithDevOps() {
        App app = new App();

        String result = app.greet("DevOps");

        assertEquals(
            "Hello, DevOps! Welcome to DevOps CI/CD.",
            result
        );
    }

    @Test
    void testGreetingWithEmptyName() {
        App app = new App();

        String result = app.greet("");

        assertEquals(
            "Hello, ! Welcome to DevOps CI/CD.",
            result
        );
    }

    @Test
    void testHttpServerResponse() throws Exception {

        App app = new App();
        HttpServer server = app.startServer(0);

        try {
            int port = server.getAddress().getPort();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + "/"))
                .GET()
                .build();

            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

            assertEquals(200, response.statusCode());

            assertEquals(
                "Hello, Hariraj! Welcome to DevOps CI/CD. Welcome to Java HTTP Server.",
                response.body()
            );

        } finally {
            server.stop(0);
        }
    }

    @Test
    void testHttp404ForUnknownUrl() throws Exception {

        App app = new App();
        HttpServer server = app.startServer(0);

        try {
            int port = server.getAddress().getPort();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + "/about"))
                .GET()
                .build();

            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

            assertEquals(404, response.statusCode());

        } finally {
            server.stop(0);
        }
    }

    @Test
    void testHealthEndpoint() throws Exception {

        App app = new App();
        HttpServer server = app.startServer(0);

        try {
            int port = server.getAddress().getPort();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + "/health"))
                .GET()
                .build();

            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

            assertEquals(200, response.statusCode());
            assertEquals("OK", response.body());

        } finally {
            server.stop(0);
        }
    }

    @Test
    void testMetricsEndpoint() throws Exception {

        App app = new App();
        HttpServer server = app.startServer(0);

        try {
            int port = server.getAddress().getPort();

            HttpClient client = HttpClient.newHttpClient();

            HttpRequest request = HttpRequest.newBuilder()
                .uri(URI.create("http://127.0.0.1:" + port + "/metrics"))
                .GET()
                .build();

            HttpResponse<String> response = client.send(
                request,
                HttpResponse.BodyHandlers.ofString()
            );

            assertEquals(200, response.statusCode());
            org.junit.jupiter.api.Assertions.assertTrue(
                response.body().contains("http_requests_total")
            );
            org.junit.jupiter.api.Assertions.assertTrue(
                response.body().contains("jvm_memory_used_bytes")
            );

        } finally {
            server.stop(0);
        }
    }
}
