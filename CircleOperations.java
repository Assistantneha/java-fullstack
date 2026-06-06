public class CircleOperations {
    static double calculateArea(double r) {
        return Math.PI * r * r;
    }

    static double calculateCircumference(double r) {
        return 2 * Math.PI * r;
    }

    public static void main(String[] args) {

        double radius = 5;

        double area = calculateArea(radius);
        double circumference = calculateCircumference(radius);

        System.out.printf("Area: %.2f%n", area);
        System.out.printf("Circumference: %.2f%n", circumference);
    }
}
