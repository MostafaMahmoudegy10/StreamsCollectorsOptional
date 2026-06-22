package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Detect duplicate product categories
 *
 * Problem description:
 * Find categories that appear more than once in the catalog.
 *
 * TODO:
 * Use collectors to identify duplicate categories without loops.
 *
 * Expected output description:
 * A set containing category names that occur at least twice.
 *
 * Topics: Collectors.toSet, duplicate detection
 */
public class Task27 {
    public Set<String> solve(List<Product> products) {
        // we will use groupping by and count the groupped by and will filter them
         return products.stream()
                 .collect(Collectors.groupingBy(Product::category,Collectors.counting()))
                 .entrySet().stream()
                 .filter(p->p.getValue()>1)
                 .map(Map.Entry::getKey)
                 .collect(Collectors.toSet());
    }
}
