package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Average salary by department
 *
 * Problem description:
 * Calculate the average salary for every department.
 *
 * TODO:
 * Use groupingBy with averagingDouble.
 *
 * Expected output description:
 * A map from department name to average salary.
 *
 * Topics: averagingDouble, Average salary by department
 */
public class Task33 {
    public Map<String, Double> solve(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::department,
                        Collectors.averagingDouble(Employee::salary)
                ));
    }
}
