package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Find first and find any employee
 *
 * Problem description:
 * Find an employee from the requested city. Prefer deterministic behavior for ordered lists.
 *
 * TODO:
 * Use findFirst for deterministic output. After solving, experiment with findAny on parallel streams separately.
 *
 * Expected output description:
 * An Optional containing the first employee in the city, or Optional.empty when no employee matches.
 *
 * Topics: findFirst, findAny
 */
public class Task10 {
    public Optional<Employee> solve(List<Employee> employees, String city) {
        return employees.stream()
                .filter(c->c.city().equals(city))
                .findFirst();
    }
}
