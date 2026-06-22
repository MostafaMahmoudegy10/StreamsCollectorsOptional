package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Map departments to employee names
 *
 * Problem description:
 * Group employees by department, but store only employee names in each group.
 *
 * TODO:
 * Use groupingBy with Collectors.mapping.
 *
 * Expected output description:
 * A map from department name to the names of employees in that department.
 *
 * Topics: mapping collector
 */
public class Task36 {
    public Map<String, List<String>> solve(List<Employee> employees) {
        return employees
                .stream()
                .collect(Collectors.groupingBy(Employee::department,
                        Collectors.mapping(Employee::name, Collectors.toList()))
                );
    }
}
