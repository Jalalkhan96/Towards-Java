// CheckAutomorphicNumber.java
// An automorphic number is a number whose square ends with the number
// itself. For example 5 is automorphic because 5 * 5 = 25 ends in 5,
// 25 is automorphic because 25 * 25 = 625 ends in 25, and 76 is
// automorphic because 76 * 76 = 5776 ends in 76. 7 is not (7 * 7 = 49).

public class CheckAutomorphicNumber {

    // Returns true if the number is an automorphic number.
    public static boolean isAutomorphic(int number) {
        if (number < 0) {
            return false;
        }
        long square = (long) number * number;
        long divisor = 1;
        int n = number;
        if (n == 0) {
            divisor = 10;
        }
        while (n > 0) {
            divisor *= 10;
            n = n / 10;
        }
        return square % divisor == number;
    }

    public static void main(String[] args) {
        int[] tests = {5, 6, 25, 76, 7, 12, 13, 0, 1};
        for (int n : tests) {
            System.out.println(n + (isAutomorphic(n) ? " is an automorphic number."
                    : " is not an automorphic number."));
        }
    }
}
