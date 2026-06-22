package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: EXPERT / OCP / OPTIONAL
 * Title: Optional map from user to address city
 *
 * Problem description:
 * Given an Optional<User>, return the city from the user address if both user and address are present.
 *
 * TODO:
 * Use Optional.map and Optional.flatMap correctly. Predict the nested Optional shape before writing the implementation.
 *
 * Expected output description:
 * Optional containing the city, or Optional.empty when the user or address is missing.
 *
 * Topics: Optional, Optional.map, User -> Address
 */
public class Task41 {
    public Optional<String> solve(Optional<User> user) {
        // map in optional T-> Optional(R) and
        return user.flatMap(User::address)
                .map(Address::city);
    }
}
