// Check whether a number is a perfect square.
public class CheckPerfectSquare {
    static boolean isPerfectSquare(long n) {
        if (n < 0) return false;
        long r = (long) Math.sqrt(n);
        return r * r == n || (r + 1) * (r + 1) == n;
    }
    public static void main(String[] args) {
        long[] tests = {0, 1, 16, 25, 26, 144, -9};
        for (long n : tests) {
            System.out.println(n + (isPerfectSquare(n) ? " is" : " is not") + " a perfect square");
        }
    }
}
