package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP / COMPARATOR
 * Title: Comparator reversed pitfall
 *
 * Problem description:
 * Predict the difference between comparator.thenComparing(...).reversed() and comparator.thenComparing(...reversed()).
 *
 * TODO:
 * Explain which fields are reversed in each case. Then implement a separate experiment if you want to verify.
 *
 * Expected output description:
 * A concise explanation of the ordering difference.
 *
 * Topics: Comparator pitfalls, thenComparing, reverse sorting
 */
public class Task48 {
    public String answer() {
        return "comparator.thenComparing(...).reversed() reverses the whole combined ordering; comparator.thenComparing(...reversed()) keeps the primary ordering unchanged and reverses only the tie-breaker.";
    }
}
