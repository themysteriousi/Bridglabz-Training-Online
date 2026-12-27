import java.util.Scanner;

// Program to find the multiplication table of a number from 6 to 9
public class MultiplicationTableSixToNine {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read integer input from user
        System.out.print("Enter a number: ");
        int number = input.nextInt();

        // Loop from 6 to 9 and display each multiplication step
        int startMultiplier = 6;
        int endMultiplier = 9;
        for (int i = startMultiplier; i <= endMultiplier; i++) {
            int product = number * i;
            System.out.println(number + " * " + i + " = " + product);
        }

        // Close Scanner stream
        input.close();
    }
}
