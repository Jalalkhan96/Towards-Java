// CheckStrongNumber.java - check whether a number is a strong number.
// A strong number equals the sum of the factorials of its digits.
// Example: 145 = 1! + 4! + 5! = 1 + 24 + 120 = 145.

public class CheckStrongNumber {

    // Returns the factorial of a single digit (0-9).
    public static int factorial(int digit) {
        int result = 1;
        for (int i = 2; i <= digit; i++) {
            result *= i;
        }
        return result;
    }

    // Returns true if number is a strong number, false otherwise.
    // Negative numbers are never strong numbers.
    public static boolean isStrong(int number) {
        if (number < 0) {
            return false;
        }
        int original = number;
        int sum = 0;
        int temp = number;
        // 0 is handled by the loop guard: 0! = 1, so 0 is not strong.
        if (temp == 0) {
            return false;
        }
        while (temp > 0) {
            sum += factorial(temp % 10);
            temp /= 10;
        }
        return sum == original;
    }

    public static void main(String[] args) {
        int[] samples = {145, 123, 1, 2, 40585, 0, -145};
        for (int n : samples) {
            System.out.println(n + (isStrong(n) ? " is a strong number."
                                                : " is not a strong number."));
        }
    }
}
