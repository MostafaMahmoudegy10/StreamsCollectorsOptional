package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE
 * Title: Book titles with method references
 *
 * Problem description:
 * Return book titles sorted alphabetically.
 *
 * TODO:
 * Use method references where appropriate.
 *
 * Expected output description:
 * A sorted list of titles.
 *
 * Topics: method references, sorted
 */
public class Task19 {
    public List<String> solve(List<Book> books) {
        return books.stream()
                .map(Book::title)
                .sorted()
                .collect(Collectors.toList());
    }
}
