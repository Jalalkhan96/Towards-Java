// Check whether a number is a Jacobsthal number.
// Jacobsthal numbers: 0, 1, 1, 3, 5, 11, 21, 43, 85, 171, ...
// Each term is J(n) = J(n-1) + 2 * J(n-2).
public class CheckJacobsthalNumber {
    static boolean isJacobsthal(long n) {
        if (n < 0) {
            return false;
        }
        long a = 0;
        long b = 1;
        while (a < n) {
            long next = b + 2 * a;
            a = b;
            b = next;
        }
        return a == n;
    }

    public static void main(String[] args) {
        long[] tests = {0, 1, 3, 5, 11, 21, 43, 85, 2, 10, 100, -5};
        for (long n : tests) {
            System.out.println(n + (isJacobsthal(n)
                    ? " is a Jacobsthal number"
                    : " is not a Jacobsthal number"));
        }
    }
}
