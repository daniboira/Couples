package org.example;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class Main {
    public static void main(String[] args) {
        // Given an array and a target value, write a method that returns a list of couples that add up to the target value.
        int[] array = {1, 5, 0, 15, -2, 17, 10, 9};
        int target = 15;

        List<int[]> couples = findCouples(array, target);

        // Print the results.
        if (couples.isEmpty()) {
            System.out.println("No pairs found that add up to the target value.");
        } else {
            System.out.println("Found pairs:");
            for (int[] pair : couples) {
                System.out.println("(" + pair[0] + ", " + pair[1] + ")");
            }
        }
    }

    // In this example, your program should print [1, 6], [2, 3], [4, 5]
    private static List<int[]> findCouples(int[] array, int target) {
        List<int[]> newList = new ArrayList<>();
        // Map to store numbers we've seen so far and their corresponding indices.
        Map<Integer, Integer> seenNumberIndices = new HashMap<>();

        if (array == null) {
            return newList; // Return empty list for null input
        }

        // We need a traditional for-loop to get access to the index 'i'.
        for (int i = 0; i < array.length; i++) {
            int currentNum = array[i];
            // Calculate the complement needed to reach the target.
            int complement = target - currentNum;
            System.out.println("Current number: " + currentNum + ", Complement: " + complement);
            // If the complement is in our map, we've found a pair.
            if (seenNumberIndices.containsKey(complement)) {
                // Get the index of the complement and add the pair of indices to our result list.
                System.out.println("Pair found: (" + seenNumberIndices.get(complement) + ", " + i + ")");
                newList.add(new int[]{seenNumberIndices.get(complement), i});
            }

            // Add the current number and its index to the map for future checks.
            seenNumberIndices.put(currentNum, i);
        }
        return newList;
    }
}