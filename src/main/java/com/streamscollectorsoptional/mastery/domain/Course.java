package com.streamscollectorsoptional.mastery.domain;

public record Course(
        String code,
        String title,
        int credits,
        String instructor
) {
}
