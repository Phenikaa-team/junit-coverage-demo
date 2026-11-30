package com.example;

import java.util.Arrays;

public class NumberProcessor {

    /**
     * Calculates the sum of all positive even numbers in the given array.
     * Returns -1 if the array is null or empty.
     */
    public static int sumPositiveEvens(int[] numbers) {
        if (numbers == null || numbers.length == 0) {
            return -1;
        }

        int sum = 0;
        for (int num : numbers) {
            if (num > 0 && num % 2 == 0) {
                sum += num;
            }
        }
        return sum;
    }

    public static void main(String[] args) {
        int[] sample1 = {-3, 1, 2, 4, 5, 6};
        int[] sample2 = {};

        System.out.println("Input: " + Arrays.toString(sample1) + " -> Sum of positive evens: " + sumPositiveEvens(sample1));
        System.out.println("Input: " + Arrays.toString(sample2) + " -> Sum of positive evens: " + sumPositiveEvens(sample2));
    }
}
