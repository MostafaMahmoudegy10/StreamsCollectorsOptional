package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Map employees to display names
 *
 * Problem description:
 * Convert employees into their names for a simple UI dropdown.
 *
 * TODO:
 * Use map to transform Employee objects into String names.
 *
 * Expected output description:
 * A list of employee names in encounter order.
 *
 * Topics: map, method reference practice
 */
public class Task02 {
    public List<String> solve(List<Employee> employees) {
        // first we need to decide mapping or mapTo or map pr flat map we will choose map because T->R
        return employees.stream()
                        .map(Employee::name)
                        .collect(Collectors.toList());
    }
}
