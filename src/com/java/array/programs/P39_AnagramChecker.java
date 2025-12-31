package com.java.array.programs;

import java.util.Scanner;
import java.util.stream.Collectors;

public class P39_AnagramChecker {
    // Method to check if two strings are anagrams
    public static boolean areAnagrams(String str1, String str2) {
        if (str1 == null || str2 == null) {
            return false; // Null strings can't be anagrams
        }

        // Remove spaces and convert to lowercase for case-insensitive comparison
        String s1 = str1.replaceAll("\\s+", "").toLowerCase();
        String s2 = str2.replaceAll("\\s+", "").toLowerCase();

        // Quick length check
        if (s1.length() != s2.length()) {
            return false;
        }

        // Sort characters using Java 8 Streams and compare
        String sorted1 = s1.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        String sorted2 = s2.chars()
                .sorted()
                .mapToObj(c -> String.valueOf((char) c))
                .collect(Collectors.joining());

        return sorted1.equals(sorted2);
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter first string: ");
            String first = scanner.nextLine();

            System.out.print("Enter second string: ");
            String second = scanner.nextLine();

            if (areAnagrams(first, second)) {
                System.out.println("✅ The strings are anagrams.");
            } else {
                System.out.println("❌ The strings are NOT anagrams.");
            }
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            scanner.close();
        }
    }
}
