// FindDuplicateElementsInArray.java
// Finds and prints the elements that appear more than once in an array.
// Each duplicate value is printed only once, in the order it first repeats.

import java.util.ArrayList;
import java.util.List;

public class FindDuplicateElementsInArray {

    // Returns the list of values that occur more than once in arr.
    public static List<Integer> findDuplicates(int[] arr) {
        List<Integer> duplicates = new ArrayList<Integer>();
        for (int i = 0; i < arr.length; i++) {
            boolean seenBefore = false;
            for (int j = 0; j < i; j++) {
                if (arr[j] == arr[i]) {
                    seenBefore = true;
                    break;
                }
            }
            if (seenBefore) {
                continue; // already recorded as a duplicate
            }
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] == arr[i]) {
                    duplicates.add(arr[i]);
                    break;
                }
            }
        }
        return duplicates;
    }

    public static void main(String[] args) {
        int[] arr1 = {1, 2, 3, 2, 4, 5, 3, 1};
        System.out.println("Duplicates in {1, 2, 3, 2, 4, 5, 3, 1}: "
                + findDuplicates(arr1));

        int[] arr2 = {5, 5, 5, 5};
        System.out.println("Duplicates in {5, 5, 5, 5}: "
                + findDuplicates(arr2));

        int[] arr3 = {1, 2, 3, 4};
        System.out.println("Duplicates in {1, 2, 3, 4}: "
                + findDuplicates(arr3));

        int[] arr4 = {7};
        System.out.println("Duplicates in {7}: " + findDuplicates(arr4));
    }
}
