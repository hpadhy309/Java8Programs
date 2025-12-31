package com.java.array.programs;

import java.util.Arrays;

public class P2_MaxMinAry {
    public static void main(String[] args) {
        int[] numbers = {42, 7, 19, 73, 5};

        int max = Arrays.stream(numbers).max().orElseThrow(() -> new RuntimeException("Array is empty"));
        int min = Arrays.stream(numbers).min().orElseThrow(() -> new RuntimeException("Array is empty"));

        System.out.println("Max: " + max);
        System.out.println("Min: " + min);

    }
}
