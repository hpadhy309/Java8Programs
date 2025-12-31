package com.java.array.programs;

import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

public class P27ShuffleGivenArray {// Method to shuffle an integer array

    public static int[] shuffleArray(int[] array) {
        if (array == null || array.length == 0) {
            throw new IllegalArgumentException("Array must not be null or empty");
        }

        // Convert array to List<Integer>
        List<Integer> list = Arrays.stream(array)
                .boxed()
                .collect(Collectors.toList());

        // Shuffle the list
        Collections.shuffle(list);

        // Convert back to int[]
        return list.stream().mapToInt(Integer::intValue).toArray();
    }

    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5, 6};

        System.out.println("Original array: " + Arrays.toString(numbers));

        try {
            int[] shuffled = shuffleArray(numbers);
            System.out.println("Shuffled array: " + Arrays.toString(shuffled));
        } catch (IllegalArgumentException e) {
            System.err.println("Error: " + e.getMessage());
        }

    }
}
