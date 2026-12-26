// A Krishnamurthy number equals the sum of the factorials of its digits.
// Example: 145 = 1! + 4! + 5! = 1 + 24 + 120.
public class CheckKrishnamurthyNumber {
    static int factorial(int d) {
        int f = 1;
        for (int i = 2; i <= d; i++) f *= i;
        return f;
    }

    static boolean isKrishnamurthy(int n) {
        if (n < 0) return false;
        int sum = 0;
        int t = n;
        if (t == 0) sum = factorial(0);
        while (t > 0) {
            sum += factorial(t % 10);
            t /= 10;
        }
        return sum == n;
    }

    public static void main(String[] args) {
        int[] values = {1, 2, 145, 40585, 10, 100, 0};
        for (int v : values) {
            System.out.println(v + ": " + (isKrishnamurthy(v) ? "Yes" : "No"));
        }
    }
}
