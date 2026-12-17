import java.util.ArrayList;
import java.util.List;

// A Keith number reappears in a sequence that starts with its own
// digits, where each next term is the sum of the previous d terms
// (d = number of digits). Example: 197 -> 1, 9, 7, 17, 33, 57, 107, 197.
public class CheckKeithNumber {
    static boolean isKeith(int n) {
        if (n < 10) {
            return false;
        }
        List<Integer> sequence = new ArrayList<>();
        String digits = Integer.toString(n);
        for (int i = 0; i < digits.length(); i++) {
            sequence.add(digits.charAt(i) - '0');
        }
        int d = sequence.size();
        while (true) {
            int next = 0;
            for (int i = sequence.size() - d; i < sequence.size(); i++) {
                next += sequence.get(i);
            }
            if (next == n) {
                return true;
            }
            if (next > n) {
                return false;
            }
            sequence.add(next);
        }
    }

    public static void main(String[] args) {
        int[] tests = {14, 19, 28, 47, 61, 75, 197, 15, 100, 9};
        for (int n : tests) {
            System.out.println(n + (isKeith(n) ? " is" : " is not")
                    + " a Keith number");
        }
    }
}
