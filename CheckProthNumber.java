// Check whether a number is a Proth number.
// A Proth number is of the form k * 2^n + 1, where k is odd and k < 2^n.
public class CheckProthNumber {
    static boolean isProth(long n) {
        if (n < 3) {
            return false;
        }
        long m = n - 1;
        // m = k * 2^n with k odd: strip all factors of 2.
        long powerOfTwo = 1;
        while (m % 2 == 0) {
            m /= 2;
            powerOfTwo *= 2;
        }
        long k = m;
        return k < powerOfTwo;
    }

    public static void main(String[] args) {
        long[] tests = {3, 5, 9, 13, 17, 25, 41, 4, 10, 100, 1};
        for (long n : tests) {
            System.out.println(n + (isProth(n) ? " is a Proth number"
                    : " is not a Proth number"));
        }
    }
}
