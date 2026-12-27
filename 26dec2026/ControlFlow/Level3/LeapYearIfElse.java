import java.util.Scanner;

// Program to check whether a given year is a Leap Year using multiple if-else statements
public class LeapYearIfElse {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Gregorian calendar start year and read user input
        int gregorianStartYear = 1582;
        System.out.print("Enter a year (>= 1582): ");
        int year = input.nextInt();

        // Check Gregorian calendar validity and leap year rules using multiple if-else statements
        if (year < gregorianStartYear) {
            System.out.println("Year " + year + " is not in the Gregorian calendar (must be >= 1582).");
        } else if (year % 400 == 0) {
            System.out.println(year + " is a Leap Year");
        } else if (year % 100 == 0) {
            System.out.println(year + " is not a Leap Year");
        } else if (year % 4 == 0) {
            System.out.println(year + " is a Leap Year");
        } else {
            System.out.println(year + " is not a Leap Year");
        }

        // Close Scanner stream
        input.close();
    }
}
