package com.java.array.programs;

import java.util.Arrays;
import java.util.Collections;

public class P4_ReverseAry {
    public static void main(String[] args) {
        Integer[] numbers = {10, 20, 30, 40, 50};

        Collections.reverse(Arrays.asList(numbers));

        System.out.println("Reversed: " + Arrays.toString(numbers));

    }
}
