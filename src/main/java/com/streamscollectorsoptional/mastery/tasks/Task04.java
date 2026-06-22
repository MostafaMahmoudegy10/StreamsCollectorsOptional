package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER / COMPARATOR
 * Title: Sort employees by salary
 *
 * Problem description:
 * Create an ascending salary ranking for employees.
 *
 * TODO:
 * Use sorted with a comparator based on salary.
 *
 * Expected output description:
 * Employees ordered from the lowest salary to the highest salary.
 *
 * Topics: sorted, Comparator.comparingDouble, sort by salary
 */
public class Task04 {
    public List<Employee> solve(List<Employee> employees) {
        return employees.stream()
                         .sorted((a,b)-> (int) (a.salary()-b.salary()))
                         .collect(Collectors.toList());
    }
}
