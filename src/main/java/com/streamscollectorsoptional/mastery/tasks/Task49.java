package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / INTERVIEW
 * Title: Multi-level customer order report
 *
 * Problem description:
 * Create a report of total order value grouped first by customer city and then by order status.
 *
 * TODO:
 * Use flatMap over customers to orders, then multi-level grouping and summing.
 *
 * Expected output description:
 * A nested map: city -> order status -> total order value.
 *
 * Topics: Complex stream pipelines, Multi-level grouping, Aggregation reports
 */
public class Task49 {
    public Map<String, Map<OrderStatus, Double>> solve(List<Customer> customers) {
        return customers.stream()
                .flatMap(customer -> customer.orders().stream()
                        .map(order -> Map.entry(customer.city(), order)))
                .collect(Collectors.groupingBy(
                        Map.Entry::getKey,
                        TreeMap::new,
                        Collectors.groupingBy(
                                entry -> entry.getValue().status(),
                                () -> new EnumMap<>(OrderStatus.class),
                                Collectors.summingDouble(entry -> entry.getValue().total())
                        )
                ));
    }
}
