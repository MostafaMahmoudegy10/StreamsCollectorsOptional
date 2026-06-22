package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE
 * Title: Average product price
 *
 * Problem description:
 * Calculate the average price of products.
 *
 * TODO:
 * Use mapToDouble and average.
 *
 * Expected output description:
 * OptionalDouble containing the average price, or empty for an empty input.
 *
 * Topics: mapToDouble, average, primitive streams
 */
public class Task16 {
    public OptionalDouble solve(List<Product> products) {
        return products.stream()
                .mapToDouble(Product::price)
                .average();
    }
}
