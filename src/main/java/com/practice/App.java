package com.practice;

public class App {
    public String getMessage() {
        return "Hello from Maven!";
    }

    public static void main(String[] args) {
        App app = new App();
        System.out.println(app.getMessage());
    }
}
