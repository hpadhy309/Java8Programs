package sample.java8.coding.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Pr6_JoinStringsWithPrefixSuffix {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Facebook", "Twitter", "YouTube", "WhatsApp", "LinkedIn");

        String joinedString = listOfStrings.stream().collect(Collectors.joining(", ", "[", "]"));

        System.out.println(joinedString);
    }
}
