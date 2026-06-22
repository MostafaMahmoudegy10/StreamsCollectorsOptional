package com.streamscollectorsoptional.mastery.domain;

import java.util.List;
import java.util.Optional;

public record Customer(
        int id,
        String name,
        String city,
        Optional<Account> account,
        List<Order> orders
) {
}
