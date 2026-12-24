// A Carmichael number is a composite number n such that a^(n-1) mod n = 1
// for every a coprime to n. Smallest examples: 561, 1105, 1729.
public class CheckCarmichaelNumber {
    static int gcd(int a, int b) {
        return b == 0 ? a : gcd(b, a % b);
    }

    static long modPow(long base, long exp, long mod) {
        long result = 1;
        base %= mod;
        while (exp > 0) {
            if ((exp & 1) == 1) result = result * base % mod;
            base = base * base % mod;
            exp >>= 1;
        }
        return result;
    }

    static boolean isPrime(int n) {
        if (n < 2) return false;
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) return false;
        }
        return true;
    }

    static boolean isCarmichael(int n) {
        if (n < 4 || isPrime(n)) return false;
        for (int a = 2; a < n; a++) {
            if (gcd(a, n) == 1 && modPow(a, n - 1, n) != 1) return false;
        }
        return true;
    }

    public static void main(String[] args) {
        int[] tests = {561, 1105, 1729, 10, 100, 7};
        for (int n : tests) {
            System.out.println(n + (isCarmichael(n) ? " is a Carmichael number"
                                                    : " is not a Carmichael number"));
        }
    }
}
