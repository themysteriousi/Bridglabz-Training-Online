import java.util.Scanner;

// Program to find the greatest factor of a number besides itself using a while loop
public class GreatestFactorWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer greater than 1: ");
        int number = input.nextInt();

        // Initialize greatestFactor to 1
        int greatestFactor = 1;

        // Validate input and search downward using while loop
        if (number > 1) {
            int counter = number - 1;
            while (counter >= 1) {
                if (number % counter == 0) {
                    greatestFactor = counter;
                    break;
                }
                counter--;
            }
            System.out.println("The greatest factor of " + number + " besides itself is " + greatestFactor);
        } else {
            System.out.println("Please enter an integer greater than 1.");
        }

        // Close Scanner stream
        input.close();
    }
}
