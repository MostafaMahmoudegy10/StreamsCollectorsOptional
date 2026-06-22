package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / INTERVIEW
 * Title: Find the longest string
 *
 * Problem description:
 * Find the longest string from a list. If lengths tie, keep the first longest value.
 *
 * TODO:
 * Use reduce or max with a comparator; do not use loops.
 *
 * Expected output description:
 * Optional containing the first longest string, or Optional.empty for empty input.
 *
 * Topics: reduce, Comparator, longest string
 */
public class Task25 {
    public Optional<String> solve(List<String> values) {
        return values.stream()
                .max((a,b)->a.length()-b.length());

    }
}
