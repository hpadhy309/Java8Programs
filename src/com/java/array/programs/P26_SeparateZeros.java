package com.java.array.programs;

import java.util.Arrays;
import java.util.Scanner;

public class P26_SeparateZeros {
    // Function to segregate 0s and 1s in-place
    public static void segregateZerosOnes(int[] arr) {
        if (arr == null) {
            throw new IllegalArgumentException("Array cannot be null");
        }

        int left = 0;                  // Pointer from start
        int right = arr.length - 1;    // Pointer from end

        while (left < right) {
            // Move left pointer until a 1 is found
            while (left < right && arr[left] == 0) {
                left++;
            }
            // Move right pointer until a 0 is found
            while (left < right && arr[right] == 1) {
                right--;
            }
            // Swap misplaced 1 on left with 0 on right
            if (left < right) {
                int temp = arr[left];
                arr[left] = arr[right];
                arr[right] = temp;
                left++;
                right--;
            }
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter array elements (only 0s and 1s) separated by space: ");
            String[] input = sc.nextLine().trim().split("\\s+");

            // Parse and validate input
            int[] arr = Arrays.stream(input)
                    .mapToInt(Integer::parseInt)
                    .peek(num -> {
                        if (num != 0 && num != 1) {
                            throw new IllegalArgumentException("Array must contain only 0s and 1s");
                        }
                    })
                    .toArray();

            segregateZerosOnes(arr);

            System.out.println("Array after segregation: " + Arrays.toString(arr));

        } catch (NumberFormatException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } catch (IllegalArgumentException e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }

    }}
