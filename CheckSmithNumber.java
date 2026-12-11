// Check if a number is a Smith number: a composite number whose digit sum
// equals the sum of the digits of its prime factors (with multiplicity).
// Example: 22 = 2 x 11, digit sum 4, prime factor digits 2 + 1 + 1 = 4.
public class CheckSmithNumber {
    static int digitSum(int n) {
        int sum = 0;
        while (n > 0) {
            sum += n % 10;
            n /= 10;
        }
        return sum;
    }

    static boolean isSmith(int n) {
        if (n < 4) {
            return false;
        }
        int remaining = n;
        int factorDigitSum = 0;
        int factorCount = 0;
        for (int p = 2; p * p <= remaining; p++) {
            while (remaining % p == 0) {
                factorDigitSum += digitSum(p);
                factorCount++;
                remaining /= p;
            }
        }
        if (remaining > 1) {
            factorDigitSum += digitSum(remaining);
            factorCount++;
        }
        // A prime has one factor (itself), so it is never a Smith number.
        return factorCount > 1 && digitSum(n) == factorDigitSum;
    }

    public static void main(String[] args) {
        int[] tests = {22, 27, 58, 85, 94, 10, 13, 4, 1};
        for (int n : tests) {
            System.out.println(n + " is " + (isSmith(n) ? "a Smith number" : "not a Smith number"));
        }
    }
}
