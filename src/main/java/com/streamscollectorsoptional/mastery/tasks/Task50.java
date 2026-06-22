package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP
 * Title: toMap duplicate key behavior prediction
 *
 * Problem description:
 * Predict what happens when collecting words to a map keyed by first letter without a merge function and duplicate first letters exist.
 *
 * TODO:
 * Return whether it compiles, whether it runs, and what exception or fix applies.
 *
 * Expected output description:
 * A concise prediction mentioning duplicate key behavior and the missing merge function.
 *
 * Topics: OCP-style tricky questions, Collectors.toMap, output prediction, duplicate detection
 */
public class Task50 {
    public String answer() {
        return "It compiles, but duplicate first-letter keys make Collectors.toMap throw IllegalStateException at runtime unless you provide a merge function or group the values.";
    }
}
