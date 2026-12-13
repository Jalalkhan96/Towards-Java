// An abundant number is smaller than the sum of its proper divisors.
public class CheckAbundantNumber {
    static boolean isAbundant(int n) {
        if (n <= 0) return false;
        int sum = 0;
        for (int d = 1; d <= n / 2; d++) {
            if (n % d == 0) sum += d;
        }
        return sum > n;
    }
    public static void main(String[] args) {
        int[] tests = {12, 18, 20, 28, 10, 1};
        for (int n : tests) {
            System.out.println(n + (isAbundant(n) ? " is" : " is not") + " an abundant number");
        }
    }
}
