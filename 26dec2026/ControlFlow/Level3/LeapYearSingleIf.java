import java.util.Scanner;

// Program to check whether a given year is a Leap Year using a single if condition
public class LeapYearSingleIf {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Gregorian calendar start year and read user input
        int gregorianStartYear = 1582;
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Single if condition combining Gregorian check and leap year rules
        if (year >= gregorianStartYear && ((year % 4 == 0 && year % 100 != 0) || (year % 400 == 0))) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close Scanner stream
        input.close();
    }
}
