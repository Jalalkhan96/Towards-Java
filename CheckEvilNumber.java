// Check if a number is an Evil number: its binary form has an even
// number of 1 bits (0 counts as evil, with zero 1 bits).
public class CheckEvilNumber {
    static boolean isEvil(int n) {
        if (n < 0) {
            return false;
        }
        return Integer.bitCount(n) % 2 == 0;
    }

    public static void main(String[] args) {
        int[] tests = {0, 3, 5, 6, 9, 1, 2, 7, 10};
        for (int n : tests) {
            System.out.println(n + " (" + Integer.toBinaryString(n) + ") is "
                    + (isEvil(n) ? "an Evil number" : "not an Evil number"));
        }
    }
}
