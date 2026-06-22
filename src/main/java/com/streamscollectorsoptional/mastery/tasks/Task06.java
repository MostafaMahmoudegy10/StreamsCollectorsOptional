package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Count expensive orders
 *
 * Problem description:
 * Count how many orders have totals greater than or equal to the threshold.
 *
 * TODO:
 * Use filter and count.
 *
 * Expected output description:
 * The number of matching orders.
 *
 * Topics: filter, count
 */
public class Task06 {
    public long solve(List<Order> orders, double threshold) {
       return orders.stream().
               filter(o->o.total()>=threshold)
               .count();
    }
}
