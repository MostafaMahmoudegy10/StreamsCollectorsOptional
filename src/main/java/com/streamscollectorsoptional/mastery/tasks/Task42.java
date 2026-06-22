package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP / OPTIONAL
 * Title: Nested Optional order customer account
 *
 * Problem description:
 * Navigate from an Order to its Customer and then to the Customer account.
 *
 * TODO:
 * Use Optional.flatMap so the result is Optional<Account>, not Optional<Optional<Account>>.
 *
 * Expected output description:
 * Optional containing the customer account when present; otherwise Optional.empty.
 *
 * Topics: Optional.flatMap, Order -> Customer, Customer -> Account, nested Optional handling
 */
public class Task42 {
    public Optional<Account> solve(Order order) {
        return order.customer().flatMap(Customer::account).or(Optional::empty);

    }
}
