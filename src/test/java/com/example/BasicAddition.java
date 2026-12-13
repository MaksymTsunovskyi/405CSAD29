package com.example;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class BasicAddition {
    @Test
    void addsTwoIntegers() {
        assertEquals(5, HelloWorld.add(2, 3));
    }
}
