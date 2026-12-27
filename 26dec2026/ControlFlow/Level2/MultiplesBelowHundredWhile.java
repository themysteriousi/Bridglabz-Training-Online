import java.util.Scanner;

// Program to find all multiples of a number below 100 using a while loop
public class MultiplesBelowHundredWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Define upper bound and read user input
        int upperLimit = 100;
        System.out.print("Enter a positive integer less than 100: ");
        int number = input.nextInt();

        // Validate that number is positive and less than 100
        if (number > 0 && number < upperLimit) {
            System.out.println("Multiples of " + number + " below 100:");

            // Start counter below 100 and loop down to 1
            int counter = upperLimit - 1;
            while (counter >= 1) {
                if (counter % number == 0) {
                    System.out.println(counter);
                }
                counter--;
            }
        } else {
            System.out.println("Please enter a positive integer less than 100.");
        }

        // Close Scanner stream
        input.close();
    }
}
