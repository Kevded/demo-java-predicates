package com.example.demopredicates.predicates;

import com.example.demopredicates.dto.Person;
import org.springframework.lang.NonNull;

import java.util.Objects;
import java.util.function.Predicate;

import static com.example.demopredicates.predicates.StringPredicates.equalsIgnoreCaseString;
import static com.example.demopredicates.predicates.StringPredicates.startWithString;

/**
 * A utility class for creating {@link Predicate}s for {@link Person} objects.
 */
public class PersonPredicates {

    /**
     * Creates a predicate that checks if a person has a specific nickname, a nickname with a specific prefix,
     * and a specific street address.
     *
     * @param nickname      The nickname to check for.
     * @param nicknamePrefix The prefix the nickname should start with.
     * @param streetAddress The street address to check for.
     * @return A predicate that returns true if all conditions are met, false otherwise.
     */
    public static Predicate<Person> hasNicknameAndHasNicknamePrefixAndAsStreetAddress(@NonNull String nickname,
                                                                                      @NonNull String nicknamePrefix,
                                                                                      @NonNull String streetAddress) {

        return person -> hasNonNullPersonAndHasNickname(nickname)
                .and(hasNonNullPersonAndHasNicknameStartWith(nicknamePrefix))
                .and(hasNonNullPersonAndHasStreetAddress(streetAddress))
                .test(person);
    }

    /**
     * Creates a predicate that checks if a person is not null and has a nickname starting with the given prefix.
     *
     * @param nicknamePrefix The nickname prefix to check for.
     * @return A predicate that returns true if the person is not null and has a matching nickname, false otherwise.
     */
    public static Predicate<Person> hasNonNullPersonAndHasNicknameStartWith(@NonNull String nicknamePrefix) {
        return person -> nonNullPerson().and(hasNicknameStartWith(nicknamePrefix)).test(person);
    }

    /**
     * Creates a predicate that checks if a person is not null and has a specific nickname.
     *
     * @param nickname The nickname to check for.
     * @return A predicate that returns true if the person is not null and has the nickname, false otherwise.
     */
    public static Predicate<Person> hasNonNullPersonAndHasNickname(@NonNull String nickname) {
        return person -> nonNullPerson().and(equalsIgnoreCaseNickname(nickname)).test(person);
    }

    /**
     * Creates a predicate that checks if a person is not null and has a specific street address.
     *
     * @param streetAddress The street address to check for.
     * @return A predicate that returns true if the person is not null and has the street address, false otherwise.
     */
    public static Predicate<Person> hasNonNullPersonAndHasStreetAddress(@NonNull String streetAddress) {
        return person -> nonNullPerson().and(hasStreetAddress(streetAddress)).test(person);
    }

    /**
     * Creates a predicate that checks if a person is not null and has a specific street code address.
     *
     * @param streetCodeAddress The street code to check for.
     * @return A predicate that returns true if the person is not null and has the street code, false otherwise.
     */
    public static Predicate<Person> hasNonNullPersonAndHasStreetCodeAddress(@NonNull String streetCodeAddress) {
        return person -> nonNullPerson().and(hasStreetCodeAddress(streetCodeAddress)).test(person);
    }

    /**
     * Creates a predicate that checks if a person has a nickname equal to the given nickname, ignoring case.
     *
     * @param nickname The nickname to compare against.
     * @return A predicate that returns true if a matching nickname is found, false otherwise.
     */
    public static Predicate<Person> equalsIgnoreCaseNickname(@NonNull String nickname) {
        return person -> person.getNicknames().stream().anyMatch(equalsIgnoreCaseString(nickname));
    }

    /**
     * Creates a predicate that checks if a person has a nickname that starts with the given prefix.
     *
     * @param nicknamePrefix The prefix to check for.
     * @return A predicate that returns true if a nickname with the prefix is found, false otherwise.
     */
    public static Predicate<Person> hasNicknameStartWith(@NonNull String nicknamePrefix) {
        return person -> person.getNicknames().stream().anyMatch(startWithString(nicknamePrefix));
    }


    /**
     * Creates a predicate that checks if a person's address has the specified street.
     *
     * @param streetAddress The street to check for.
     * @return A predicate that returns true if the person's address has the street, false otherwise.
     */
    public static Predicate<Person> hasStreetAddress(@NonNull String streetAddress) {
        return person -> AddressPredicates.hasStreet(streetAddress).test(person.getAddress());
    }

    /**
     * Creates a predicate that checks if a person's address has the specified street code.
     *
     * @param streetCodeAddress The street code to check for.
     * @return A predicate that returns true if the person's address has the street code, false otherwise.
     */
    public static Predicate<Person> hasStreetCodeAddress(@NonNull String streetCodeAddress) {
        return person -> AddressPredicates.hasStreetCode(streetCodeAddress).test(person.getAddress());
    }

    /**
     * Creates a predicate that checks if a person is not null.
     *
     * @return A predicate that returns true if the person is not null, false otherwise.
     */
    public static Predicate<Person> nonNullPerson() {
        return Objects::nonNull;
    }
}
