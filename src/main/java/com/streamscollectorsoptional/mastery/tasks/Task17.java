package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE
 * Title: Reduce transaction amounts
 *
 * Problem description:
 * Calculate total successful transaction amount using reduce.
 *
 * TODO:
 * Filter successful transactions, map to amount, and reduce to a total.
 *
 * Expected output description:
 * The sum of successful transaction amounts.
 *
 * Topics: reduce, primitive streams
 */
public class Task17 {
    public double solve(List<Transaction> transactions) {
        return transactions.stream()
                .filter(t->t.status()==TransactionStatus.SUCCESS)
                .mapToDouble(Transaction::amount)
                .reduce(0, Double::sum);

    }
}
