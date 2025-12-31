package com.java.array.programs;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class P23_PermutationString {
    // Recursive method to generate permutations
    private static void generatePermutations(String prefix, String remaining, Set<String> results) {
        if (remaining.isEmpty()) {
            results.add(prefix); // Add to set to avoid duplicates
            return;
        }
        for (int i = 0; i < remaining.length(); i++) {
            char ch = remaining.charAt(i);
            String newPrefix = prefix + ch;
            String newRemaining = remaining.substring(0, i) + remaining.substring(i + 1);
            generatePermutations(newPrefix, newRemaining, results);
        }
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Input string
        System.out.print("Enter a string: ");
        String input = scanner.nextLine().trim();

        // Input validation
        if (input.isEmpty()) {
            System.out.println("Error: String cannot be empty.");
            return;
        }

        Set<String> permutations = new HashSet<>();
        generatePermutations("", input, permutations);

        // Print results
        System.out.println("Unique permutations (" + permutations.size() + "):");
        permutations.forEach(System.out::println);

        scanner.close();
    }
}


