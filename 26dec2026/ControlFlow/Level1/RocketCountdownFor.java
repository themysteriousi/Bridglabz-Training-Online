import java.util.Scanner;

// Program to perform a rocket launch countdown using a for loop
public class RocketCountdownFor {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown start value: ");
        int counter = input.nextInt();

        // Count down to 1 using a for loop
        for (int i = counter; i >= 1; i--) {
            System.out.println(i);
        }

        // Close Scanner stream
        input.close();
    }
}
