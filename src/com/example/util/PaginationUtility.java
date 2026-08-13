package com.example.util;

import java.util.ArrayList;
import java.util.List;

public class PaginationUtility {

    public static <T> List<T> paginate(
            List<T> data,
            int pageNumber,
            int pageSize) {

        if (pageNumber <= 0) {
            throw new IllegalArgumentException(
                    "Page number must be greater than 0."
            );
        }

        if (pageSize <= 0) {
            throw new IllegalArgumentException(
                    "Page size must be greater than 0."
            );
        }

        int start = (pageNumber - 1) * pageSize;

        if (start >= data.size()) {
            return new ArrayList<>();
        }

        int end = Math.min(start + pageSize, data.size());

        return new ArrayList<>(
                data.subList(start, end)
        );
    }
}