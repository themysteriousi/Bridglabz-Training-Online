import java.util.Scanner;

// Program to check whether a person is eligible to vote
public class VotingEligibility {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Define voting age threshold and read user's age
        int minimumVotingAge = 18;
        System.out.print("Enter age: ");
        int age = input.nextInt();

        // Check if age meets voting eligibility
        if (age >= minimumVotingAge) {
            System.out.println("The person's age is " + age + " and can vote.");
        } else {
            System.out.println("The person's age is " + age + " and cannot vote.");
        }

        // Close Scanner stream
        input.close();
    }
}
