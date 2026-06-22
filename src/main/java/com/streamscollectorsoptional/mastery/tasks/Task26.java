package com.streamscollectorsoptional.mastery.tasks;

import com.streamscollectorsoptional.mastery.data.DataFactory;
import com.streamscollectorsoptional.mastery.domain.*;

import java.util.*;
import java.util.function.*;
import java.util.stream.*;

/**
 * Difficulty: ADVANCED
 * Title: Collect active products to a list
 *
 * Problem description:
 * Return active catalog products with rating at least 4.5.
 *
 * TODO:
 * Use filter and Collectors.toList.
 *
 * Expected output description:
 * A list of in-stock highly rated products.
 *
 * Topics: Collectors.toList
 */
public class Task26 {
    public List<Product> solve(List<Product> products) {
        return products.stream().filter(p->p.inStock()&&p.rating()>=4.5)
                .collect(Collectors.toList());

    }
}
