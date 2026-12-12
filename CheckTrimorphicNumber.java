// Check if a number is Trimorphic: its cube ends with the number itself.
public class CheckTrimorphicNumber {
    static boolean isTrimorphic(int n) {
        long cube = (long) n * n * n;
        String num = Integer.toString(Math.abs(n));
        return Long.toString(cube).endsWith(num);
    }
    public static void main(String[] args) {
        int[] tests = {1, 4, 5, 6, 9, 24, 25, 2, 3, 10};
        for (int n : tests) {
            System.out.println(n + (isTrimorphic(n) ? " is a Trimorphic number" : " is not a Trimorphic number"));
        }
    }
}
