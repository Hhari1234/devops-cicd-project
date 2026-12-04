package com.devops;

public class App {

    public String greet(String name) {
        return "Hello, " + name + "! Welcome to DevOps CI/CD.";
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.greet("Hariraj"));
    }
}