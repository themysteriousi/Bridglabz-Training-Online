import java.util.Scanner;

// FizzBuzz program using a while loop for positive integers
public class FizzBuzzWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read positive integer upper limit
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();

        // Check if input is a positive integer
        if (number > 0) {
            int counter = 1;

            // Iterate from 1 to number using while loop
            while (counter <= number) {
                if (counter % 3 == 0 && counter % 5 == 0) {
                    System.out.println("FizzBuzz");
                } else if (counter % 3 == 0) {
                    System.out.println("Fizz");
                } else if (counter % 5 == 0) {
                    System.out.println("Buzz");
                } else {
                    System.out.println(counter);
                }
                counter++;
            }
        } else {
            System.out.println("Please enter a positive integer.");
        }

        // Close Scanner stream
        input.close();
    }
}
