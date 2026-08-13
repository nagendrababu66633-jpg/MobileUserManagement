package com.example.util;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

public class SearchUtility {

    public static <T> List<T> search(
            List<T> data,
            Predicate<T> condition) {

        List<T> result = new ArrayList<>();

        for (T item : data) {

            if (condition.test(item)) {
                result.add(item);
            }
        }

        return result;
    }
}