import java.util.Scanner;

// Program to print odd and even numbers between 1 and a natural number entered by the user
public class OddEvenPrinter {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a natural number: ");
        int number = input.nextInt();

        // Check if input is a natural number
        if (number > 0) {
            // Iterate from 1 to number and check odd or even
            for (int i = 1; i <= number; i++) {
                if (i % 2 == 0) {
                    System.out.println(i + " is an even number");
                } else {
                    System.out.println(i + " is an odd number");
                }
            }
        } else {
            System.out.println("The number " + number + " is not a natural number.");
        }

        // Close Scanner stream
        input.close();
    }
}
