import java.util.Scanner;

// Program to count the number of digits in an integer
public class DigitCounter {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter an integer: ");
        int number = input.nextInt();

        // Initialize digit counter and working copy
        int count = 0;
        int tempNumber = number;

        // Handle 0 explicitly; otherwise count digits by dividing by 10
        if (tempNumber == 0) {
            count = 1;
        } else {
            while (tempNumber != 0) {
                tempNumber = tempNumber / 10;
                count++;
            }
        }

        // Display total number of digits
        System.out.println("The number of digits in " + number + " is " + count);

        // Close Scanner stream
        input.close();
    }
}
