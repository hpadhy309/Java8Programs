package com.java.array.programs;

import java.util.Arrays;
import java.util.Map;
import java.util.stream.Collectors;

public class P13_EvenOddCounterJava8 {
    public static void main(String[] args) {
        int[] numbers={11,12,13,14,15,17,20,32,35,37};

//        Map<String, Long> counts = Arrays.stream(numbers)
//                .boxed() // Convert int to Integer
//                .collect(Collectors.groupingBy(
//                        num -> num % 2 == 0 ? "Even" : "Odd",
//                        Collectors.counting()
//                ));
        // Count even and odd using Java 8 Streams
        Map<String, Long> counts = Arrays.stream(numbers)
                .boxed() // Convert int to Integer
                .collect(Collectors.groupingBy(
                        num -> num % 2 == 0 ? "Even" : "Odd",
                        Collectors.counting()
                ));

        System.out.println("Even count: " + counts.getOrDefault("Even", 0L));
        System.out.println("Odd count: " + counts.getOrDefault("Odd", 0L));
    }
}
