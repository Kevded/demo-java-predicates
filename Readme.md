# Java Predicates Demo

[![Build](https://github.com/kevded/demo-java-predicates/workflows/Java%20CI%20with%20Maven/badge.svg)](https://github.com/kevded/demo-java-predicates/workflows/Java%20CI%20with%20Maven/badge.svg)

This project is a demonstration of how to use `java.util.function.Predicate` to build dynamic and reusable filters in a Spring Boot application. It provides a set of predicates for filtering `Person` and `Address` objects based on various criteria.

## About The Project

This repository serves as a practical example for developers looking to understand and implement functional programming concepts in Java, specifically the use of predicates. It's a simple, focused project that showcases how to write clean, testable, and maintainable filtering logic.

### Key Features:

*   **Reusable Predicates**: See how to create static methods that return `Predicate` instances.
*   **Composition**: Learn how to combine predicates using `.and()`, `.or()`, and `.negate()`.
*   **Clean Code**: Writing filtering logic with predicates can make your code more readable and expressive.
*   **Unit Tested**: The project includes a suite of unit tests to verify the behavior of the predicates.

## Getting Started

To get a local copy up and running, follow these simple steps.

### Prerequisites

You will need the following software installed on your machine:
*   [Java Development Kit (JDK) 11](https://www.oracle.com/java/technologies/javase-jdk11-downloads.html) or later.
*   [Apache Maven](https://maven.apache.org/install.html)

### Installation

1.  **Clone the repository:**
    ```sh
    git clone https://github.com/kevded/demo-java-predicates.git
    cd demo-java-predicates
    ```

2.  **Build the project:**
    This command will compile the source code and run the tests.
    ```sh
    mvn install
    ```

3.  **Run the application:**
    ```sh
    mvn spring-boot:run
    ```

## Usage

The core of this project is the predicate classes, which provide methods for creating filter conditions. You can use these predicates to filter collections of objects.

For example, to find all persons who have the nickname "pablo", you could use the `PersonPredicates`:

```java
import com.example.demopredicates.dto.Person;
import com.example.demopredicates.predicates.PersonPredicates;
import java.util.List;
import java.util.stream.Collectors;

// ...

// 1. Create a list of people
List<Person> people = List.of(
    Person.builder().nicknames(List.of("el patron", "pablo")).build(),
    Person.builder().nicknames(List.of("johnny")).build()
);

// 2. Use a predicate to filter the list
List<Person> pabloPeople = people.stream()
    .filter(PersonPredicates.equalsIgnoreCaseNickname("pablo"))
    .collect(Collectors.toList());

// pabloPeople will contain only the first person
```

You can also chain predicates together to create more complex queries:

```java
// Find people who have the nickname "pablo" AND live on "forest" street
List<Person> result = people.stream()
    .filter(
        PersonPredicates.equalsIgnoreCaseNickname("pablo")
        .and(PersonPredicates.hasStreetAddress("forest"))
    )
    .collect(Collectors.toList());
```

## Project Structure

The project is organized into the following main packages:

*   `src/main/java/com/example/demopredicates`:
    *   `dto/`: Contains the Data Transfer Objects (`Person`, `Address`).
    *   `predicates/`: Contains the predicate utility classes (`PersonPredicates`, `AddressPredicates`, `StringPredicates`).
    *   `service/`: Contains the business logic services (`PersonService`).
*   `src/test/java/com/example/demopredicates`:
    *   Contains unit tests for the predicates.

## Running Tests

To run the automated tests for this system, use the following command:

```sh
mvn test
```
