package com.example.util;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

public class SortUtility {

    public static <T> List<T> sort(
            List<T> data,
            Comparator<T> comparator) {

        List<T> result = new ArrayList<>(data);

        result.sort(comparator);

        return result;
    }
}