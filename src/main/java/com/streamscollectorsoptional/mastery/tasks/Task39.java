package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Join book titles per author
 *
 * Problem description:
 * For each author, create one readable string containing the author book titles separated by comma and space.
 *
 * TODO:
 * Use grouping or toMap with joining. Use collectingAndThen if you want to normalize empty title strings.
 *
 * Expected output description:
 * A map from author name to a joined title string.
 *
 * Topics: joining, collectingAndThen
 */
public class Task39 {
    public Map<String, String> solve(List<Author> authors) {
        return authors.stream()
                .collect(Collectors.groupingBy(
                        Author::name,
                        Collectors.flatMapping(
                                a->a.books().stream()
                                        .map(Book::title),
                                Collectors.joining(", ")
                        )
                ));
    }
}
