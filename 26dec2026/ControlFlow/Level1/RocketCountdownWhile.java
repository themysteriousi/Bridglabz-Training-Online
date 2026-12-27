import java.util.Scanner;

// Program to perform a rocket launch countdown using a while loop
public class RocketCountdownWhile {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read starting countdown value
        System.out.print("Enter countdown start value: ");
        int counter = input.nextInt();

        // Count down to 1 using a while loop
        while (counter >= 1) {
            System.out.println(counter);
            counter--;
        }

        // Close Scanner stream
        input.close();
    }
}
