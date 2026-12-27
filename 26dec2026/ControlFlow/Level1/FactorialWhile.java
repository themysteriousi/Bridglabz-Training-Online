import java.util.Scanner;

// Program to compute the factorial of a positive integer using a while loop
public class FactorialWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if input is a positive integer
        if (number > 0) {
            long factorial = 1;
            int counter = 1;

            // Multiply numbers from 1 to number using while loop
            while (counter <= number) {
                factorial *= counter;
                counter++;
            }

            System.out.println("The factorial of " + number + " is " + factorial);
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
