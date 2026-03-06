package org.example.model;

/**
 * File: Computer.java
 *
 * Summary:
 * - Interface representing a generic computer that can compile code.
 *
 * Design notes:
 * - Using an interface for DI(Dependecy Injection) allows multiple implementations (Laptop,
 *   Desktop). Spring will inject a matching implementation for a
 *   Computer dependency. Use @Primary or @Qualifier to disambiguate when
 *   multiple candidates exist.
 */

public interface Computer {
    void compile();
}
