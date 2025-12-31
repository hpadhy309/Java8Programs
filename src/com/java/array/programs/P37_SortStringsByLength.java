package com.java.array.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Objects;
import java.util.stream.Collectors;

public class P37_SortStringsByLength {
    public static void main(String[] args) {
        // Sample list of strings
        List<String> strings = Arrays.asList(
                "apple", "kiwi", "banana", "fig", "pineapple", "grape"
        );

        // Validate list is not null
        if (strings == null) {
            System.out.println("Input list is null.");
            return;
        }

        // Sort in increasing order of length
        List<String> sortedList = strings.stream()
                .filter(Objects::nonNull) // Remove null elements to avoid NullPointerException
                .sorted(Comparator.comparingInt(String::length))
                .collect(Collectors.toList());

        // Display result
        System.out.println("Original List: " + strings);
        System.out.println("Sorted by Length (Ascending): " + sortedList);
    }
}
