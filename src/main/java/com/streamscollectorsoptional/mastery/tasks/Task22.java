package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / COMPARATOR
 * Title: Custom product comparator
 *
 * Problem description:
 * Sort products so in-stock products appear first, then higher rating, then lower price.
 *
 * TODO:
 * Build a custom comparator using comparator composition.
 *
 * Expected output description:
 * A product list optimized for a storefront display.
 *
 * Topics: custom comparator
 */
public class Task22 {
    public List<Product> solve(List<Product> products) {
        return products.stream()
                .sorted(Comparator.comparing(Product::inStock).reversed()
                        .thenComparing(Comparator.comparing(Product::rating)).reversed()
                        .thenComparing(Comparator.comparing(Product::price))
                ).collect(Collectors.toList());
    }
}
