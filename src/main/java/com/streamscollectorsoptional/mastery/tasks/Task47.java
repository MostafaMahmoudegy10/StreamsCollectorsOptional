package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP
 * Title: Infinite stream termination prediction
 *
 * Problem description:
 * Compare an infinite stream pipeline that filters then limits with another that sorts before limit.
 *
 * TODO:
 * Predict which pipeline terminates and which does not, and explain why in one sentence.
 *
 * Expected output description:
 * A concise prediction about termination behavior.
 *
 * Topics: Infinite streams, limit, sorted, output prediction
 */
public class Task47 {
    public String answer() {
        return "filter(...).limit(...) can terminate once enough matching elements are found; sorted().limit(...) on an infinite stream does not terminate because sorted must see all elements first.";
    }
}
