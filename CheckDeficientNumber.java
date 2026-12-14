// A deficient number is larger than the sum of its proper divisors.
public class CheckDeficientNumber {
    static boolean isDeficient(int n) {
        if (n <= 0) return false;
        int sum = 0;
        for (int d = 1; d <= n / 2; d++) {
            if (n % d == 0) sum += d;
        }
        return sum < n;
    }
    public static void main(String[] args) {
        int[] tests = {1, 2, 10, 15, 28, 12};
        for (int n : tests) {
            System.out.println(n + (isDeficient(n) ? " is" : " is not") + " a deficient number");
        }
    }
}
