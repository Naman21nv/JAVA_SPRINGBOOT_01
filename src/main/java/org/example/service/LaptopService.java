package org.example.service;

/**
 * File: LaptopService.java
 *
 * Summary:
 * - Service-layer bean responsible for simple business logic around Laptop
 *   objects in this demo application.
 *
 * Design notes:
 * - Annotated with @Service (a specialization of @Component) so Spring
 *   will detect and register it during component scanning.
 * - Uses field injection (@Autowired) to obtain a repository instance. For
 *   better testability and immutability, prefer constructor injection in
 *   production code.
 */

import org.example.Repository.LaptopRepository;
import org.example.model.Laptop;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;


@Service  // we can use both service and component just service makes much more sense
public class LaptopService {

    // @Autowired tells Spring to inject a matching bean at runtime.
    // This field will be populated by Spring's dependency injection
    // mechanism when the application context is created.
    @Autowired  //here we r using becoz we want to inject the repo object into the service class and we want to do it automatically by spring framework
    LaptopRepository repo;
    /**
     * Persists the given Laptop using the repository.
     *
     * Purpose: Demonstrates delegating persistence to the repository layer.
     * Side-effects: Prints to stdout and calls repo.save which is a stub
     * printing a message in this demo.
     */
    public void addLaptop(Laptop lap) {


         repo.save(lap);

        System.out.println("method called laptop service");

    }
    /**
     * Simple quality check placeholder. Real logic would inspect fields of
     * Laptop to decide if it's 'good'.
     */
    public Boolean isGood(Laptop lap) {
        return true;
    }
}
