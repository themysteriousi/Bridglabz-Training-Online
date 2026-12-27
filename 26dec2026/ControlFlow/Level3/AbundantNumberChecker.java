import java.util.Scanner;

// Program to check whether a number is an Abundant Number
public class AbundantNumberChecker {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Calculate sum of all proper divisors from 1 to number - 1
        int sum = 0;
        for (int i = 1; i < number; i++) {
            if (number % i == 0) {
                sum += i;
            }
        }

        // Check if sum of proper divisors exceeds the number itself
        if (number > 0 && sum > number) {
            System.out.println("Abundant Number");
        } else {
            System.out.println("Not an Abundant Number");
        }

        // Close Scanner stream
        input.close();
    }
}
