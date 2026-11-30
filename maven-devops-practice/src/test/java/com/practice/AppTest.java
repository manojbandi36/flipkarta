package com.practice;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class AppTest {
    @Test
    void returnsGreetingMessage() {
        App app = new App();
        assertEquals("Hello from Maven!", app.getMessage());
    }
}
