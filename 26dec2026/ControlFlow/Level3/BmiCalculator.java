import java.util.Scanner;

// Program to calculate Body Mass Index (BMI) and weight status
public class BmiCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read weight in kg and height in cm
        System.out.print("Enter weight (in kg): ");
        double weightKg = input.nextDouble();
        System.out.print("Enter height (in cm): ");
        double heightCm = input.nextDouble();

        // Validate positive height to prevent division by zero
        if (weightKg <= 0 || heightCm <= 0) {
            System.out.println("Weight and height must be positive values.");
            input.close();
            return;
        }

        // Convert height from cm to meters and compute BMI
        double cmPerMeter = 100.0;
        double heightMeters = heightCm / cmPerMeter;
        double bmi = weightKg / (heightMeters * heightMeters);

        // Determine weight status based on BMI table
        String weightStatus;
        if (bmi < 18.5) {
            weightStatus = "Underweight";
        } else if (bmi < 25.0) {
            weightStatus = "Normal";
        } else if (bmi < 40.0) {
            weightStatus = "Overweight";
        } else {
            weightStatus = "Obese";
        }

        // Display BMI and weight status
        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Weight Status: " + weightStatus);

        // Close Scanner stream
        input.close();
    }
}
