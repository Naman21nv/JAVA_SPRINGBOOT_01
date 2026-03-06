package org.example;

/**
 * File: App.java
 *
 * Summary:
 * - Entry point for this Spring demo application. Starts the Spring
 *   ApplicationContext and demonstrates bean retrieval and wiring.
 *
 * Design notes:
 * - Annotated with @SpringBootApplication which implies @Configuration,
 *   @EnableAutoConfiguration, and @ComponentScan. Component scanning starts
 *   at the package 'org.example' so all subpackages (for example
 *   org.example.model, org.example.service) will be scanned for beans.
 * - The main method obtains the ApplicationContext via
 *   SpringApplication.run(...) and looks up beans by type using
 *   context.getBean(Class). In production code prefer constructor injection
 *   for better testability.
 */

import org.example.model.Laptop;
import org.example.service.LaptopService;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.SpringApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class App {
    /**
     * Starts the Spring context and demonstrates bean lookup.
     *
     * What happens at startup:
     * - Spring Boot auto-configures the application based on classpath
     *   and provided beans.
     * - Component scanning finds @Component/@Service/@Repository classes
     *   in org.example and registers them as Spring beans.
     * - Beans are initialized (default scope: singleton) and
     *   constructor side-effects (like println in constructors) will run.
     */
    public static void main(String[] args) {
        ApplicationContext context = SpringApplication.run(App.class, args);


        LaptopService service=context.getBean(LaptopService.class);
        Laptop lap=context.getBean(Laptop.class);
        service.addLaptop(lap);

    }
}
