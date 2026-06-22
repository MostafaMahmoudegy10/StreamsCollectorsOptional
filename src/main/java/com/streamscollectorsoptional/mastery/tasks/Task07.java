package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Check whether any product is out of stock
 *
 * Problem description:
 * Determine whether the catalog contains at least one unavailable product.
 *
 * TODO:
 * Use anyMatch with the inStock flag.
 *
 * Expected output description:
 * true when at least one product is not in stock; otherwise false.
 *
 * Topics: anyMatch
 */
public class Task07 {
    public boolean solve(List<Product> products) {
        return products.stream()
                .anyMatch(Product::inStock);
    }
}
