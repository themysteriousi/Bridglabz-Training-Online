public class GridDiagonalSum {
    public static void main(String[] args) {
        int[][] grid = {
            {10, 20, 30},
            {40, 50, 60},
            {70, 80, 90}
        };

        int size = grid.length;
        int primarySum = 0;
        int secondarySum = 0;

        for (int i = 0; i < size; i++) {
            primarySum += grid[i][i];
            secondarySum += grid[i][size - 1 - i];
        }

        System.out.printf("%-18s: %d%n", "Primary Diagonal", primarySum);
        System.out.printf("%-18s: %d%n", "Secondary Diagonal", secondarySum);
    }
}
