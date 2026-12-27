import java.util.Scanner;

// Program to find all proper factors of a positive integer using a for loop
public class FactorsFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if number is positive
        if (number > 0) {
            System.out.println("Factors of " + number + " (less than " + number + "):");

            // Loop from 1 to number - 1 and print divisors
            for (int i = 1; i < number; i++) {
                if (number % i == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
