package sample.java8.coding.programs;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Prg2_RemoveDup {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "Java", "Kotlin", "Python");

        List<String> uniqueStrngs = listOfStrings.stream().distinct().collect(Collectors.toList());

        System.out.println(uniqueStrngs);
    }
}
