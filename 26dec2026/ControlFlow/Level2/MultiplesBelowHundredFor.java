import java.util.Scanner;

// Program to find all multiples of a number below 100 using a backward for loop
public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Define upper bound and read user input
        int upperLimit = 100;
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Validate that number is positive and less than 100
        if (number > 0 && number < upperLimit) {
            System.out.println("Multiples of " + number + " below 100:");

            // Loop backward from 100 down to 1
            for (int i = upperLimit; i >= 1; i--) {
                if (i < upperLimit && i % number == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner stream
        input.close();
    }
}
