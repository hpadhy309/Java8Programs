package com.java.array.programs;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class P19_LeadersInArray {
    // Method to find leaders in the array
    public static List<Integer> findLeaders(int[] arr) {
        if (arr == null || arr.length == 0) {
            return Collections.emptyList(); // Handle empty or null array
        }

        List<Integer> leaders = new ArrayList<>();
        int maxFromRight = arr[arr.length - 1];
        leaders.add(maxFromRight); // Last element is always a leader

        // Traverse from right to left
        for (int i = arr.length - 2; i >= 0; i--) {
            if (arr[i] >= maxFromRight) {
                maxFromRight = arr[i];
                leaders.add(arr[i]);
            }
        }

        // Reverse to maintain original order
        Collections.reverse(leaders);
        return leaders;
    }

    public static void main(String[] args) {
        int[] arr = {16, 17, 4, 3, 5, 2};

        // Find leaders
        List<Integer> leaders = findLeaders(arr);

        // Print using Java 8 streams
        System.out.print("Leader elements: ");
        leaders.forEach(e -> System.out.print(e + " "));
    }

}
