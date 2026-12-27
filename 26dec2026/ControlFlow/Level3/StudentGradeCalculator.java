import java.util.Scanner;

// Program to compute percentage, grade, and remarks from Physics, Chemistry, and Maths marks
public class StudentGradeCalculator {
    public static void main(String[] args) {
        // Create Scanner object for user input
        Scanner input = new Scanner(System.in);

        // Read marks for three subjects
        System.out.print("Enter Physics marks (out of 100): ");
        double physicsMarks = input.nextDouble();
        System.out.print("Enter Chemistry marks (out of 100): ");
        double chemistryMarks = input.nextDouble();
        System.out.print("Enter Maths marks (out of 100): ");
        double mathsMarks = input.nextDouble();

        // Compute average mark (percentage across 3 subjects out of 100 each)
        int subjectCount = 3;
        double averageMark = (physicsMarks + chemistryMarks + mathsMarks) / subjectCount;

        // Determine grade and remarks based on percentage guidelines
        String grade;
        String remarks;
        if (averageMark >= 80.0) {
            grade = "A";
            remarks = "(Level 4, above agency-normalized standards)";
        } else if (averageMark >= 70.0) {
            grade = "B";
            remarks = "(Level 3, at agency-normalized standards)";
        } else if (averageMark >= 60.0) {
            grade = "C";
            remarks = "(Level 2, below, but approaching agency-normalized standards)";
        } else if (averageMark >= 50.0) {
            grade = "D";
            remarks = "(Level 1, well below agency-normalized standards)";
        } else if (averageMark >= 40.0) {
            grade = "E";
            remarks = "(Level 1- , too below agency-normalized standards)";
        } else {
            grade = "R";
            remarks = "(Remedial standards)";
        }

        // Display Average Mark, Grade, and Remarks
        System.out.printf("Average Mark / Percentage: %.2f%%%n", averageMark);
        System.out.println("Grade: " + grade);
        System.out.println("Remarks: " + remarks);

        // Close Scanner stream
        input.close();
    }
}
