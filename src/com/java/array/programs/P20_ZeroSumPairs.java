package com.java.array.programs;

import java.util.HashSet;
import java.util.Set;

public class P20_ZeroSumPairs {
    // Method to find and print all unique pairs with sum = 0
    public static void findZeroSumPairs(int[] arr) {
        if (arr == null || arr.length < 2) {
            System.out.println("Array must have at least two elements.");
            return;
        }

        Set<Integer> seen = new HashSet<>();
        Set<String> printedPairs = new HashSet<>();

        for (int num : arr) {
            int complement = -num; // The number needed to make sum zero

            if (seen.contains(complement)) {
                // Sort the pair to avoid duplicates like (3, -3) and (-3, 3)
                int first = Math.min(num, complement);
                int second = Math.max(num, complement);
                String pairKey = first + "," + second;

                if (!printedPairs.contains(pairKey)) {
                    System.out.println("(" + first + ", " + second + ")");
                    printedPairs.add(pairKey);
                }
            }
            seen.add(num);
        }

        if (printedPairs.isEmpty()) {
            System.out.println("No pairs found with sum = 0.");
        }
    }

    public static void main(String[] args) {
        int[] numbers = {2, -2, 3, 1, -1, 4, -3, 0, 0};

        System.out.println("Pairs with sum = 0:");
        findZeroSumPairs(numbers);
    }
}
