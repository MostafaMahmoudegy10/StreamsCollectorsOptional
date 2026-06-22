package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: INTERMEDIATE / COMPARATOR
 * Title: Reverse sort accounts by balance
 *
 * Problem description:
 * Sort accounts from the largest balance to the smallest balance.
 *
 * TODO:
 * Use reverse sorting with Comparator helpers.
 *
 * Expected output description:
 * Accounts ordered by descending balance.
 *
 * Topics: reverseOrder, reverse sorting
 */
public class Task23 {
    public List<Account> solve(List<Account> accounts) {
        return accounts.stream()
                .sorted(Comparator.comparing(Account::balance,Comparator.reverseOrder()))
                .collect(Collectors.toList());
    }
}
