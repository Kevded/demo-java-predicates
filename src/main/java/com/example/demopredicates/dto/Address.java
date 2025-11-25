package com.example.demopredicates.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Getter;
import lombok.Setter;

@AllArgsConstructor
@Builder
@Getter
@Setter
/**
 * Represents a street address.
 */
public class Address {
    /**
     * The street code of the address.
     */
    private String streetCode;

    /**
     * The street name of the address.
     */
    private String street;
}
