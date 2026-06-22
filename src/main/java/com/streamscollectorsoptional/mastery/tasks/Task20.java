package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / COMPARATOR
 * Title: Sort employees by age
 *
 * Problem description:
 * Sort employees by age from youngest to oldest.
 *
 * TODO:
 * Use Comparator.comparingInt.
 *
 * Expected output description:
 * Employees ordered by ascending age.
 *
 * Topics: Comparator.comparingInt, sort by age
 */
public class Task20 {
    public List<Employee> solve(List<Employee> employees) {
        return employees.stream()
                .sorted((a,b)->a.age()-b.age())
                .collect(Collectors.toList());

    }
}
