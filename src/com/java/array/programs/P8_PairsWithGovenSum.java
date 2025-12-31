package com.java.array.programs;

import java.util.Arrays;
import java.util.HashSet;
import java.util.Set;

public class P8_PairsWithGovenSum {
    // Method to find and print all unique pairs with the given sum
    public static void findPairs(int[] arr, int targetSum) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        Set<Integer> seen = new HashSet<>();
        Set<String> output = new HashSet<>(); // To avoid duplicate pairs

        for (int num : arr) {
            int complement = targetSum - num;

            if (seen.contains(complement)) {
                // Sort the pair to avoid duplicates like (3,7) and (7,3)
                int min = Math.min(num, complement);
                int max = Math.max(num, complement);
                output.add("(" + min + ", " + max + ")");
            }
            seen.add(num);
        }

        if (output.isEmpty()) {
            System.out.println("No pairs found with sum " + targetSum);
        } else {
            System.out.println("Pairs with sum " + targetSum + ": " + output);
        }
    }

    public static void main(String[] args) {
        int[] numbers = {2, 4, 3, 7, 5, -1, 8, 6};
        int target = 7;

        System.out.println("Array: " + Arrays.toString(numbers));
        findPairs(numbers, target);
    }
}
