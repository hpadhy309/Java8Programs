package com.java.array.programs;

import java.util.Arrays;
import java.util.Comparator;

public class P7_SortAry {
    public static void main(String[] args) {
        Integer[] numbers = {9, 3, 7, 1, 5};

        // Ascending
        Arrays.sort(numbers);
        System.out.println("Ascending: " + Arrays.toString(numbers));

        // Descending using Java 8 Comparator
        Arrays.sort(numbers, Comparator.reverseOrder());
        System.out.println("Descending: " + Arrays.toString(numbers));

    }
}
