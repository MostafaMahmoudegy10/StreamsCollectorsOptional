package com.streamscollectorsoptional.mastery.domain;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public record Order(
        int id,
        Optional<Customer> customer,
        List<Product> products,
        LocalDate orderDate,
        double total,
        OrderStatus status,
        Optional<Transaction> transaction
) {
}
