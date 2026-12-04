
package com.devops;

import com.sun.net.httpserver.HttpServer;
import java.io.IOException;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.nio.charset.StandardCharsets;

public class App {

    public String greet(String name) {
        return "Hello, " + name + "! Welcome to DevOps CI/CD.";
    }

    public HttpServer startServer(int port) throws IOException {

        App app = this;

        HttpServer server = HttpServer.create(
            new InetSocketAddress("127.0.0.1", port), 0
        );

        server.createContext("/", exchange -> {

            // Handle unknown URLs
            if (!exchange.getRequestURI().getPath().equals("/")) {
                exchange.sendResponseHeaders(404, -1);
                exchange.close();
                return;
            }

            // Handle valid URL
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

        server.start();
        return server;
    }

    public static void main(String[] args) throws IOException {

        App app = new App();
        app.startServer(8080);

        System.out.println("Java HTTP Server running on port 8080");
    }
}
