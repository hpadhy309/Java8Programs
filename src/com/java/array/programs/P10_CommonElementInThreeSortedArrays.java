package com.java.array.programs;

import java.util.ArrayList;
import java.util.List;

public class P10_CommonElementInThreeSortedArrays {
    public static List<Integer> findCommonElements(int[] arr1, int[] arr2, int[] arr3) {
        List<Integer> common = new ArrayList<>();
        int i = 0, j = 0, k = 0;

        // Traverse all arrays simultaneously
        while (i < arr1.length && j < arr2.length && k < arr3.length) {
            // If all three elements are equal
            if (arr1[i] == arr2[j] && arr2[j] == arr3[k]) {
                // Avoid adding duplicates
                if (common.isEmpty() || common.get(common.size() - 1) != arr1[i]) {
                    common.add(arr1[i]);
                }
                i++;
                j++;
                k++;
            }
            // Move the pointer with the smallest value
            else if (arr1[i] < arr2[j]) {
                i++;
            } else if (arr2[j] < arr3[k]) {
                j++;
            } else {
                k++;
            }
        }
        return common;
    }

    public static void main(String[] args) {
        // Example sorted arrays
        int[] arr1 = {1, 5, 5, 10, 20, 40, 80};
        int[] arr2 = {5, 5, 6, 7, 20, 80, 100};
        int[] arr3 = {3, 4, 5, 5, 15, 20, 30, 70, 80, 120};

        // Validate input arrays
        if (arr1 == null || arr2 == null || arr3 == null) {
            System.out.println("Error: One or more arrays are null.");
            return;
        }

        List<Integer> result = findCommonElements(arr1, arr2, arr3);

        if (result.isEmpty()) {
            System.out.println("No common elements found.");
        } else {
            System.out.println("Common elements: " + result);
        }
    }
}
