package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Filter high salary employees
 *
 * Problem description:
 * Return employees whose salary is strictly greater than the given minimum salary.
 *
 * TODO:
 * Use a stream filter operation only; keep encounter order unchanged.
 *
 * Expected output description:
 * A list of Employee objects that match the salary rule, in the same order as the input.
 *
 * Topics: filter
 */
public class Task01 {
    public List<Employee> solve(List<Employee> employees, double minimumSalary) {
       return employees
              .stream()
               .filter(employee->employee.salary()>minimumSalary)
               .collect(Collectors.toList());
    }
}
