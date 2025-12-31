package com.java.array.programs;

import java.util.Scanner;

public class P28_MissingLetterFinder {
    public static char findMissingLetter(char[] letters) {
        if (letters == null || letters.length < 2) {
            throw new IllegalArgumentException("Array must contain at least two letters.");
        }

        for (int i = 0; i < letters.length - 1; i++) {
            // If the next letter is not exactly +1 in ASCII, we found the gap
            if (letters[i + 1] - letters[i] != 1) {
                return (char) (letters[i] + 1);
            }
        }

        throw new IllegalArgumentException("No missing letter found in the sequence.");
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter consecutive letters (e.g., a b c e): ");
            String input = sc.nextLine().trim();

            // Convert input to char array
            String[] parts = input.split("\\s+");
            char[] letters = new char[parts.length];
            for (int i = 0; i < parts.length; i++) {
                if (parts[i].length() != 1 || !Character.isLetter(parts[i].charAt(0))) {
                    System.out.println("Invalid input: Only single letters allowed.");
                    return;
                }
                letters[i] = parts[i].charAt(0);
            }

            char missing = findMissingLetter(letters);
            System.out.println("Missing letter: " + missing);

        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
}}
