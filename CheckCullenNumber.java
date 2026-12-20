// Check Cullen Number
// A Cullen number has the form k * 2^k + 1 for k >= 1:
// 3, 9, 25, 65, 161, 385, ...
public class CheckCullenNumber {

    static boolean isCullen(int n) {
        for (int k = 1; ; k++) {
            long value = (long) k * (1L << k) + 1;
            if (value == n) return true;
            if (value > n) return false;
        }
    }

    public static void main(String[] args) {
        int[] tests = {3, 9, 25, 65, 161, 10, 100, 1};
        for (int n : tests) {
            System.out.println(n + " -> "
                + (isCullen(n) ? "Cullen" : "not Cullen"));
        }
    }
}
