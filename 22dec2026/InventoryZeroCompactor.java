import java.util.Arrays;

public class InventoryZeroCompactor {
    public static void main(String[] args) {
        int[] rowCounts = {0, 14, 0, 28, 9, 0, 35};

        int writePos = 0;
        for (int count : rowCounts) {
            if (count != 0) {
                rowCounts[writePos++] = count;
            }
        }
        while (writePos < rowCounts.length) {
            rowCounts[writePos++] = 0;
        }

        System.out.println("Compacted Row: " + Arrays.toString(rowCounts));
    }
}
