package com.example.demopredicates.predicates;

import org.springframework.lang.NonNull;

import java.util.function.Predicate;

/**
 * A utility class for creating {@link Predicate}s for {@link String} objects.
 */
public class StringPredicates {

    /**
     * Creates a predicate that checks if a string is equal to the given value, ignoring case.
     *
     * @param value The string to compare against.
     * @return A predicate that returns true if the strings are equal, false otherwise.
     */
    public static Predicate<String> equalsIgnoreCaseString(@NonNull String value) {
        return value::equalsIgnoreCase;
    }

    /**
     * Creates a predicate that checks if a string starts with the given value.
     *
     * @param value The prefix to check for.
     * @return A predicate that returns true if the string starts with the given value, false otherwise.
     */
    public static Predicate<String> startWithString(@NonNull String value) {
        return str -> str.startsWith(value);
    }
}
