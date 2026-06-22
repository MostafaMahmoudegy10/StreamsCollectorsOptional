package com.streamscollectorsoptional.mastery.domain;

import java.util.List;

public record Author(
        int id,
        String name,
        String countryCode,
        List<Book> books
) {
}
