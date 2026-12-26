// Lucas numbers: L(0)=2, L(1)=1, L(n)=L(n-1)+L(n-2)
// Sequence: 2, 1, 3, 4, 7, 11, 18, 29, 47, ...
public class CheckLucasNumber {
    static boolean isLucas(int n) {
        if (n < 0) return false;
        long a = 2, b = 1;
        if (n == 2 || n == 1) return true;
        while (b < n) {
            long next = a + b;
            a = b;
            b = next;
            if (b == n) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] values = {2, 1, 3, 4, 7, 11, 18, 29, 5, 10, 100, 0};
        for (int v : values) {
            System.out.println(v + ": " + (isLucas(v) ? "Yes" : "No"));
        }
    }
}
