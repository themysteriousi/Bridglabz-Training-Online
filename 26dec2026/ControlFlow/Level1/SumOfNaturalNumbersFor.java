import java.util.Scanner;

// Program to compare sum of n natural numbers computed via for loop and formula
public class SumOfNaturalNumbersFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Validate that input is a natural number
        if (number > 0) {
            // Compute sum using formula n * (n + 1) / 2
            long formulaSum = (long) number * (number + 1) / 2;

            // Compute sum using for loop
            long forSum = 0;
            for (int i = 1; i <= number; i++) {
                forSum += i;
            }

            // Compare both results
            boolean isEqual = (formulaSum == forSum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using for loop: " + forSum);
            System.out.println("Both computations match: " + isEqual);
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
