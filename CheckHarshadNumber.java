// CheckHarshadNumber.java
// A Harshad number (also called a Niven number) is a number that is
// divisible by the sum of its own digits. For example 18 is Harshad
// because 1 + 8 = 9 and 18 % 9 == 0. 19 is not (1 + 9 = 10, 19 % 10 != 0).
// 1729 is Harshad (1 + 7 + 2 + 9 = 19, 1729 % 19 == 0).

public class CheckHarshadNumber {

    // Returns true if the number is a Harshad number.
    public static boolean isHarshad(int number) {
        if (number <= 0) {
            return false;
        }
        int digitSum = 0;
        int n = number;
        while (n > 0) {
            digitSum += n % 10;
            n = n / 10;
        }
        return number % digitSum == 0;
    }

    public static void main(String[] args) {
        int[] tests = {18, 19, 1729, 1, 10, 21, 0, 100};
        for (int n : tests) {
            System.out.println(n + (isHarshad(n) ? " is a Harshad number."
                    : " is not a Harshad number."));
        }
    }
}
