package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Check that no employee is under a salary floor
 *
 * Problem description:
 * Validate a salary policy by checking that no employee earns below the salary floor.
 *
 * TODO:
 * Use noneMatch.
 *
 * Expected output description:
 * true when no employee violates the policy; false when at least one employee is below the floor.
 *
 * Topics: noneMatch
 */
public class Task09 {
    public boolean solve(List<Employee> employees, double salaryFloor) {
        return employees.stream().noneMatch(employee -> employee.salary() < salaryFloor);
    }
}
