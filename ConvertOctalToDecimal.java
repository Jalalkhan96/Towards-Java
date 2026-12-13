// Convert an octal number (digits 0-7) to decimal.
public class ConvertOctalToDecimal {
    static long octalToDecimal(long octal) {
        long sign = octal < 0 ? -1 : 1;
        long n = Math.abs(octal);
        long decimal = 0;
        long place = 1;
        while (n > 0) {
            long digit = n % 10;
            if (digit > 7) throw new IllegalArgumentException("Invalid octal digit: " + digit);
            decimal += digit * place;
            place *= 8;
            n /= 10;
        }
        return sign * decimal;
    }
    public static void main(String[] args) {
        long[] tests = {17, 777, 10, 0, -17};
        for (long n : tests) {
            System.out.println("Octal " + n + " = Decimal " + octalToDecimal(n));
        }
    }
}
