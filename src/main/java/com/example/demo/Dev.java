package com.example.demo;

import java.util.Scanner;
import java.util.Arrays;

public class Dev {

    // Reverse a string helper
    private static String reverse(String s) {
        if (s == null) return null;
        return new StringBuilder(s).reverse().toString();
    }

    public static void main(String[] args) {
        String first, second;

        // If two arguments provided, use them. Otherwise prompt the user.
        if (args != null && args.length >= 2) {
            first = args[0];
            second = args[1];
        } else {
            Scanner scanner = new Scanner(System.in);
            System.out.print("Enter first string: ");
            first = scanner.nextLine();
            System.out.print("Enter second string: ");
            second = scanner.nextLine();
            scanner.close();
        }

        // Reverse both inputs
        String revFirst = reverse(first);
        String revSecond = reverse(second);

        // Sort the two reversed strings (case-insensitive)
        String[] arr = new String[] { revFirst, revSecond };
        Arrays.sort(arr, String.CASE_INSENSITIVE_ORDER);

        // Output
        System.out.println("Reversed strings (sorted):");
        System.out.println(arr[0]);
        System.out.println(arr[1]);
    }
}
