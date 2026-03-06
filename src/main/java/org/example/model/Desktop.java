package org.example.model;

/**
 * File: Desktop.java
 *
 * Summary:
 * - A concrete Computer implementation representing a desktop machine.
 *   Annotated with @Primary so it will be chosen when multiple Computer
 *   beans are candidates for autowiring without a @Qualifier.
 *
 * Design notes:
 * - @Primary indicates that this bean should be preferred when multiple
 *   beans of the same type exist. Use @Qualifier or explicit bean names if
 *   you need precise control.
 */


import org.springframework.context.annotation.Primary;
import org.springframework.stereotype.Component;


@Component
@Primary
public class Desktop implements Computer {

    public Desktop() {
        System.out.println("Desktop constructor called");
    }

    @Override
    public void compile() {
        System.out.println("Compiling code on the desktop...");
    }
}
