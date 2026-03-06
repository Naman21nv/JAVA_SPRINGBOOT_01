package org.example.Repository;

/**
 * File: LaptopRepository.java
 *
 * Summary:
 * - Simple repository (DAO) component that encapsulates persistence operations
 *   for Laptop objects in this demo. In a real app this would delegate to
 *   a database or Spring Data JPA repository.
 *
 * Design notes:
 * - Annotated with @Repository so Spring recognizes this as a persistence
 *   component. @Repository also enables exception translation for
 *   persistence-related exceptions in real implementations.
 */

import org.example.model.Laptop;
import org.springframework.stereotype.Repository;

/**
 * this is responsible for all the database operations
 * this is for connecting to the database
 */
@Repository
public class LaptopRepository {
    /**
     * Save a Laptop.
     * In this demo implementation we simply print to stdout. Replace this
     * with real persistence logic (JPA, JDBC, etc.) when integrating with a DB.
     */
    public void save(Laptop laptop) {
        System.out.println("Saving laptop to the database...");
    }
}
