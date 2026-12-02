// FindSecondSmallestInArray.java
// Finds the second smallest DISTINCT element in an array.
// If no second distinct value exists (all elements equal), -1 is returned.

import java.util.Arrays;

public class FindSecondSmallestInArray {

    // Returns the second smallest distinct value, or -1 if there is none.
    public static int findSecondSmallest(int[] arr) {
        if (arr == null || arr.length < 2) {
            return -1;
        }
        int smallest = Integer.MAX_VALUE;
        int secondSmallest = Integer.MAX_VALUE;
        for (int value : arr) {
            if (value < smallest) {
                secondSmallest = smallest;
                smallest = value;
            } else if (value > smallest && value < secondSmallest) {
                secondSmallest = value;
            }
        }
        return secondSmallest == Integer.MAX_VALUE ? -1 : secondSmallest;
    }

    public static void main(String[] args) {
        int[] arr1 = {5, 9, 9, 3};
        int[] arr2 = {7, 7, 7};
        int[] arr3 = {1, 2, 3, 4, 5};
        int[] arr4 = {10, 4};

        System.out.println(Arrays.toString(arr1) + " -> second smallest: "
                + findSecondSmallest(arr1));
        System.out.println(Arrays.toString(arr2) + " -> second smallest: "
                + findSecondSmallest(arr2) + " (none)");
        System.out.println(Arrays.toString(arr3) + " -> second smallest: "
                + findSecondSmallest(arr3));
        System.out.println(Arrays.toString(arr4) + " -> second smallest: "
                + findSecondSmallest(arr4));
    }
}
