import java.util.Scanner;

// Program to compare sum of n natural numbers computed via while loop and formula
public class SumOfNaturalNumbersWhile {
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

            // Compute sum using while loop
            long whileSum = 0;
            int counter = 1;
            while (counter <= number) {
                whileSum += counter;
                counter++;
            }

            // Compare both results
            boolean isEqual = (formulaSum == whileSum);
            System.out.println("Sum using formula: " + formulaSum);
            System.out.println("Sum using while loop: " + whileSum);
            System.out.println("Both computations match: " + isEqual);
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
