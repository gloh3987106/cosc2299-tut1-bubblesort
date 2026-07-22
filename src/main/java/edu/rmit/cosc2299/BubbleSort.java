package edu.rmit.cosc2299;

import java.util.Arrays;

public class BubbleSort {

    public static Integer[] sort(Integer[] a) {
        if (a == null) {
            throw new IllegalArgumentException("Array must not be null");
        }

        Integer[] result = Arrays.copyOf(a, a.length);
        int n = result.length;

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - i - 1; j++) {
                if (result[j] > result[j + 1]) {
                    Integer temp = result[j];
                    result[j] = result[j + 1];
                    result[j + 1] = temp;
                }
            }
        }

        return result;
    }
}
