import java.util.Scanner;

// Program to find all proper factors of a positive integer using a while loop
public class FactorsWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if number is positive
        if (number > 0) {
            System.out.println("Factors of " + number + " (less than " + number + "):");
            int counter = 1;

            // Loop while counter is less than number and print divisors
            while (counter < number) {
                if (number % counter == 0) {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
