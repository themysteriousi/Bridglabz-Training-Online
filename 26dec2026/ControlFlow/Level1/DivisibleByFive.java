import java.util.Scanner;

// Program to check if a number is divisible by 5
public class DivisibleByFive {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Check divisibility by 5
        int divisor = 5;
        boolean isDivisible = (number % divisor == 0);

        // Display result
        System.out.println("Is the number " + number + " divisible by 5? " + isDivisible);

        // Close Scanner stream
        input.close();
    }
}
