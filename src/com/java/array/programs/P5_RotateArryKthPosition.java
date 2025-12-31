package com.java.array.programs;

import java.util.Arrays;
import java.util.stream.Stream;

public class P5_RotateArryKthPosition {
    public static void main(String[] args) {
        Integer[] arr = {1, 2, 3, 4, 5};
        int k = 2; // rotate right by 2

        if (arr.length == 0) {
            System.out.println("Empty array.");
            return;
        }

        k = k % arr.length; // handle k > length

        Integer[] rotated = Stream.concat(
                Arrays.stream(arr).skip(arr.length - k),
                Arrays.stream(arr).limit(arr.length - k)
        ).toArray(Integer[]::new);

        System.out.println("Rotated Array: " + Arrays.toString(rotated));
    }
}
