public class MissingSealSpotter {
    public static void main(String[] args) {
        int[] scannedSeals = {1, 2, 4, 5, 6};

        int n = scannedSeals.length + 1;
        int expectedSum = n * (n + 1) / 2;

        int actualSum = 0;
        for (int seal : scannedSeals) {
            actualSum += seal;
        }

        int missingSeal = expectedSum - actualSum;
        System.out.printf("Missing Seal Number: %d%n", missingSeal);
    }
}
