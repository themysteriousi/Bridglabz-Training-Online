import java.util.Scanner;

// Program to calculate employee bonus based on years of service
public class EmployeeBonus {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Fixed bonus rate and minimum service threshold
        double bonusRate = 0.05;
        int minimumServiceYears = 5;

        // Read employee salary and years of service
        System.out.print("Enter employee salary: ");
        double salary = input.nextDouble();
        System.out.print("Enter years of service: ");
        int yearsOfService = input.nextInt();

        // Compute bonus if service is more than 5 years
        double bonusAmount = 0.0;
        if (yearsOfService > minimumServiceYears) {
            bonusAmount = salary * bonusRate;
        }

        // Print bonus amount
        System.out.println("The bonus amount is " + bonusAmount);

        // Close Scanner stream
        input.close();
    }
}
