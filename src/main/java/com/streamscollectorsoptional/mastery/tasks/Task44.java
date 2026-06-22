package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP / OPTIONAL
 * Title: Predict orElse versus orElseGet behavior
 *
 * Problem description:
 * Predict the output of snippets where an Optional already has a value but the fallback method prints a message.
 *
 * TODO:
 * Write the predicted behavior in the returned string after reasoning about eager and lazy fallback evaluation.
 *
 * Expected output description:
 * A short explanation of which fallback executes and which final value is returned.
 *
 * Topics: Optional.orElse, Optional.orElseGet, output prediction
 */
public class Task44 {
    public String answer() {
        return " or else when we have a optional.or.or and it is the final default we already now the value," +
                "or else get using supplier ";
    }
}
