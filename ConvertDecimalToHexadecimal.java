// ConvertDecimalToHexadecimal.java - convert a decimal integer to a
// hexadecimal string, without using library conversion methods.
// Hexadecimal is base 16: digits 0-9 then A-F. For example 255 is FF,
// 26 is 1A and 4095 is FFF. Negative numbers keep a leading minus sign.

public class ConvertDecimalToHexadecimal {

    // Returns the hexadecimal representation (uppercase, no 0x prefix).
    public static String toHexadecimal(int number) {
        if (number == 0) {
            return "0";
        }
        String hexDigits = "0123456789ABCDEF";
        boolean negative = number < 0;
        // Use long so -2147483648 (Integer.MIN_VALUE) converts correctly.
        long value = number;
        if (negative) {
            value = -value;
        }
        String result = "";
        while (value > 0) {
            int remainder = (int) (value % 16);
            result = hexDigits.charAt(remainder) + result;
            value /= 16;
        }
        return negative ? "-" + result : result;
    }

    public static void main(String[] args) {
        int[] samples = {255, 26, 4095, 16, 10, 0, 1, -255, 57005};
        for (int n : samples) {
            System.out.println(n + " in hexadecimal is " + toHexadecimal(n) + ".");
        }
    }
}
