package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / FLATMAP
 * Title: Flatten customers to orders
 *
 * Problem description:
 * Build a complete order list from customer records.
 *
 * TODO:
 * Use flatMap over each customer orders list.
 *
 * Expected output description:
 * A single list containing all customer orders.
 *
 * Topics: flatMap, Customer -> Orders
 */
public class Task13 {
    public List<Order> solve(List<Customer> customers) {
        return customers.stream().flatMap(
                c->c.orders().stream()
        ).collect(Collectors.toList());
    }
}
