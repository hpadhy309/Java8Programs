package com.java.array.programs;

import java.util.Scanner;

public class P36_IntegerToBinary {
    // Method 1: Using built-in Java method
    public static String toBinaryBuiltIn(int number) {
        return Integer.toBinaryString(number);
    }

    // Method 2: Manual conversion (without using built-in)
    public static String toBinaryManual(int number) {
        if (number == 0) return "0";

        boolean isNegative = number < 0;
        int num = Math.abs(number);
        StringBuilder binary = new StringBuilder();

        while (num > 0) {
            binary.append(num % 2);
            num /= 2;
        }

        if (isNegative) {
            binary.append(" (negative number, magnitude shown)");
        }

        return binary.reverse().toString();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter an integer: ");
        if (!scanner.hasNextInt()) {
            System.out.println("Invalid input. Please enter a valid integer.");
            return;
        }

        int number = scanner.nextInt();

        // Using built-in method
        String binaryBuiltIn = toBinaryBuiltIn(number);

        // Using manual method
        String binaryManual = toBinaryManual(number);

        System.out.println("Binary (built-in): " + binaryBuiltIn);
        System.out.println("Binary (manual):   " + binaryManual);

        scanner.close();
    }

}
