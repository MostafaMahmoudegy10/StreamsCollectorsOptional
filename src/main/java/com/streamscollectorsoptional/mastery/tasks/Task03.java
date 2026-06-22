package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER / INTERVIEW
 * Title: Remove duplicate cities while preserving order
 *
 * Problem description:
 * Build the list of cities where employees live, without duplicates.
 *
 * TODO:
 * Use stream operations to map employees to cities and remove duplicates without changing first-seen order.
 *
 * Expected output description:
 * Each city appears once, ordered by first appearance in the source list.
 *
 * Topics: map, distinct, remove duplicates preserving order
 */
public class Task03 {
    public List<String> solve(List<Employee> employees) {
        return employees.stream().map(Employee::city).distinct().collect(Collectors.toList());
    }
}
