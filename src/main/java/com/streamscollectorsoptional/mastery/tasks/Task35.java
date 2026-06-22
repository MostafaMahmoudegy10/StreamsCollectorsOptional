package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Summarize employee ages by department
 *
 * Problem description:
 * Create age statistics per department.
 *
 * TODO:
 * Use groupingBy with summarizingInt.
 *
 * Expected output description:
 * A map containing count, min, max, sum, and average age statistics per department.
 *
 * Topics: summarizingInt
 */
public class Task35 {
    public Map<String, IntSummaryStatistics> solve(List<Employee> employees) {
            return employees.stream()
                    .collect(Collectors.groupingBy(
                            Employee::department,
                            Collectors.summarizingInt(e->e.age())
                    ));
    }
}
