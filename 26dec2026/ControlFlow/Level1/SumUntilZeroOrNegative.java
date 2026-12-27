import java.util.Scanner;

// Program to compute the sum of numbers until the user enters 0 or a negative number
public class SumUntilZeroOrNegative {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize total sum
        double total = 0.0;

        // Loop infinitely until 0 or a negative number is entered
        while (true) {
            System.out.print("Enter a number (0 or negative to stop): ");
            double userNumber = input.nextDouble();

            // Break loop when input is zero or negative
            if (userNumber <= 0) {
                break;
            }

            // Add valid positive input to total
            total += userNumber;
        }

        // Display total sum
        System.out.println("The total sum is " + total);

        // Close Scanner stream
        input.close();
    }
}
