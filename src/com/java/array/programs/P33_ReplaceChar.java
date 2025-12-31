package com.java.array.programs;

import java.util.Scanner;

public class P33_ReplaceChar {
    public static void main(String[] args) {
    }
    Scanner sc = new Scanner(System.in);

    // Input string
   // System.out.print("Enter a string: ");
    String input = sc.nextLine();

    // Replace all 'o' with '$'
    // String.replace() returns a new string (strings are immutable in Java)
    String replaced = input.replace("o", "$");

  //  System.out.println("Modified string: " + replaced);

}
