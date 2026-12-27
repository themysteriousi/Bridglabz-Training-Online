import java.util.Scanner;

// Program to check if the first number is the smallest of three numbers
public class SmallestOfThree {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read three numbers from user
        System.out.print("Enter first number: ");
        int number1 = input.nextInt();
        System.out.print("Enter second number: ");
        int number2 = input.nextInt();
        System.out.print("Enter third number: ");
        int number3 = input.nextInt();

        // Determine if the first number is smaller than both others
        boolean isFirstSmallest = (number1 < number2) && (number1 < number3);

        // Display result
        System.out.println("Is the first number the smallest? " + isFirstSmallest);

        // Close Scanner stream
        input.close();
    }
}
