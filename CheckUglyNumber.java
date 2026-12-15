// Check whether a number is an ugly number.
// An ugly number is a positive number whose prime factors are only 2, 3 and 5.
// By convention, 1 is treated as an ugly number.
public class CheckUglyNumber {
    static boolean isUgly(int n) {
        if (n <= 0) {
            return false;
        }
        int[] factors = {2, 3, 5};
        for (int factor : factors) {
            while (n % factor == 0) {
                n /= factor;
            }
        }
        return n == 1;
    }

    public static void main(String[] args) {
        int[] numbers = {1, 6, 8, 14, 30, 7};
        for (int n : numbers) {
            System.out.println(n + " is " + (isUgly(n) ? "an ugly number" : "not an ugly number"));
        }
    }
}
