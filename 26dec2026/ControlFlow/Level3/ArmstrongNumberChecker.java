import java.util.Scanner;

// Program to check whether a number is an Armstrong number
public class ArmstrongNumberChecker {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Initialize sum and working copy originalNumber
        int sum = 0;
        int originalNumber = number;

        // Extract each digit, cube it, and accumulate into sum
        while (originalNumber != 0) {
            int digit = originalNumber % 10;
            sum += digit * digit * digit;
            originalNumber = originalNumber / 10;
        }

        // Compare sum of cubes with original number
        if (number >= 0 && number == sum) {
            System.out.println(number + " is an Armstrong Number");
        } else {
            System.out.println(number + " is not an Armstrong Number");
        }

        // Close Scanner stream
        input.close();
    }
}
