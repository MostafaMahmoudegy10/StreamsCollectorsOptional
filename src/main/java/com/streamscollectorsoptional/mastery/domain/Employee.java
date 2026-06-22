package com.streamscollectorsoptional.mastery.domain;

import java.util.List;
import java.util.Optional;

public record Employee(
        int id,
        String name,
        int age,
        double salary,
        String city,
        String department,
        String role,
        List<String> skills,
        Optional<Account> account
) {
}
