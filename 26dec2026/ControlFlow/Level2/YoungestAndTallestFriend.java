import java.util.Scanner;

// Program to find the youngest and tallest among Amar, Akbar, and Anthony
public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read ages and heights of the three friends
        System.out.print("Enter Amar's age: ");
        int amarAge = input.nextInt();
        System.out.print("Enter Amar's height (in cm): ");
        double amarHeight = input.nextDouble();

        System.out.print("Enter Akbar's age: ");
        int akbarAge = input.nextInt();
        System.out.print("Enter Akbar's height (in cm): ");
        double akbarHeight = input.nextDouble();

        System.out.print("Enter Anthony's age: ");
        int anthonyAge = input.nextInt();
        System.out.print("Enter Anthony's height (in cm): ");
        double anthonyHeight = input.nextDouble();

        // Determine youngest friend by comparing ages
        String youngestFriend = "Amar";
        int youngestAge = amarAge;
        if (akbarAge < youngestAge) {
            youngestAge = akbarAge;
            youngestFriend = "Akbar";
        }
        if (anthonyAge < youngestAge) {
            youngestAge = anthonyAge;
            youngestFriend = "Anthony";
        }

        // Determine tallest friend by comparing heights
        String tallestFriend = "Amar";
        double tallestHeight = amarHeight;
        if (akbarHeight > tallestHeight) {
            tallestHeight = akbarHeight;
            tallestFriend = "Akbar";
        }
        if (anthonyHeight > tallestHeight) {
            tallestHeight = anthonyHeight;
            tallestFriend = "Anthony";
        }

        // Display youngest and tallest friends
        System.out.println("The youngest friend is " + youngestFriend + " (age: " + youngestAge + ")");
        System.out.println("The tallest friend is " + tallestFriend + " (height: " + tallestHeight + " cm)");

        // Close Scanner stream
        input.close();
    }
}
