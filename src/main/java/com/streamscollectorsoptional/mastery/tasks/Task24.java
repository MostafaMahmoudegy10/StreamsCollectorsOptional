package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE
 * Title: Find youngest and oldest employee
 *
 * Problem description:
 * Find the youngest and oldest employee in one result list.
 *
 * TODO:
 * Use min and max with an age comparator. Return youngest at index 0 and oldest at index 1.
 *
 * Expected output description:
 * A two-element list of Optionals. Each Optional is empty when the input list is empty.
 *
 * Topics: min, max, Comparator
 */
public class Task24 {
    public List<Optional<Employee>> solve(List<Employee> employees) {
        Optional<Employee> youngest =
                employees.stream()
                        .min(Comparator.comparing(Employee::age));

        Optional<Employee> oldest =
                employees.stream()
                        .max(Comparator.comparing(Employee::age));

        return List.of(youngest, oldest);
    }
}
