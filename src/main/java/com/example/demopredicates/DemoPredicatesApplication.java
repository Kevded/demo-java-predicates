package com.example.demopredicates;

import com.example.demopredicates.service.PersonService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * The main application class for the demo-predicates project.
 * This class initializes and runs the Spring Boot application.
 */
@SpringBootApplication
public class DemoPredicatesApplication implements CommandLineRunner {
    @Autowired
    PersonService personService;

    /**
     * The main entry point for the application.
     *
     * @param args The command-line arguments.
     */
    public static void main(String[] args) {
        SpringApplication.run(DemoPredicatesApplication.class, args);
    }

    /**
     * Callback used to run the bean.
     *
     * @param args incoming main method arguments
     * @throws Exception on error
     */
    @Override
    public void run(String... args) throws Exception {

    }
}
