package com.java.array.programs;

import java.util.Arrays;

public class P12_MoveZerosToStart {
    public static void moveZerosToStart(int[] arr) {
        if (arr == null || arr.length == 0) {
            return; // Nothing to do
        }

        int n = arr.length;
        int insertPos = n - 1; // Position to insert non-zero elements from the end

        // Traverse from end to start, moving non-zero elements to the end
        for (int i = n - 1; i >= 0; i--) {
            if (arr[i] != 0) {
                arr[insertPos--] = arr[i];
            }
        }

        // Fill the remaining positions at the start with zeros
        while (insertPos >= 0) {
            arr[insertPos--] = 0;
        }
    }

    public static void main(String[] args) {
        int[] arr = {0, 1, 0, 3, 12, 0, 5};

        System.out.println("Original array: " + Arrays.toString(arr));
        moveZerosToStart(arr);
        System.out.println("After moving zeros to start: " + Arrays.toString(arr));
    }

}
