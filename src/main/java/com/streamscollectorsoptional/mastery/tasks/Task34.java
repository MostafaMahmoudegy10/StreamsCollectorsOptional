package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED / INTERVIEW
 * Title: Sum transaction amounts by type
 *
 * Problem description:
 * Calculate total transaction amount per transaction type.
 *
 * TODO:
 * Use groupingBy with summingDouble.
 *
 * Expected output description:
 * A map from transaction type to total amount.
 *
 * Topics: summingDouble, aggregation
 */
public class Task34 {
    public Map<TransactionType, Double> solve(List<Transaction> transactions) {
        return transactions.stream()
                .collect(Collectors.groupingBy(
                        Transaction::type,
                        Collectors.averagingDouble(Transaction::amount)
                ));
    }
}
