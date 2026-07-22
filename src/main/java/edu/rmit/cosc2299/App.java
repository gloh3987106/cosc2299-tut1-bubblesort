package edu.rmit.cosc2299;

import java.util.Arrays;

public class App {

    public static void main(String[] args) {
        Integer[][] samples = {
                {70, 61, 72, 83, 38},
                {7, 2, 76, 4, 99},
                {28, 9, 13, 78, 19},
                {68, 84, 41, 62, 18},
                {37, 57, 40, 13, 50}
        };

        for (Integer[] sample : samples) {
            Integer[] sorted = BubbleSort.sort(sample);
            System.out.println("Original: " + Arrays.toString(sample));
            System.out.println("Sorted:   " + Arrays.toString(sorted));
            System.out.println();
        }
    }
}
