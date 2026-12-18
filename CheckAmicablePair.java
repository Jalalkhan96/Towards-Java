// Check Amicable Pair
// Two numbers are amicable when the sum of the proper divisors of each
// equals the other number. Example: 220 and 284 are amicable because
// the proper divisors of 220 sum to 284 and vice versa.
public class CheckAmicablePair {

    static int sumOfProperDivisors(int n) {
        int sum = 0;
        for (int i = 1; i <= n / 2; i++) {
            if (n % i == 0) sum += i;
        }
        return sum;
    }

    static boolean isAmicablePair(int a, int b) {
        return a != b
            && sumOfProperDivisors(a) == b
            && sumOfProperDivisors(b) == a;
    }

    public static void main(String[] args) {
        int[][] pairs = {{220, 284}, {1184, 1210}, {220, 220}, {10, 20}};
        for (int[] pair : pairs) {
            System.out.println(pair[0] + " and " + pair[1] + " -> "
                + (isAmicablePair(pair[0], pair[1])
                    ? "amicable pair" : "not amicable"));
        }
    }
}
