package com.streamscollectorsoptional.mastery.domain;

import java.util.List;

public record Country(
        String code,
        String name,
        String continent,
        List<City> cities
) {
}
