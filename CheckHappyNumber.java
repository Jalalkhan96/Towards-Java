// CheckHappyNumber.java - check whether a number is a happy number.
// A happy number reaches 1 when you repeatedly replace it by the sum of
// the squares of its digits. For example 19 is happy:
// 19 -> 1 + 81 = 82 -> 64 + 4 = 68 -> 36 + 64 = 100 -> 1.
// An unhappy number falls into a cycle (4 -> 16 -> 37 -> 58 -> 89 ->
// 145 -> 42 -> 20 -> 4 ...) and never reaches 1.

public class CheckHappyNumber {

    // Returns the sum of the squares of the digits of a number.
    public static int sumOfSquaresOfDigits(int number) {
        int sum = 0;
        while (number > 0) {
            int digit = number % 10;
            sum += digit * digit;
            number /= 10;
        }
        return sum;
    }

    // Returns true if the number is a happy number.
    // Negative numbers and 0 are never happy numbers.
    // Floyd's cycle detection: a slow and a fast walker meet if (and only
    // if) the sequence cycles without reaching 1.
    public static boolean isHappy(int number) {
        if (number <= 0) {
            return false;
        }
        int slow = number;
        int fast = number;
        do {
            slow = sumOfSquaresOfDigits(slow);
            fast = sumOfSquaresOfDigits(sumOfSquaresOfDigits(fast));
        } while (slow != fast);
        return slow == 1;
    }

    public static void main(String[] args) {
        int[] samples = {19, 7, 1, 2, 4, 20, 100, 0, -19};
        for (int n : samples) {
            System.out.println(n + (isHappy(n) ? " is a happy number."
                                                : " is not a happy number."));
        }
    }
}
