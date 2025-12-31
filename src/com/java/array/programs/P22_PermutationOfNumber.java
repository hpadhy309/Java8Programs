package com.java.array.programs;

import java.util.Scanner;

public class P22_PermutationOfNumber {

    // Method to calculate factorial
    private static long factorial(int num) {
        long fact = 1;
        for (int i = 2; i <= num; i++) {
            fact *= i;
        }
        return fact;
    }

    // Method to calculate permutation P(n, r)
    private static long permutation(int n, int r) {
        if (r > n) {
            throw new IllegalArgumentException("r cannot be greater than n.");
        }
        return factorial(n) / factorial(n - r);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter n (total items): ");
            int n = sc.nextInt();

            System.out.print("Enter r (items to arrange): ");
            int r = sc.nextInt();

            // Validate inputs
            if (n < 0 || r < 0) {
                System.out.println("n and r must be non-negative integers.");
                return;
            }

            long result = permutation(n, r);
            System.out.printf("P(%d, %d) = %d%n", n, r, result);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}