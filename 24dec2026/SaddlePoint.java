public class SaddlePoint {
    public static void main(String[] args) {

        int[][] matrix = {
                { 3, 7, 8 },
                { 9, 11, 13 },
                { 15, 16, 17 }
        };

        int rows = matrix.length;
        int cols = matrix[0].length;
        boolean found = false;

        for (int i = 0; i < rows; i++) {

            int minValue = matrix[i][0];
            int minCol = 0;
            int minCount = 1;

            for (int j = 1; j < cols; j++) {
                if (matrix[i][j] < minValue) {
                    minValue = matrix[i][j];
                    minCol = j;
                    minCount = 1;
                } else if (matrix[i][j] == minValue) {
                    minCount++;
                }
            }
            if (minCount > 1) {
                continue;
            }

            boolean isSaddlePoint = true;

            for (int k = 0; k < rows; k++) {
                if (matrix[k][minCol] > minValue) {
                    isSaddlePoint = false;
                    break;
                }
            }

            if (isSaddlePoint) {
                System.out.println("Saddle Point: " + minValue
                        + " at (Row " + (i + 1)
                        + ", Col " + (minCol + 1) + ")");

                found = true;
            }
        }

        if (!found) {
            System.out.println("No Saddle Point Found");
        }
    }
}