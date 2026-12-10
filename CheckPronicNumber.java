// CheckPronicNumber.java - check whether a number is a pronic number.
// A pronic number is the product of two consecutive integers: n = k * (k + 1).
// The first pronic numbers are 0, 2, 6, 12, 20, 30, 42, 56, 72, 90, 110.
// For example 6 = 2 * 3, 20 = 4 * 5, 42 = 6 * 7.

public class CheckPronicNumber {

    // Returns true if the number is a pronic number.
    // Negative numbers are never pronic numbers.
    public static boolean isPronic(int number) {
        if (number < 0) {
            return false;
        }
        for (int k = 0; k * (k + 1) <= number; k++) {
            if (k * (k + 1) == number) {
                return true;
            }
        }
        return false;
    }

    // Returns the k such that number = k * (k + 1), or -1 if not pronic.
    public static int pronicFactor(int number) {
        if (number < 0) {
            return -1;
        }
        for (int k = 0; k * (k + 1) <= number; k++) {
            if (k * (k + 1) == number) {
                return k;
            }
        }
        return -1;
    }

    public static void main(String[] args) {
        int[] samples = {0, 2, 6, 12, 20, 42, 90, 7, 10, 15, 25, -6};
        for (int n : samples) {
            if (isPronic(n)) {
                int k = pronicFactor(n);
                System.out.println(n + " is a pronic number (" + k + " * " + (k + 1) + ").");
            } else {
                System.out.println(n + " is not a pronic number.");
            }
        }
    }
}
