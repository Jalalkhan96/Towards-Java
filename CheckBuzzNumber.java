// Check if a number is a Buzz number: it ends with 7 or is divisible by 7.
public class CheckBuzzNumber {
    static boolean isBuzz(int n) {
        return n % 10 == 7 || n % 7 == 0;
    }

    public static void main(String[] args) {
        int[] tests = {7, 17, 14, 27, 21, 10, 15, 100};
        for (int n : tests) {
            System.out.println(n + " is " + (isBuzz(n) ? "a Buzz number" : "not a Buzz number"));
        }
    }
}
