// A composite number is a positive integer with more than two divisors,
// e.g. 4, 6, 8, 9, 10. 0 and 1 are neither prime nor composite.
public class CheckCompositeNumber {
    static boolean isComposite(int n) {
        if (n < 4) return false;
        for (int d = 2; d * d <= n; d++) {
            if (n % d == 0) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] tests = {4, 6, 8, 9, 10, 2, 3, 5, 7, 1};
        for (int n : tests) {
            System.out.println(n + (isComposite(n) ? " is a composite number"
                                                   : " is not a composite number"));
        }
    }
}
