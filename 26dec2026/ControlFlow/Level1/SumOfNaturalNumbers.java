import java.util.Scanner;

// Program to check for a natural number and compute the sum of n natural numbers
public class SumOfNaturalNumbers {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check if the number is a positive integer (natural number)
        if (number > 0) {
            long sumOfNaturalNumbers = (long) number * (number + 1) / 2;
            System.out.println("The sum of " + number + " natural numbers is " + sumOfNaturalNumbers);
        } else {
            System.out.println("The number " + number + " is not a natural number");
        }

        // Close Scanner stream
        input.close();
    }
}
