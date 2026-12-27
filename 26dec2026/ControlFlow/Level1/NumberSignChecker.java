import java.util.Scanner;

// Program to check whether a number is positive, negative, or zero
public class NumberSignChecker {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read number from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Classify the number sign
        if (number > 0) {
            System.out.println("positive");
        } else if (number < 0) {
            System.out.println("negative");
        } else {
            System.out.println("zero");
        }

        // Close Scanner stream
        input.close();
    }
}
