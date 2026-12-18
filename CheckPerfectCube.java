// Check Perfect Cube
// A perfect cube is a number that is the cube of an integer,
// e.g. 8 = 2^3, 27 = 3^3, -64 = (-4)^3.
public class CheckPerfectCube {

    static boolean isPerfectCube(int n) {
        int root = (int) Math.round(Math.cbrt(n));
        // Check neighbours too, to be safe against rounding.
        for (int r = root - 1; r <= root + 1; r++) {
            if (r * r * r == n) return true;
        }
        return false;
    }

    public static void main(String[] args) {
        int[] tests = {0, 1, 8, 27, 64, -64, 100, 1000, -1000, 999};
        for (int n : tests) {
            System.out.println(n + " -> "
                + (isPerfectCube(n) ? "perfect cube" : "not a perfect cube"));
        }
    }
}
