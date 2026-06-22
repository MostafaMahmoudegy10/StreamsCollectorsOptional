package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Most common word frequency map
 *
 * Problem description:
 * Build a word frequency map that can be used to find the most common word.
 *
 * TODO:
 * Use groupingBy with counting. Do not solve the max lookup here unless you want an extra challenge after completing the required map.
 *
 * Expected output description:
 * A map where each word is associated with how many times it appears.
 *
 * Topics: groupingBy, counting, Frequency map, Most common word
 */
public class Task32 {
    public Map<String, Long> solve(List<String> words) {
        return words.stream()
                .collect(Collectors.groupingBy(word->word,
                        Collectors.counting()
                ));
    }
}
