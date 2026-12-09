// CheckKaprekarNumber.java - check whether a number is a Kaprekar number.
// A Kaprekar number's square can be split into two parts that add up to
// the number itself. For example 45 is Kaprekar because 45 * 45 = 2025
// and 20 + 25 = 45. 9 is Kaprekar (81 -> 8 + 1 = 9) and so is 297
// (88209 -> 88 + 209 = 297). 10 is not (100 -> 10 + 0 = 10, but the
// split must use both parts, so a zero right part does not count).

public class CheckKaprekarNumber {

    // Returns true if the number is a Kaprekar number.
    public static boolean isKaprekar(int number) {
        if (number < 1) {
            return false;
        }
        long square = (long) number * number;
        int digits = String.valueOf(number).length();
        long divisor = 1;
        for (int i = 0; i < digits; i++) {
            divisor *= 10;
        }
        long right = square % divisor;
        long left = square / divisor;
        // The right part must be non-zero: a split like 100 -> 10 + 0
        // would otherwise make every power of 10 "Kaprekar".
        return right != 0 && left + right == number;
    }

    public static void main(String[] args) {
        int[] samples = {9, 45, 55, 99, 297, 703, 1, 10, 13, 0};
        for (int n : samples) {
            System.out.println(n + (isKaprekar(n) ? " is a Kaprekar number."
                                                   : " is not a Kaprekar number."));
        }
    }
}
