package com.example;

public final class HelloWorld {
    private HelloWorld() {
    }

    public static int add(int first, int second) {
        return Addition.add(first, second);
    }

    public static void main(String[] args) {
        System.out.println("Hello World");
    }
}
