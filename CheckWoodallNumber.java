// Check Woodall Number
// A Woodall number has the form k * 2^k - 1 for k >= 1:
// 1, 7, 23, 63, 159, 383, ...
public class CheckWoodallNumber {

    static boolean isWoodall(int n) {
        for (int k = 1; ; k++) {
            long value = (long) k * (1L << k) - 1;
            if (value == n) return true;
            if (value > n) return false;
        }
    }

    public static void main(String[] args) {
        int[] tests = {1, 7, 23, 63, 159, 10, 100, 0};
        for (int n : tests) {
            System.out.println(n + " -> "
                + (isWoodall(n) ? "Woodall" : "not Woodall"));
        }
    }
}
