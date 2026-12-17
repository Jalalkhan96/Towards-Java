// A sphenic number is a positive integer that is the product of
// exactly three distinct prime numbers, e.g. 30 = 2 * 3 * 5.
public class CheckSphenicNumber {
    static boolean isSphenic(int n) {
        if (n < 30) {
            return false; // 2 * 3 * 5 = 30 is the smallest sphenic number
        }
        int distinctPrimeFactors = 0;
        int remaining = n;
        for (int p = 2; p * p <= remaining; p++) {
            if (remaining % p == 0) {
                distinctPrimeFactors++;
                if (distinctPrimeFactors > 3) {
                    return false;
                }
                while (remaining % p == 0) {
                    remaining /= p;
                }
            }
        }
        if (remaining > 1) {
            distinctPrimeFactors++;
        }
        // Sphenic numbers are square-free with exactly 3 prime factors,
        // so the product of the distinct primes must equal n itself.
        return distinctPrimeFactors == 3 && isSquareFree(n);
    }

    static boolean isSquareFree(int n) {
        for (int p = 2; p * p <= n; p++) {
            if (n % (p * p) == 0) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] tests = {30, 42, 66, 60, 12, 2, 1};
        for (int n : tests) {
            System.out.println(n + (isSphenic(n) ? " is" : " is not")
                    + " a sphenic number");
        }
    }
}
