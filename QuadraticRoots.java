public class QuadraticRoots {
    public static void main(String[] args) {

        double a = 1, b = -5, c = 6;

        double d = b * b - 4 * a * c;

        System.out.printf("Discriminant: %.2f | ", d);

        if (d > 0) {
            double root1 = (-b + Math.sqrt(d)) / (2 * a);
            double root2 = (-b - Math.sqrt(d)) / (2 * a);

            System.out.println("Nature: Two Real Roots");
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        }
        else if (d == 0) {
            double root = -b / (2 * a);

            System.out.println("Nature: One Repeated Real Root");
            System.out.printf("Root: %.2f%n", root);
        }
        else {
            System.out.println("Nature: Complex (No Real Roots)");
        }
    }
}