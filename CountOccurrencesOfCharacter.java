// CountOccurrencesOfCharacter.java
// Counts how many times a given character appears in a string.
// The count is case-sensitive: 'l' and 'L' are different characters.

public class CountOccurrencesOfCharacter {

    // Returns the number of times target appears in text.
    public static int countOccurrences(String text, char target) {
        if (text == null) {
            return 0;
        }
        int count = 0;
        for (int i = 0; i < text.length(); i++) {
            if (text.charAt(i) == target) {
                count++;
            }
        }
        return count;
    }

    public static void main(String[] args) {
        System.out.println("Occurrences of 'l' in \"hello world\": "
                + countOccurrences("hello world", 'l'));
        System.out.println("Occurrences of 'a' in \"banana\": "
                + countOccurrences("banana", 'a'));
        System.out.println("Occurrences of 'z' in \"hello\": "
                + countOccurrences("hello", 'z'));
        System.out.println("Occurrences of 'A' in \"Apple\": "
                + countOccurrences("Apple", 'A'));
        System.out.println("Occurrences of 'a' in \"Apple\": "
                + countOccurrences("Apple", 'a'));
        System.out.println("Occurrences of 'x' in \"\": "
                + countOccurrences("", 'x'));
    }
}
