// Check whether a number is a sunny number.
// A sunny number is a positive number n where n + 1 is a perfect square.
public class CheckSunnyNumber {
    static boolean isSunny(int n) {
        if (n <= 0) {
            return false;
        }
        int next = n + 1;
        int root = (int) Math.sqrt(next);
        return root * root == next;
    }

    public static void main(String[] args) {
        int[] numbers = {3, 8, 15, 24, 10, 1};
        for (int n : numbers) {
            System.out.println(n + " is " + (isSunny(n) ? "a sunny number" : "not a sunny number"));
        }
    }
}
