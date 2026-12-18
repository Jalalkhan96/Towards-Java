// Check Triangular Number
// A triangular number is the sum of the first n natural numbers:
// 1, 3, 6, 10, 15, 21, 28, ...  n is triangular when 8n + 1 is a
// perfect square.
public class CheckTriangularNumber {

    static boolean isTriangular(int n) {
        if (n < 0) return false;
        int value = 8 * n + 1;
        int root = (int) Math.round(Math.sqrt(value));
        return root * root == value;
    }

    public static void main(String[] args) {
        int[] tests = {0, 1, 3, 6, 10, 15, 21, 28, 7, 100, -6};
        for (int n : tests) {
            System.out.println(n + " -> "
                + (isTriangular(n) ? "triangular" : "not triangular"));
        }
    }
}
