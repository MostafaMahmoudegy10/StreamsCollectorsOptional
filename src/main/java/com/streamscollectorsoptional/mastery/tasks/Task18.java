package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / INTERVIEW
 * Title: Top N salaries
 *
 * Problem description:
 * Return the top N distinct salaries in descending order.
 *
 * TODO:
 * Use mapToDouble, boxed, distinct, sorted, and limit.
 *
 * Expected output description:
 * A descending list of unique salary values limited to N entries.
 *
 * Topics: boxed, primitive streams, top N salaries
 */
public class Task18 {
    public List<Double> solve(List<Employee> employees, int n) {
        return employees.stream()
                .mapToDouble(Employee::salary)
                .distinct()
                .boxed() // to make it an object stream so the comparator can work on it
                .sorted(Comparator.reverseOrder())
                .limit(n)
                .toList();
    }
}
