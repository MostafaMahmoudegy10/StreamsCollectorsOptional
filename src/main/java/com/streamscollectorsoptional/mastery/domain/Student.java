package com.streamscollectorsoptional.mastery.domain;

import java.util.List;
import java.util.Optional;

public record Student(
        int id,
        String name,
        int age,
        String city,
        List<Course> courses,
        Optional<Double> gpa
) {
}
