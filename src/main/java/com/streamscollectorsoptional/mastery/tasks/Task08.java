package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: BEGINNER
 * Title: Check whether all accounts are active
 *
 * Problem description:
 * Verify if every account in the input is active.
 *
 * TODO:
 * Use allMatch.
 *
 * Expected output description:
 * true only when every account has active equal to true.
 *
 * Topics: allMatch
 */
public class Task08 {
    public boolean solve(List<Account> accounts) {
        return accounts.stream().allMatch(Account::active);
    }
}
