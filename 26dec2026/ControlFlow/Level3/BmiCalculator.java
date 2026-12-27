import java.util.Scanner;

public class BmiCalculator {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter weight (kg) and height (cm): ");
        double weight = sc.nextDouble();
        double heightCm = sc.nextDouble();

        if (weight <= 0 || heightCm <= 0) {
            System.out.println("Invalid input");
            sc.close();
            return;
        }

        double heightM = heightCm / 100.0;
        double bmi = weight / (heightM * heightM);

        String status;
        if (bmi < 18.5) {
            status = "Underweight";
        } else if (bmi < 25.0) {
            status = "Normal";
        } else if (bmi < 40.0) {
            status = "Overweight";
        } else {
            status = "Obese";
        }

        System.out.printf("BMI: %.2f%n", bmi);
        System.out.println("Status: " + status);

        sc.close();
    }
}
