package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / FLATMAP
 * Title: Flatten departments to employees
 *
 * Problem description:
 * Given departments, return all employees from all departments.
 *
 * TODO:
 * Use flatMap over each department employees list.
 *
 * Expected output description:
 * A single employee list containing every employee from every department.
 *
 * Topics: flatMap, Department -> Employees
 */
public class Task12 {
    public List<Employee> solve(List<Department> departments) {
        return departments.stream()
                .collect(Collectors.flatMapping(
                        department -> department.employees().stream()
                        ,Collectors.toList()
                ));
    }
}
