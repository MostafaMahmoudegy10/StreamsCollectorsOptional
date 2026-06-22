package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Skip and limit a product catalog page
 *
 * Problem description:
 * Return the second page of a product catalog after sorting by product name.
 *
 * TODO:
 * Sort by name, skip the first page, then limit to the requested page size.
 *
 * Expected output description:
 * A page-sized list representing page 2 of the sorted catalog.
 *
 * Topics: skip, limit
 */
public class Task05 {
    public List<Product> solve(List<Product> products, int pageSize) {
        return products.stream()
                .skip(1)
                .limit(pageSize)
                .sorted((a,b)->a.name().compareTo(b.name()))
                .collect(Collectors.toList());

    }
}
