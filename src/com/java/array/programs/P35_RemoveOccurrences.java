package com.java.array.programs;

import java.util.Arrays;
import java.util.Scanner;

public class P35_RemoveOccurrences {
    // Method to remove all occurrences of a given element from an array
    public static int[] removeAllOccurrences(int[] arr, int key) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }

        // Count how many elements are NOT equal to key
        int count = 0;
        for (int num : arr) {
            if (num != key) {
                count++;
            }
        }

        // If all elements are removed, return an empty array
        if (count == 0) {
            return new int[0];
        }

        // Create a new array with only the remaining elements
        int[] result = new int[count];
        int index = 0;
        for (int num : arr) {
            if (num != key) {
                result[index++] = num;
            }
        }

        return result;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter array size: ");
            int n = sc.nextInt();
            if (n < 0) {
                System.out.println("Array size cannot be negative.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input element to remove
            System.out.print("Enter element to remove: ");
            int key = sc.nextInt();

            // Remove occurrences
            int[] updatedArray = removeAllOccurrences(arr, key);

            // Display result
            System.out.println("Array after removing all occurrences of " + key + ": "
                    + Arrays.toString(updatedArray));

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }

}
