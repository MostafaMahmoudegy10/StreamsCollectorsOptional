package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / INTERVIEW / FLATMAP
 * Title: Flatten authors to books
 *
 * Problem description:
 * Return all books written by all authors.
 *
 * TODO:
 * Use flatMap over author book lists.
 *
 * Expected output description:
 * A single book list. Duplicate book records should remain if the input contains them.
 *
 * Topics: flatMap, Author -> Books
 */
public class Task14 {
    public List<Book> solve(List<Author> authors) {
        return authors.stream()
                .flatMap(a->a.books().stream())
                .collect(Collectors.toList());
    }
}
