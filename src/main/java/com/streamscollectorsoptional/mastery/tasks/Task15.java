package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE
 * Title: Compute total employee age
 *
 * Problem description:
 * Compute the sum of all employee ages.
 *
 * TODO:
 * Use mapToInt and sum.
 *
 * Expected output description:
 * The total age across the input employees.
 *
 * Topics: mapToInt, sum, primitive streams
 */
public class Task15 {
    public int solve(List<Employee> employees) {
        return employees
                .stream()
                .mapToInt(Employee::age)
                .sum();
    }
}
