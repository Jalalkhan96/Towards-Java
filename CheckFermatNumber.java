// Check whether a number is a Fermat number.
// A Fermat number is of the form 2^(2^n) + 1: 3, 5, 17, 257, 65537, ...
public class CheckFermatNumber {
    static boolean isFermat(long n) {
        if (n < 3) {
            return false;
        }
        long m = n - 1;
        // m must be a power of two, and its exponent must be a power of two.
        if ((m & (m - 1)) != 0) {
            return false;
        }
        long exponent = Long.numberOfTrailingZeros(m);
        return exponent == 0 || (exponent & (exponent - 1)) == 0;
    }

    public static void main(String[] args) {
        long[] tests = {3, 5, 17, 257, 65537, 9, 10, 100, 1};
        for (long n : tests) {
            System.out.println(n + (isFermat(n) ? " is a Fermat number"
                    : " is not a Fermat number"));
        }
    }
}
