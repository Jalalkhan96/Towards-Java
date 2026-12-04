// SortArrayInDescendingOrder.java
// Sorts an array of integers in descending order (largest first)
// using selection sort. For example {5, 2, 9, 1, 7} becomes
// {9, 7, 5, 2, 1}. Equal values keep their relative order is not
// guaranteed; duplicates stay together, e.g. {3, 3, 1, 2} becomes
// {3, 3, 2, 1}.

public class SortArrayInDescendingOrder {

    // Sorts the given array in place, largest first.
    public static void sortDescending(int[] arr) {
        for (int i = 0; i < arr.length - 1; i++) {
            int maxIndex = i;
            for (int j = i + 1; j < arr.length; j++) {
                if (arr[j] > arr[maxIndex]) {
                    maxIndex = j;
                }
            }
            int temp = arr[i];
            arr[i] = arr[maxIndex];
            arr[maxIndex] = temp;
        }
    }

    public static void printArray(int[] arr) {
        System.out.print("{");
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(", ");
            }
        }
        System.out.println("}");
    }

    public static void main(String[] args) {
        int[][] tests = {
            {5, 2, 9, 1, 7},
            {3, 3, 1, 2},
            {1, 2, 3, 4, 5},
            {10},
            {}
        };
        for (int[] arr : tests) {
            System.out.print("Before: ");
            printArray(arr);
            sortDescending(arr);
            System.out.print("After:  ");
            printArray(arr);
            System.out.println();
        }
    }
}
