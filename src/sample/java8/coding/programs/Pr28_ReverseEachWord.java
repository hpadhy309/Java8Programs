package sample.java8.coding.programs;

import java.util.Arrays;
import java.util.stream.Collectors;

public class P21_ReverseEachWord {
    public static void main(String[] args) {
        String str = "Java Concept Of The Day";

        String reversedStr = Arrays.stream(str.split(" "))
                .map(word -> new StringBuffer(word).reverse())
                .collect(Collectors.joining(" "));

        System.out.println(reversedStr);
    }
}
