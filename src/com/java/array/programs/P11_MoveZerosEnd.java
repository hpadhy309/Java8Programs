package com.java.array.programs;

import java.util.Arrays;

public class P11_MoveZerosEnd {
    // Method to move all zeros to the end of the array
    public static void moveZeros(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Input array cannot be null");
        }

        int n = arr.length;
        int count = 0; // Index for placing non-zero elements

        // First pass: move all non-zero elements to the front
        for (int i = 0; i < n; i++) {
            if (arr[i] != 0) {
                arr[count++] = arr[i];
            }
        }

        // Second pass: fill remaining positions with zeros
        while (count < n) {
            arr[count++] = 0;
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 9, 8, 4, 0, 0, 2, 7, 0, 6, 0};

        System.out.println("Original array: " + Arrays.toString(arr));
        moveZeros(arr);
        System.out.println("After moving zeros: " + Arrays.toString(arr));

    }
}