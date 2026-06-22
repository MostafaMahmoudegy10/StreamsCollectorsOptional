package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP / OPTIONAL
 * Title: Filter Optional account and throw when inactive
 *
 * Problem description:
 * Return the account only when it is present and active. Otherwise throw IllegalStateException.
 *
 * TODO:
 * Use filter and orElseThrow. Predict which inputs throw before implementing.
 *
 * Expected output description:
 * The active Account, or an IllegalStateException for empty or inactive accounts.
 *
 * Topics: Optional.filter, Optional.orElseThrow, Optional pitfalls
 */
public class Task43 {
    public Account solve(Optional<Account> account) {
        return account.orElseThrow(()->new IllegalArgumentException("Account not found"));
    }
}
