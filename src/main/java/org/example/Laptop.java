package org.example;

import org.springframework.stereotype.Component;

@Component
public class Laptop implements Computer {

    public Laptop() {
        System.out.println("Laptop constructor called");
    }

    @Override
    public void compile() {
        System.out.println("Compiling code on the laptop...");
    }
}
