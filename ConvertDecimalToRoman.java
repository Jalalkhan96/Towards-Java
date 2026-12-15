// Convert a decimal number (1 to 3999) to a Roman numeral.
public class ConvertDecimalToRoman {
    static String toRoman(int n) {
        if (n < 1 || n > 3999) {
            throw new IllegalArgumentException("Number must be between 1 and 3999: " + n);
        }
        int[] values = {1000, 900, 500, 400, 100, 90, 50, 40, 10, 9, 5, 4, 1};
        String[] symbols = {"M", "CM", "D", "CD", "C", "XC", "L", "XL", "X", "IX", "V", "IV", "I"};
        StringBuilder result = new StringBuilder();
        for (int i = 0; i < values.length; i++) {
            while (n >= values[i]) {
                result.append(symbols[i]);
                n -= values[i];
            }
        }
        return result.toString();
    }

    public static void main(String[] args) {
        int[] numbers = {4, 9, 58, 1994, 3999};
        for (int n : numbers) {
            System.out.println(n + " = " + toRoman(n));
        }
    }
}
