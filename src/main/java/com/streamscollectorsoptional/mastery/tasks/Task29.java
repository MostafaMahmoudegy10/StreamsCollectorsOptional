package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Employees grouped by city
 *
 * Problem description:
 * Group employees by their city.
 *
 * TODO:
 * Use Collectors.groupingBy.
 *
 * Expected output description:
 * A map from city name to employees living in that city.
 *
 * Topics: groupingBy, Employees grouped by city
 */
public class Task29 {
    public Map<String, List<Employee>> solve(List<Employee> employees) {
        return employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::city
                ));
    }
}
