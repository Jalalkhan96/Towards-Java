// Check if a number is a Mystery number: it can be expressed as the sum
// of two numbers, one of which is the reverse of the other.
public class CheckMysteryNumber {
    static int reverse(int n) {
        int r = 0;
        while (n > 0) { r = r * 10 + n % 10; n /= 10; }
        return r;
    }
    static boolean isMystery(int n) {
        for (int i = 1; i <= n / 2; i++) {
            if (i + reverse(i) == n) return true;
        }
        return false;
    }
    public static void main(String[] args) {
        int[] tests = {121, 22, 33, 101, 12, 10, 100};
        for (int n : tests) {
            System.out.println(n + (isMystery(n) ? " is a Mystery number" : " is not a Mystery number"));
        }
    }
}
