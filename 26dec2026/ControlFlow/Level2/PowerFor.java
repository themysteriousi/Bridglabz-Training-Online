import java.util.Scanner;

// Program to compute the power of a number using a for loop
public class PowerFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read base number and exponent power
        System.out.print("Enter a positive integer (number): ");
        int number = input.nextInt();
        System.out.print("Enter a positive integer (power): ");
        int power = input.nextInt();

        // Validate positive integers
        if (number > 0 && power > 0) {
            long result = 1;

            // Multiply result by number 'power' times
            for (int i = 1; i <= power; i++) {
                result *= number;
            }

            System.out.println(number + " raised to the power " + power + " is " + result);
        } else {
            System.out.println("Please enter positive integers for both number and power.");
        }

        // Close Scanner stream
        input.close();
    }
}
