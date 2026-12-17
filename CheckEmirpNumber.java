// An emirp is a prime number whose digit reversal is a different
// prime number. Example: 13 is prime and its reversal 31 is prime.
public class CheckEmirpNumber {
    static boolean isPrime(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i * i <= n; i++) {
            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    static int reverse(int n) {
        int reversed = 0;
        while (n > 0) {
            reversed = reversed * 10 + n % 10;
            n /= 10;
        }
        return reversed;
    }

    static boolean isEmirp(int n) {
        int reversed = reverse(n);
        return reversed != n && isPrime(n) && isPrime(reversed);
    }

    public static void main(String[] args) {
        int[] tests = {13, 17, 31, 37, 107, 19, 11, 23, 2};
        for (int n : tests) {
            System.out.println(n + (isEmirp(n) ? " is" : " is not")
                    + " an emirp number");
        }
    }
}
