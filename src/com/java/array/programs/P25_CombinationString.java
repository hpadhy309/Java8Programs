package com.java.array.programs;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class P25_CombinationString {
    private static void generateCombinations(String prefix, String remaining, Set<String> results) {
        if (!prefix.isEmpty()) {
            results.add(prefix); // Add non-empty combination
        }
        for (int i = 0; i < remaining.length(); i++) {
            generateCombinations(
                    prefix + remaining.charAt(i),
                    remaining.substring(i + 1),
                    results
            );
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        // Validate input
        if (input.isEmpty()) {
            System.out.println("Error: String cannot be empty.");
            return;
        }

        Set<String> combinations = new HashSet<>();
        generateCombinations("", input, combinations);

        // Display results
        System.out.println("All possible combinations:");
        combinations.forEach(System.out::println);

        scanner.close();
    }
}
