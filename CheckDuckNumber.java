// CheckDuckNumber.java
// A duck number is a number that contains at least one zero but does not
// start with zero. For example 1023 is a duck number (it has a zero inside),
// 10 and 100 are duck numbers, but 123 is not (no zero) and 0 is not (a
// single zero is not a duck number).

public class CheckDuckNumber {

    // Returns true if the number is a duck number.
    public static boolean isDuck(int number) {
        if (number <= 0) {
            return false;
        }
        int n = number;
        while (n > 0) {
            if (n % 10 == 0) {
                return true;
            }
            n = n / 10;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] tests = {1023, 123, 10, 100, 0, 502, 5, 1000};
        for (int n : tests) {
            System.out.println(n + (isDuck(n) ? " is a duck number."
                    : " is not a duck number."));
        }
    }
}
