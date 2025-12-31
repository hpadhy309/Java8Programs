package com.java.array.programs;

import java.util.Scanner;

public class P30_BinaryAddition {
    // Method to validate if a string is a valid binary number
    private static boolean isValidBinary(String binary) {
        return binary != null && binary.matches("[01]+");
    }

    // Method to add two binary strings
    private static String addBinary(String a, String b) {
        StringBuilder result = new StringBuilder();

        int i = a.length() - 1;
        int j = b.length() - 1;
        int carry = 0;

        // Loop until both strings are processed
        while (i >= 0 || j >= 0 || carry > 0) {
            int sum = carry;

            if (i >= 0) sum += a.charAt(i--) - '0';
            if (j >= 0) sum += b.charAt(j--) - '0';

            result.append(sum % 2); // Append the binary digit
            carry = sum / 2;        // Calculate carry
        }

        return result.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter first binary number: ");
        String binary1 = scanner.nextLine().trim();

        System.out.print("Enter second binary number: ");
        String binary2 = scanner.nextLine().trim();

        // Validate inputs
        if (!isValidBinary(binary1) || !isValidBinary(binary2)) {
            System.out.println("Error: Please enter valid binary numbers (only 0s and 1s).");
            return;
        }

        // Perform binary addition
        String sum = addBinary(binary1, binary2);

        System.out.println("Sum of " + binary1 + " and " + binary2 + " is: " + sum);
    }
}
