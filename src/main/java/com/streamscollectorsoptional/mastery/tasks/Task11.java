package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / INTERVIEW / FLATMAP
 * Title: Flatten nested word lists
 *
 * Problem description:
 * Flatten a nested collection of words into one list.
 *
 * TODO:
 * Use flatMap to convert Stream<List<String>> into Stream<String>.
 *
 * Expected output description:
 * A single list containing all words in encounter order.
 *
 * Topics: flatMap, List<List<String>>, flatten nested collections
 */
public class Task11 {
    public List<String> solve(List<List<String>> nestedWords) {
        return nestedWords.stream()
                        .flatMap(Collection::stream)
                       .collect(Collectors.toList());
    }
}
