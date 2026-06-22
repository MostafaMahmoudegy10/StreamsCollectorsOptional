package com.streamscollectorsoptional.mastery.domain;

import java.util.List;

public record Product(
        int id,
        String name,
        String category,
        double price,
        double rating,
        boolean inStock,
        List<String> tags
) {
}
