import java.util.Scanner;

// Program to check whether a number is a Harshad Number
public class HarshadNumberChecker {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Compute sum of digits using a while loop
        int sum = 0;
        int tempNumber = number;
        while (tempNumber != 0) {
            int digit = tempNumber % 10;
            sum += digit;
            tempNumber = tempNumber / 10;
        }

        // Check if number is positive and divisible by the sum of its digits
        if (number > 0 && sum != 0 && number % sum == 0) {
            System.out.println("Harshad Number");
        } else {
            System.out.println("Not a Harshad Number");
        }

        // Close Scanner stream
        input.close();
    }
}
