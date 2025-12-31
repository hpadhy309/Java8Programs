package com.java.array.programs;

import java.util.Scanner;

public class P14_AverageExcludingMaxMean {// Method to calculate average excluding min and max
    public static double averageExcludingMinMax(int[] arr) {
        if (arr.length < 3) {
            throw new IllegalArgumentException("Array must have at least 3 elements.");
        }

        int min = arr[0];
        int max = arr[0];
        int sum = 0;

        // Find sum, min, and max in one pass
        for (int num : arr) {
            sum += num;
            if (num < min) min = num;
            if (num > max) max = num;
        }

        // Subtract one occurrence of min and max from sum
        sum -= min;
        sum -= max;

        // Average of remaining elements
        return (double) sum / (arr.length - 2);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n < 3) {
                System.out.println("Error: Need at least 3 numbers.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            double avg = averageExcludingMinMax(arr);
            System.out.printf("Average excluding min and max: %.2f%n", avg);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }

}
