package com.java.array.programs;

import java.util.InputMismatchException;
import java.util.Scanner;
import java.util.stream.Stream;

public class P32_FibonacciSeries {// Iterative method for Fibonacci series
    public static void printFibonacciIterative(int n) {
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            return;
        }

        long first = 0, second = 1;
        System.out.print("Fibonacci Series (Iterative): ");
        for (int i = 1; i <= n; i++) {
            System.out.print(first + (i < n ? ", " : ""));
            long next = first + second;
            first = second;
            second = next;
        }
        System.out.println();
    }

    // Java 8 Stream method for Fibonacci series
    public static void printFibonacciStream(int n) {
        if (n <= 0) {
            System.out.println("Please enter a positive integer greater than 0.");
            return;
        }

        System.out.print("Fibonacci Series (Java 8 Stream): ");
        Stream.iterate(new long[]{0, 1}, t -> new long[]{t[1], t[0] + t[1]})
                .limit(n)
                .map(t -> t[0])
                .forEach(num -> System.out.print(num + " "));
        System.out.println();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        try {
            System.out.print("Enter the number of terms: ");
            int n = scanner.nextInt();

            printFibonacciIterative(n);
            printFibonacciStream(n);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter a valid integer.");
        } finally {
            scanner.close();
        }
    }
}
