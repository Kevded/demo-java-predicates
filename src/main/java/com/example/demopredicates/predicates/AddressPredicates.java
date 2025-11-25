package com.example.demopredicates.predicates;

import com.example.demopredicates.dto.Address;
import org.springframework.lang.NonNull;

import java.util.Objects;
import java.util.function.Predicate;

/**
 * A utility class for creating {@link Predicate}s for {@link Address} objects.
 */
public class AddressPredicates {

    /**
     * Creates a predicate that checks if an address has a specific street code, ignoring case.
     * The address must not be null.
     *
     * @param streetCode The street code to check for.
     * @return A predicate that returns true if the address has the given street code, false otherwise.
     */
    public static Predicate<Address> hasStreetCode(@NonNull String streetCode) {
        return address -> nonNullAddress().and(equalsIgnoreCaseStreetCode(streetCode)).test(address);
    }

    /**
     * Creates a predicate that checks if an address has a specific street, ignoring case.
     * The address must not be null.
     *
     * @param street The street to check for.
     * @return A predicate that returns true if the address has the given street, false otherwise.
     */
    public static Predicate<Address> hasStreet(@NonNull String street) {
        return address -> nonNullAddress().and(equalsIgnoreCaseStreet(street)).test(address);
    }

    /**
     * Creates a predicate that checks if an address's street is equal to the given street, ignoring case.
     *
     * @param street The street to compare against.
     * @return A predicate that returns true if the streets are equal, false otherwise.
     */
    public static Predicate<Address> equalsIgnoreCaseStreet(@NonNull String street) {
        return address -> street.equalsIgnoreCase(address.getStreet());
    }

    /**
     * Creates a predicate that checks if an address's street code is equal to the given street code, ignoring case.
     *
     * @param streetCode The street code to compare against.
     * @return A predicate that returns true if the street codes are equal, false otherwise.
     */
    public static Predicate<Address> equalsIgnoreCaseStreetCode(@NonNull String streetCode) {
        return address -> streetCode.equalsIgnoreCase(address.getStreetCode());
    }

    /**
     * Creates a predicate that checks if an address is not null.
     *
     * @return A predicate that returns true if the address is not null, false otherwise.
     */
    public static Predicate<Address> nonNullAddress() {
        return Objects::nonNull;
    }
}
