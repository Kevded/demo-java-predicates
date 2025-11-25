package com.example.demopredicates.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

import java.util.List;

@AllArgsConstructor
@Builder
@Getter
@Setter
/**
 * Represents a person.
 */
public class Person {
    /**
     * The first name of the person.
     */
    private String firstname;

    /**
     * The last name of the person.
     */
    private String lastname;

    /**
     * The address of the person.
     */
    private Address address;

    /**
     * A list of nicknames for the person.
     */
    private List<String> nicknames;
}
