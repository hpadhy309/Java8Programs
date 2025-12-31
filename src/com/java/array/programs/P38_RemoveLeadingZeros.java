package com.java.array.programs;

import java.util.Scanner;

public class P38_RemoveLeadingZeros {// Method to remove leading zeros from a string
    public static String removeLeadingZeros(String str) {
        if (str == null) {
            return null; // Handle null input
        }

        // Trim spaces first
        str = str.trim();

        // If string is empty after trimming, return as is
        if (str.isEmpty()) {
            return str;
        }

        // Use regex to remove leading zeros
        String result = str.replaceFirst("^0+(?!$)", "");

        return result;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter a string (number) with leading zeros: ");
        String input = scanner.nextLine();

        String output = removeLeadingZeros(input);

        if (output == null) {
            System.out.println("Invalid input: null value");
        } else {
            System.out.println("After removing leading zeros: " + output);
        }

        scanner.close();
    }
}
