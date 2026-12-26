// Pell numbers: P(0)=0, P(1)=1, P(n)=2*P(n-1)+P(n-2)
// Sequence: 0, 1, 2, 5, 12, 29, 70, 169, ...
public class CheckPellNumber {
    static boolean isPell(int n) {
        if (n < 0) return false;
        long a = 0, b = 1;
        while (a < n) {
            long next = 2 * b + a;
            a = b;
            b = next;
        }
        return a == n;
    }

    public static void main(String[] args) {
        int[] values = {0, 1, 2, 5, 12, 29, 70, 3, 10, 100};
        for (int v : values) {
            System.out.println(v + ": " + (isPell(v) ? "Yes" : "No"));
        }
    }
}
