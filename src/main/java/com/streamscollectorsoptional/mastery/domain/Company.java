package com.streamscollectorsoptional.mastery.domain;

import java.util.List;

public record Company(
        int id,
        String name,
        String industry,
        String headquartersCity,
        List<Department> departments,
        List<Employee> employees
) {
}
