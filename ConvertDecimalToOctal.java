// ConvertDecimalToOctal.java - convert a decimal integer to its octal
// (base 8) representation. For example 255 in decimal is 377 in octal,
// because 3 * 64 + 7 * 8 + 7 = 255. Negative numbers keep their minus sign.

public class ConvertDecimalToOctal {

    // Returns the octal representation of a decimal integer as a string.
    public static String toOctal(int number) {
        if (number == 0) {
            return "0";
        }
        boolean negative = number < 0;
        int remaining = Math.abs(number);
        String result = "";
        while (remaining > 0) {
            result = (remaining % 8) + result;
            remaining /= 8;
        }
        return negative ? "-" + result : result;
    }

    public static void main(String[] args) {
        int[] samples = {255, 26, 8, 64, 100, 0, 1, 7, 512, -255};
        for (int n : samples) {
            System.out.println(n + " in decimal = " + toOctal(n) + " in octal.");
        }
    }
}
