package com.java.array.programs;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.Scanner;

public class P17_TripletSumFinder {
    // Method to find and print all triplets
    public static void findTriplets(int[] arr, int target) {
        if (arr == null || arr.length < 3) {
            System.out.println("Array must have at least 3 elements.");
            return;
        }

        Arrays.sort(arr); // Sort array for two-pointer approach
        boolean found = false;

        for (int i = 0; i < arr.length - 2; i++) {
            // Skip duplicate first elements
            if (i > 0 && arr[i] == arr[i - 1]) continue;

            int left = i + 1;
            int right = arr.length - 1;

            while (left < right) {
                int sum = arr[i] + arr[left] + arr[right];

                if (sum == target) {
                    System.out.printf("Triplet: (%d, %d, %d)%n", arr[i], arr[left], arr[right]);
                    found = true;

                    // Skip duplicates for left and right
                    while (left < right && arr[left] == arr[left + 1]) left++;
                    while (left < right && arr[right] == arr[right - 1]) right--;

                    left++;
                    right--;
                } else if (sum < target) {
                    left++;
                } else {
                    right--;
                }
            }
        }

        if (!found) {
            System.out.println("No triplets found with the given sum.");
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();
            if (n < 3) {
                System.out.println("Array must have at least 3 elements.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Input target sum
            System.out.print("Enter target sum: ");
            int target = sc.nextInt();

            // Find triplets
            findTriplets(arr, target);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
