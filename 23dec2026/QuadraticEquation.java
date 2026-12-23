import java.util.Scanner;

public class QuadraticEquation {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter coefficients a, b, c: ");
        double a = sc.nextDouble();
        double b = sc.nextDouble();
        double c = sc.nextDouble();

        if (a == 0) {
            System.out.println("Not a quadratic equation (a cannot be 0)");
            sc.close();
            return;
        }

        double d = b * b - 4 * a * c;
        if (d == 0) {
            d = 0.0;
        }

        if (d > 0) {
            double sqrtD = Math.sqrt(d);
            double root1 = (-b + sqrtD) / (2 * a);
            double root2 = (-b - sqrtD) / (2 * a);
            System.out.printf("Discriminant: %.2f | Nature: Two Real Roots%n", d);
            System.out.printf("Root 1: %.2f | Root 2: %.2f%n", root1, root2);
        } else if (d == 0) {
            double root = -b / (2 * a);
            if (root == 0) {
                root = 0.0;
            }
            System.out.printf("Discriminant: %.2f | Nature: One Repeated Real Root%n", d);
            System.out.printf("Root: %.2f%n", root);
        } else {
            System.out.printf("Discriminant: %.2f | Nature: Complex (No Real Roots)%n", d);
        }

        sc.close();
    }
}
