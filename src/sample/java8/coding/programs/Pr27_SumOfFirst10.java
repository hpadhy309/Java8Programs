package sample.java8.coding.programs;

import java.util.stream.IntStream;

public class P22_SumOfFirst10 {
    public static void main(String[] args) {
        int sum = IntStream.range(1, 11).sum();

        System.out.println(sum);
    }
}
