package com.streamscollectorsoptional.mastery.domain;

import java.time.LocalDate;

public record Transaction(
        String id,
        Account account,
        TransactionType type,
        double amount,
        LocalDate date,
        TransactionStatus status
) {
}
