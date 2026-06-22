package com.streamscollectorsoptional.mastery.domain;

public record Address(
        String street,
        String city,
        String countryCode,
        String postalCode
) {
}
