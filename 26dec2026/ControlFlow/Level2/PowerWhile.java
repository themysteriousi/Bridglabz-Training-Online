import java.util.Scanner;

// Program to compute the power of a number using a while loop
public class PowerWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter an integer (number): ");
        int number = input.nextInt();
        System.out.print("Enter a non-negative integer (power): ");
        int power = input.nextInt();

        // Validate non-negative power
        if (power >= 0) {
            long result = 1;
            int counter = 0;

            // Multiply result by number until counter reaches power
            while (counter < power) {
                result *= number;
                counter++;
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter a non-negative integer for power.");
        }

        // Close Scanner stream
        input.close();
    }
}
