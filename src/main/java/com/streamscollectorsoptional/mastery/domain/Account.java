package com.streamscollectorsoptional.mastery.domain;

public record Account(
        String id,
        AccountType type,
        double balance,
        boolean active
) {
}
