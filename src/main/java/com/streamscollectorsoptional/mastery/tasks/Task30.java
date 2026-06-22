package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Highest paid employee per department
 *
 * Problem description:
 * For each department, find the employee with the highest salary.
 *
 * TODO:
 * Use groupingBy with a downstream collector.
 *
 * Expected output description:
 * A map from department name to an Optional containing the highest paid employee in that department.
 *
 * Topics: groupingBy, maxBy, Highest paid employee per department
 */
public class Task30 {
    public Map<String, Optional<Employee>> solve(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.maxBy(Comparator.comparing(Employee::salary))
                ));
    }
}
