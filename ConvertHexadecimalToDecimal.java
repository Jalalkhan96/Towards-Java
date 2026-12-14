// Convert a hexadecimal string (digits 0-9, A-F) to decimal.
public class ConvertHexadecimalToDecimal {
    static long hexToDecimal(String hex) {
        String s = hex.trim();
        boolean negative = s.startsWith("-");
        if (negative || s.startsWith("+")) s = s.substring(1);
        if (s.isEmpty()) throw new IllegalArgumentException("Empty hexadecimal number");
        long decimal = 0;
        for (char c : s.toCharArray()) {
            int digit = Character.digit(c, 16);
            if (digit < 0) throw new IllegalArgumentException("Invalid hexadecimal digit: " + c);
            decimal = decimal * 16 + digit;
        }
        return negative ? -decimal : decimal;
    }
    public static void main(String[] args) {
        String[] tests = {"FF", "1A", "10", "0", "-FF"};
        for (String h : tests) {
            System.out.println("Hexadecimal " + h + " = Decimal " + hexToDecimal(h));
        }
    }
}
