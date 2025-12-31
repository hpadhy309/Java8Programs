package com.java.array.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.Objects;
import java.util.Optional;

public class P6_SecondLargest {
    public static void main(String[] args) {
        Integer[] arr = {5, 1, 5, 3, 9, 9, 7};

        Optional<Integer> secondLargest = Arrays.stream(arr)
                .filter(Objects::nonNull) // avoid nulls
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst();

        if (secondLargest.isPresent()) {
            System.out.println("Second Largest: " + secondLargest.get());
        } else {
            System.out.println("element not there");
        }
    }
}