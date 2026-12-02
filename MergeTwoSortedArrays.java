// MergeTwoSortedArrays.java
// Merges two sorted arrays into one sorted array (like the merge step of
// merge sort). Either input may be empty; the result stays sorted.

import java.util.Arrays;

public class MergeTwoSortedArrays {

    // Returns a new sorted array containing all elements of both inputs.
    public static int[] merge(int[] a, int[] b) {
        int[] result = new int[a.length + b.length];
        int i = 0, j = 0, k = 0;
        while (i < a.length && j < b.length) {
            if (a[i] <= b[j]) {
                result[k++] = a[i++];
            } else {
                result[k++] = b[j++];
            }
        }
        while (i < a.length) {
            result[k++] = a[i++];
        }
        while (j < b.length) {
            result[k++] = b[j++];
        }
        return result;
    }

    public static void main(String[] args) {
        int[] a = {1, 3, 5, 7};
        int[] b = {2, 4, 6, 8};
        System.out.println(Arrays.toString(a) + " + " + Arrays.toString(b)
                + " -> " + Arrays.toString(merge(a, b)));

        int[] c = {1, 2};
        int[] d = {};
        System.out.println(Arrays.toString(c) + " + " + Arrays.toString(d)
                + " -> " + Arrays.toString(merge(c, d)));

        int[] e = {5};
        int[] f = {1, 2, 3};
        System.out.println(Arrays.toString(e) + " + " + Arrays.toString(f)
                + " -> " + Arrays.toString(merge(e, f)));
    }
}
