package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP
 * Title: Stream reuse output prediction
 *
 * Problem description:
 * A stream is created, count is called, and then findAny is called on the same stream reference.
 *
 * TODO:
 * Predict whether the second terminal operation works or throws, and name the exception if any.
 *
 * Expected output description:
 * A concise prediction of runtime behavior.
 *
 * Topics: Stream reuse issues, output prediction
 */
public class Task46 {
    public String answer() {
        return "The second terminal operation throws IllegalStateException because count() has already operated on and consumed the stream.";
    }
}
