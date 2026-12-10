// CheckDisariumNumber.java - check whether a number is a Disarium number.
// A Disarium number equals the sum of its digits raised to the power of
// their position (counted from the left, starting at 1). For example 135
// is a Disarium number: 1^1 + 3^2 + 5^3 = 1 + 9 + 125 = 135.
// Other examples: 89 = 8^1 + 9^2 = 8 + 81, 175 = 1 + 49 + 125.

public class CheckDisariumNumber {

    // Returns base raised to the power exponent (both non-negative).
    public static int power(int base, int exponent) {
        int result = 1;
        for (int i = 0; i < exponent; i++) {
            result *= base;
        }
        return result;
    }

    // Returns the number of digits of a non-negative number.
    public static int countDigits(int number) {
        if (number == 0) {
            return 1;
        }
        int count = 0;
        while (number > 0) {
            count++;
            number /= 10;
        }
        return count;
    }

    // Returns true if the number is a Disarium number.
    // Negative numbers are never Disarium numbers.
    public static boolean isDisarium(int number) {
        if (number < 0) {
            return false;
        }
        int digits = countDigits(number);
        int remaining = number;
        int position = digits;
        int sum = 0;
        while (remaining > 0) {
            int digit = remaining % 10;
            sum += power(digit, position);
            position--;
            remaining /= 10;
        }
        return sum == number;
    }

    public static void main(String[] args) {
        int[] samples = {135, 89, 175, 518, 0, 1, 123, 100, -135};
        for (int n : samples) {
            System.out.println(n + (isDisarium(n) ? " is a Disarium number."
                                                  : " is not a Disarium number."));
        }
    }
}
