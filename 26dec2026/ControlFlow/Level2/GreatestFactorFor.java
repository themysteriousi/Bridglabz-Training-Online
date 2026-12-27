import java.util.Scanner;

// Program to find the greatest factor of a number besides itself using a for loop
public class GreatestFactorFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer greater than 1: ");
        int number = input.nextInt();

        // Initialize greatestFactor to 1
        int greatestFactor = 1;

        // Validate input and search downward from number - 1 to 1
        if (number > 1) {
            for (int i = number - 1; i >= 1; i--) {
                if (number % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);
        } else {
            System.out.println("Please enter an integer greater than 1.");
        }

        // Close Scanner stream
        input.close();
    }
}
