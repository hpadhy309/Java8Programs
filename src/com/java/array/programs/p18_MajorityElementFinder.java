package com.java.array.programs;

import java.util.Arrays;

public class p18_MajorityElementFinder {
    // Function to find the majority element using Boyer–Moore Voting Algorithm
    public static Integer findMajorityElement(int[] nums) {
        if (nums == null || nums.length == 0) {
            return null; // No majority in empty array
        }
      //  int candidate;
        // Phase 1: Find a candidate
        int candidate = nums[0];
        int count = 1;
        for (int i = 1; i < nums.length; i++) {
            if (nums[i] == candidate) {
                count++;
            } else {
                count--;
                if (count == 0) {
                    candidate = nums[i];
                    count = 1;
                }
            }
        }

        // Phase 2: Verify the candidate
        long occurrences = Arrays.stream(nums).filter(n -> n == candidate).count();
        if (occurrences > nums.length / 2) {
            return candidate;
        }
        return null; // No majority element
    }

    public static void main(String[] args) {
        int[] nums = {2, 2, 1, 1, 2, 2, 2};

        Integer majority = findMajorityElement(nums);
        if (majority != null) {
            System.out.println("Majority element: " + majority);
        } else {
            System.out.println("No majority element found.");
        }

    }
}