package com.java.array.programs;

import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;
import java.util.stream.Collectors;

public class P24_SecondSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        try {
            // Read array size
            System.out.print("Enter number of elements: ");
            int n = sc.nextInt();

            if (n < 2) {
                System.out.println("Array must have at least two elements.");
                return;
            }

            int[] arr = new int[n];
            System.out.println("Enter " + n + " integers:");
            for (int i = 0; i < n; i++) {
                arr[i] = sc.nextInt();
            }

            // Find smallest and second smallest using Java 8 Streams
            List<Integer> distinctSorted = Arrays.stream(arr)
                    .distinct() // remove duplicates
                    .sorted()   // sort ascending
                    .boxed()    // convert int to Integer
                    .collect(Collectors.toList());

            if (distinctSorted.size() < 2) {
                System.out.println("Array must have at least two distinct elements.");
                return;
            }

            int smallest = distinctSorted.get(0);
            int secondSmallest = distinctSorted.get(1);

            System.out.println("Smallest: " + smallest);
            System.out.println("Second Smallest: " + secondSmallest);

        } catch (InputMismatchException e) {
            System.out.println("Invalid input. Please enter integers only.");
        } finally {
            sc.close();
        }
    }
}
