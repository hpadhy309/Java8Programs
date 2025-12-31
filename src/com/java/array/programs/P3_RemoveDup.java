package com.java.array.programs;

import java.util.Arrays;

public class P3_RemoveDup {

        public static void main(String[] args) {
            int[] numbers = {1, 2, 2, 3, 4, 4, 5};

            int[] unique = Arrays.stream(numbers)
                    .distinct()
                    .toArray();

            System.out.println("Unique Elements: " + Arrays.toString(unique));

        }
}
