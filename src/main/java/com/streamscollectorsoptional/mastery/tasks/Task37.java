package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Filter senior employees inside groups
 *
 * Problem description:
 * Group employees by department and keep only employees at or above the minimum age inside each group.
 *
 * TODO:
 * Use groupingBy with Collectors.filtering.
 *
 * Expected output description:
 * Every department key from the source can remain present, but each value contains only matching employees.
 *
 * Topics: filtering collector
 */
public class Task37 {
    public Map<String, List<Employee>> solve(List<Employee> employees, int minimumAge) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.filtering(p->p.age()>minimumAge, Collectors.toList())
                ));
    }
}
