// ConvertBinaryToDecimal.java
// Converts a binary number (given as a string of 0s and 1s) to its
// decimal value. For example "1010" is 10, "1111" is 15 and "100000"
// is 32. A string with any other character (e.g. "102") is not a
// valid binary number and is reported as an error, not converted.

public class ConvertBinaryToDecimal {

    // Returns the decimal value of a binary string, or -1 if the
    // string is not a valid binary number.
    public static int binaryToDecimal(String binary) {
        if (binary == null || binary.isEmpty()) {
            return -1;
        }
        int decimal = 0;
        for (int i = 0; i < binary.length(); i++) {
            char c = binary.charAt(i);
            if (c != '0' && c != '1') {
                return -1;
            }
            decimal = decimal * 2 + (c - '0');
        }
        return decimal;
    }

    public static void main(String[] args) {
        String[] tests = {"1010", "1111", "100000", "0", "1", "102", "10a1", ""};
        for (String b : tests) {
            int decimal = binaryToDecimal(b);
            if (decimal == -1) {
                System.out.println("\"" + b + "\" is not a valid binary number.");
            } else {
                System.out.println("Binary " + b + " = decimal " + decimal);
            }
        }
    }
}
