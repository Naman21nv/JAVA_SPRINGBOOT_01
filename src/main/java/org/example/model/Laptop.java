package org.example.model;

/**
 * File: Laptop.java
 *
 * Summary:
 * - A concrete Computer implementation representing a laptop. Marked with
 *   @Component so Spring can create and manage it as a bean during
 *   component scanning.
 *
 * Design notes:
 * - This class implements the Computer interface and provides a concrete
 *   compile() implementation used by other beans (for example, Alien).
 */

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
