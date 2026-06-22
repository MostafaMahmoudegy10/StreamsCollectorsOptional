package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Partition high value orders
 *
 * Problem description:
 * Split orders into high-value and regular-value groups.
 *
 * TODO:
 * Use Collectors.partitioningBy.
 *
 * Expected output description:
 * A map with true for orders at or above the threshold and false for the rest.
 *
 * Topics: partitioningBy
 */
public class Task31 {
    public Map<Boolean, List<Order>> solve(List<Order> orders, double threshold) {
        return orders.stream()
                .collect(Collectors.partitioningBy(
                        order->order.total() > threshold
                ));
    }
}
