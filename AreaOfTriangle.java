// AreaOfTriangle.java - area of a triangle two ways:
// (1) base * height / 2, (2) Heron's formula from the three side lengths.

public class AreaOfTriangle {

    // Area from base and height.
    public static double areaByBaseHeight(double base, double height) {
        return (base * height) / 2.0;
    }

    // Area from the three side lengths (Heron's formula).
    // Returns -1 if the sides cannot form a triangle.
    public static double areaBySides(double a, double b, double c) {
        if (a <= 0 || b <= 0 || c <= 0) {
            return -1;
        }
        if (a + b <= c || a + c <= b || b + c <= a) {
            return -1;
        }
        double s = (a + b + c) / 2.0;
        return Math.sqrt(s * (s - a) * (s - b) * (s - c));
    }

    public static void main(String[] args) {
        System.out.println("Base 10, height 5 -> area = "
                + areaByBaseHeight(10, 5));
        System.out.println("Base 7.5, height 4 -> area = "
                + areaByBaseHeight(7.5, 4));
        System.out.println("Sides 3, 4, 5 -> area = "
                + areaBySides(3, 4, 5));
        System.out.println("Sides 5, 5, 6 -> area = "
                + areaBySides(5, 5, 6));
        System.out.println("Sides 1, 2, 10 -> area = "
                + areaBySides(1, 2, 10) + " (not a triangle)");
    }
}
