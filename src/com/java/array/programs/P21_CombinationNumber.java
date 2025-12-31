package com.java.array.programs;

import java.math.BigInteger;
import java.util.Scanner;

public class P21_CombinationNumber {

    // Method to compute factorial using BigInteger
    private static BigInteger factorial(int num) {
        BigInteger result = BigInteger.ONE;
        for (int i = 2; i <= num; i++) {
            result = result.multiply(BigInteger.valueOf(i));
        }
        return result;
    }

    // Method to compute nCr
    private static BigInteger combination(int n, int r) {
        if (r > n) {
            throw new IllegalArgumentException("r cannot be greater than n.");
        }
        return factorial(n).divide(factorial(r).multiply(factorial(n - r)));
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        try {
            System.out.print("Enter n (total items): ");
            int n = scanner.nextInt();

            System.out.print("Enter r (items to choose): ");
            int r = scanner.nextInt();

            // Validate inputs
            if (n < 0 || r < 0) {
                System.out.println("n and r must be non-negative integers.");
                return;
            }

            BigInteger result = combination(n, r);
            System.out.println("C(" + n + ", " + r + ") = " + result);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            scanner.close();
        }
    }
}
