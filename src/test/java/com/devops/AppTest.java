package com.devops;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {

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
}