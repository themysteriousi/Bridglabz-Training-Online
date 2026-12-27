import java.util.Scanner;

// Program to create a simple calculator using switch...case
public class SwitchCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read operands and operator
        System.out.print("Enter first number: ");
        double first = input.nextDouble();
        System.out.print("Enter second number: ");
        double second = input.nextDouble();
        System.out.print("Enter operator (+, -, *, /): ");
        String op = input.next();

        // Perform arithmetic operation based on operator using switch...case
        switch (op) {
            case "+":
                double additionResult = first + second;
                System.out.println("Result: " + additionResult);
                break;
            case "-":
                double subtractionResult = first - second;
                System.out.println("Result: " + subtractionResult);
                break;
            case "*":
                double multiplicationResult = first * second;
                System.out.println("Result: " + multiplicationResult);
                break;
            case "/":
                if (second != 0) {
                    double divisionResult = first / second;
                    System.out.println("Result: " + divisionResult);
                } else {
                    System.out.println("Error: Division by zero is undefined.");
                }
                break;
            default:
                System.out.println("Invalid Operator");
                break;
        }

        // Close Scanner stream
        input.close();
    }
}
