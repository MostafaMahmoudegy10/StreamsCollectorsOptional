package com.streamscollectorsoptional.mastery.domain;

public record Book(
        String isbn,
        String title,
        String genre,
        int pages,
        double price,
        Author author
) {
}
