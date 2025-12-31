package com.java.array.programs;

import java.util.Arrays;
import java.util.Map;
import java.util.Objects;
import java.util.Set;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P1_AllDuplicates {
    public static void main(String[] args) {
        String[] arr = {"apple", "banana", "apple", "orange", "banana", "kiwi"};

        Set<String> duplicates = Arrays.stream(arr)
                .filter(Objects::nonNull)
                .collect(Collectors.groupingBy(Function.identity(), Collectors.counting()))
                .entrySet().stream()
                .filter(e -> e.getValue() > 1)
                .map(Map.Entry::getKey)
                .collect(Collectors.toSet());

        System.out.println("Duplicates: " + duplicates);
    }
}
