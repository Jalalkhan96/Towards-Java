// SortArrayInAscendingOrder.java - sort an integer array in ascending
// order using bubble sort, and print the result.

public class SortArrayInAscendingOrder {

    // Sorts the array in place in ascending order (bubble sort).
    public static void sortAscending(int[] arr) {
        int n = arr.length;
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (arr[j] > arr[j + 1]) {
                    int temp = arr[j];
                    arr[j] = arr[j + 1];
                    arr[j + 1] = temp;
                }
            }
        }
    }

    // Prints an array on one line, space separated.
    public static void printArray(int[] arr) {
        for (int i = 0; i < arr.length; i++) {
            System.out.print(arr[i]);
            if (i < arr.length - 1) {
                System.out.print(" ");
            }
        }
        System.out.println();
    }

    public static void main(String[] args) {
        int[] first = {5, 2, 9, 1, 7};
        int[] second = {3, 3, 1, 2, 2};
        int[] third = {1, 2, 3, 4, 5};

        System.out.print("Before: ");
        printArray(first);
        sortAscending(first);
        System.out.print("After:  ");
        printArray(first);

        sortAscending(second);
        System.out.print("Sorted: ");
        printArray(second);

        sortAscending(third);
        System.out.print("Already sorted stays: ");
        printArray(third);
    }
}
