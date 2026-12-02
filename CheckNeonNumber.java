// CheckNeonNumber.java
// A neon number is a number whose square's digits add up to the number
// itself. For example 9 is neon because 9 * 9 = 81 and 8 + 1 = 9.
// 1 is neon (1 * 1 = 1); 10 is not (10 * 10 = 100, 1 + 0 + 0 = 1).

public class CheckNeonNumber {

    // Returns true if the number is a neon number.
    public static boolean isNeon(int number) {
        if (number < 0) {
            return false;
        }
        int square = number * number;
        int digitSum = 0;
        while (square > 0) {
            digitSum += square % 10;
            square = square / 10;
        }
        return digitSum == number;
    }

    public static void main(String[] args) {
        int[] tests = {9, 1, 0, 10, 45};
        for (int n : tests) {
            System.out.println(n + (isNeon(n) ? " is a neon number."
                    : " is not a neon number."));
        }
    }
}
