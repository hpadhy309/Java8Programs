package com.java.array.programs;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Optional;
import java.util.Scanner;
import java.util.function.Function;
import java.util.stream.Collectors;

public class P31_FirstNonRepeatedChar {
    // Method to find the first non-repeated character
    public static Optional<Character> findFirstNonRepeatedChar(String input) {
        if (input == null || input.isEmpty()) {
            return Optional.empty(); // No character to process
        }

        return input.chars() // IntStream of character codes
                .mapToObj(c -> (char) c) // Convert to Character objects
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new, // Maintain insertion order
                        Collectors.counting()
                ))
                .entrySet()
                .stream()
                .filter(entry -> entry.getValue() == 1) // Only non-repeated
                .map(Map.Entry::getKey)
                .findFirst();
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter a string: ");
        String input = scanner.nextLine();

        Optional<Character> result = findFirstNonRepeatedChar(input);

        if (result.isPresent()) {
            System.out.println("First non-repeated character: " + result.get());
        } else {
            System.out.println("No non-repeated character found.");
        }

        scanner.close();
    }
}
