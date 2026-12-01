// ConvertDecimalToBinary.java
// Converts a non-negative decimal integer to its binary representation
// using repeated division by 2 (no built-in conversion is used).

public class ConvertDecimalToBinary {

    // Returns the binary string of a non-negative decimal number.
    public static String toBinary(int number) {
        if (number < 0) {
            throw new IllegalArgumentException("Only non-negative numbers are supported.");
        }
        if (number == 0) {
            return "0";
        }
        StringBuilder binary = new StringBuilder();
        int n = number;
        while (n > 0) {
            binary.insert(0, n % 2);
            n = n / 2;
        }
        return binary.toString();
    }

    public static void main(String[] args) {
        System.out.println("10 in binary: " + toBinary(10));
        System.out.println("0 in binary: " + toBinary(0));
        System.out.println("1 in binary: " + toBinary(1));
        System.out.println("255 in binary: " + toBinary(255));
        System.out.println("42 in binary: " + toBinary(42));
        System.out.println("1024 in binary: " + toBinary(1024));
    }
}
