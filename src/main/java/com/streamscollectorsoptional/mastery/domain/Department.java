package com.streamscollectorsoptional.mastery.domain;

import java.util.List;

public record Department(
        int id,
        String name,
        String city,
        List<Employee> employees
) {
}
