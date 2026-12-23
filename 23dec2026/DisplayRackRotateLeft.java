import java.util.Arrays;

public class DisplayRackRotateLeft {
    public static void main(String[] args) {
        int[] shelf = {10, 20, 30, 40, 50, 60};
        int k = 2;

        int[] rotated = rotateLeft(shelf, k);
        System.out.println("Updated Shelf: " + Arrays.toString(rotated));
    }

    private static int[] rotateLeft(int[] items, int k) {
        int n = items.length;
        int[] result = new int[n];
        if (n == 0) {
            return result;
        }
        int shift = ((k % n) + n) % n;
        for (int i = 0; i < n; i++) {
            result[i] = items[(i + shift) % n];
        }
        return result;
    }
}
