package org.example.model;

/**
 * File: Alien.java
 *
 * Summary:
 * - A sample consumer bean that depends on a Computer to perform its
 *   work. Demonstrates setter injection and use of @Value for simple
 *   property injection.
 *
 * Design notes:
 * - @Value("21") injects a literal integer into the 'age' field. In real
 *   applications externalize this to application.properties and use
 *   @Value("${alien.age:21}") for a configurable default.
 * - Setter injection is shown via @Autowired on setCom(Computer). Spring
 *   will call this setter and supply a Computer implementation (Desktop
 *   will be preferred due to @Primary on Desktop).
 * - Because beans are singletons by default, avoid mutable shared state or
 *   make it thread-safe.
 */

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;

@Component
public class Alien {

    @Value("21")
     int age;
     private  Computer com;

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        this.age = age;
    }

    public Computer getCom() {
        return com;
    }

    // Setter injection: Spring will invoke this setter and inject a
    // Computer implementation from the context. Because Desktop is marked
    // @Primary, Desktop will be injected unless a @Qualifier is used.
    @Autowired
    public void setCom(Computer com) {

        this.com = com;
    }

    /**
     * Demonstrates a business method that uses the injected Computer to
     * perform work. This delegates to the Computer.compile() implementation.
     */
    public void code() {
        System.out.println("Alien is coding...");
        com.compile();
    }
}
