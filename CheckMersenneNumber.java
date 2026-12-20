// Check Mersenne Number
// A Mersenne number has the form 2^k - 1 for k >= 1:
// 1, 3, 7, 15, 31, 63, 127, ...
// (Not every Mersenne number is prime; this checks the form only.)
public class CheckMersenneNumber {

    static boolean isMersenne(int n) {
        if (n < 1) return false;
        int value = n + 1;
        return (value & (value - 1)) == 0;
    }

    public static void main(String[] args) {
        int[] tests = {1, 3, 7, 15, 31, 63, 127, 10, 100, 0};
        for (int n : tests) {
            System.out.println(n + " -> "
                + (isMersenne(n) ? "Mersenne" : "not Mersenne"));
        }
    }
}
