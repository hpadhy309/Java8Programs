package com.java.array.programs;

import java.util.HashSet;
import java.util.Scanner;
import java.util.Set;

public class P16_TwoSumFinder {
    public static boolean findTwoSum(int[] nums, int target) {
        if (nums == null || nums.length < 2) {
            System.out.println("Array must contain at least two elements.");
            return false;
        }

        Set<Integer> seen = new HashSet<>();
        for (int num : nums) {
            int complement = target - num;
            if (seen.contains(complement)) {
                System.out.printf("Pair found: %d + %d = %d%n", complement, num, target);
                return true;
            }
            seen.add(num);
        }
        System.out.println("No pair found with the given target sum.");
        return false;
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Input array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();
            if (n <= 0) {
                System.out.println("Array size must be positive.");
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

            // Find two sum
            findTwoSum(arr, target);

        } catch (Exception e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
