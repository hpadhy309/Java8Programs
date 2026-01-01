package sample.java8.coding.programs;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class Pr15_SortIncreasingOrder {
    public static void main(String[] args) {
        List<String> listOfStrings = Arrays.asList("Java", "Python", "C#", "HTML", "Kotlin", "C++", "COBOL", "C");

        listOfStrings.stream().sorted(Comparator.comparing(String::length)).forEach(System.out::println);
    }
}



