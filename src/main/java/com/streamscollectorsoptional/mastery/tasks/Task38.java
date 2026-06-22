package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Collect skills by department
 *
 * Problem description:
 * Build a set of skills represented in each department.
 *
 * TODO:
 * Use groupingBy with Collectors.flatMapping.
 *
 * Expected output description:
 * A map from department name to a set of unique skill names.
 *
 * Topics: flatMapping collector, skills aggregation
 */
public class Task38 {
    public Map<String, Set<String>> solve(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.flatMapping(
                                e->e.skills().stream(),
                                Collectors.toSet()
                        )
                ));
    }
}
