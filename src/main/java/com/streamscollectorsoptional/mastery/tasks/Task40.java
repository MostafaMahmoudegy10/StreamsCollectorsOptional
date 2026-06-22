package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Build a salary aggregation report with teeing
 *
 * Problem description:
 * Create a compact salary report containing employee count and average salary.
 *
 * TODO:
 * Use Collectors.teeing to combine counting and averagingDouble into one report string.
 *
 * Expected output description:
 * A string that includes both the total employee count and the average salary.
 *
 * Topics: teeing, aggregation reports
 */
public class Task40 {
    public String solve(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors
                        .teeing(Collectors.counting(),
                                Collectors.averagingDouble(Employee::salary),
                                (count, avg) ->
                                        "Count: " + count + ", Average Salary: " + avg
                        ));
    }
}
