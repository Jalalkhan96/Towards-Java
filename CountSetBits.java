// Count the number of set bits (1s) in the binary representation of a number.
public class CountSetBits {
    static int countSetBits(int n) {
        int count = 0;
        while (n > 0) { count += n & 1; n >>= 1; }
        return count;
    }
    public static void main(String[] args) {
        int[] tests = {0, 1, 7, 10, 255, 1023};
        for (int n : tests) {
            System.out.println(n + " (" + Integer.toBinaryString(n) + ") has " + countSetBits(n) + " set bit(s)");
        }
    }
}
