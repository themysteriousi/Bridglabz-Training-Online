import java.util.Scanner;

// Program to compute the sum of numbers entered until the user enters 0
public class SumUntilZero {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Initialize total and read first user value
        double total = 0.0;
        System.out.print("Enter a number (0 to stop): ");
        double userNumber = input.nextDouble();

        // Keep adding numbers until the user enters 0
        while (userNumber != 0) {
            total += userNumber;
            System.out.print("Enter a number (0 to stop): ");
            userNumber = input.nextDouble();
        }

        // Display total sum
        System.out.println("The total sum is " + total);

        // Close Scanner stream
        input.close();
    }
}
