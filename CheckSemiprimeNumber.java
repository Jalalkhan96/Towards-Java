// A semiprime is a natural number that is the product of exactly two
// prime numbers (not necessarily distinct), e.g. 4 = 2*2, 6 = 2*3, 9 = 3*3.
public class CheckSemiprimeNumber {
    static int primeFactorCount(int n) {
        int count = 0;
        for (int p = 2; p * p <= n; p++) {
            while (n % p == 0) {
                count++;
                n /= p;
            }
        }
        if (n > 1) count++;
        return count;
    }

    static boolean isSemiprime(int n) {
        return n >= 4 && primeFactorCount(n) == 2;
    }

    public static void main(String[] args) {
        int[] tests = {4, 6, 9, 10, 15, 21, 7, 8, 12, 1};
        for (int n : tests) {
            System.out.println(n + (isSemiprime(n) ? " is a semiprime number"
                                                   : " is not a semiprime number"));
        }
    }
}
