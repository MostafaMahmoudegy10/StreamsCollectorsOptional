package com.streamscollectorsoptional.mastery.domain;

import java.util.Optional;

public record City(
        String name,
        String countryCode,
        long population,
        boolean coastal,
        Optional<String> mayor
) {
}
