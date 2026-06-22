package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / COMPARATOR
 * Title: Sort employees by multiple fields
 *
 * Problem description:
 * Sort employees by department ascending, then salary descending, then name ascending.
 *
 * TODO:
 * Use Comparator.comparing and thenComparing. Be careful about which part is reversed.
 *
 * Expected output description:
 * Employees grouped by department, with higher salary first inside each department and names breaking ties.
 *
 * Topics: Comparator.comparing, thenComparing, sort by multiple fields
 */
public class Task21 {
    public List<Employee> solve(List<Employee> employees) {
        return employees.stream()
                .sorted(
                        Comparator.comparing(Employee::department)
                                .thenComparing(
                                        Comparator.comparing(Employee::salary)
                                                .reversed()
                                )
                                .thenComparing(Employee::name)
                )
                .toList();

    }
}
