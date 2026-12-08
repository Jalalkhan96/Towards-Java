// CheckSpyNumber.java
// A spy number is a number whose sum of digits equals the product of its
// digits. For example 1124 is a spy number because 1 + 1 + 2 + 4 = 8 and
// 1 * 1 * 2 * 4 = 8. 123 is a spy number (1 + 2 + 3 = 6, 1 * 2 * 3 = 6);
// 124 is not (1 + 2 + 4 = 7, 1 * 2 * 4 = 8). 0 is a spy number (0 = 0).

public class CheckSpyNumber {

    // Returns true if the number is a spy number.
    public static boolean isSpy(int number) {
        if (number < 0) {
            return false;
        }
        int sum = 0;
        int product = 1;
        int n = number;
        if (n == 0) {
            return true;
        }
        while (n > 0) {
            int digit = n % 10;
            sum += digit;
            product *= digit;
            n = n / 10;
        }
        return sum == product;
    }

    public static void main(String[] args) {
        int[] tests = {1124, 123, 22, 124, 25, 10, 0};
        for (int n : tests) {
            System.out.println(n + (isSpy(n) ? " is a spy number."
                    : " is not a spy number."));
        }
    }
}
