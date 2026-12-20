public class StudentMarksGrid {
    public static void main(String[] args) {
        int[][] marks = {
            {80, 70, 90},
            {60, 80, 70},
            {100, 90, 80}
        };

        int studentCount = marks.length;
        int subjectCount = marks[0].length;

        for (int i = 0; i < studentCount; i++) {
            int rowSum = 0;
            for (int j = 0; j < subjectCount; j++) {
                rowSum += marks[i][j];
            }
            double studentAvg = (double) rowSum / subjectCount;
            if (i > 0) {
                System.out.print(" | ");
            }
            System.out.printf("Student %d Avg: %.2f", i + 1, studentAvg);
        }
        System.out.println();

        for (int j = 0; j < subjectCount; j++) {
            int colSum = 0;
            for (int i = 0; i < studentCount; i++) {
                colSum += marks[i][j];
            }
            double subjectAvg = (double) colSum / studentCount;
            if (j > 0) {
                System.out.print(" | ");
            }
            System.out.printf("Subject %d Avg: %.2f", j + 1, subjectAvg);
        }
        System.out.println();
    }
}
