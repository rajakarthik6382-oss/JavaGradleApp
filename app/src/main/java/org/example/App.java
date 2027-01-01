package com.example;
public class App {

    public String getGreeting() {
        return "Welcome to Java Gradle Application!";
    }

    public static void main(String[] args) {

        System.out.println(new App().getGreeting());

        System.out.println("Gradle build automation is working!");

        System.out.println("My first DevOps project!");
    }
}