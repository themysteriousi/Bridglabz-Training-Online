public class ElectricityAverageAudit {
    public static void main(String[] args) {
        int[] monthlyUnits = {180, 220, 195, 310, 275, 200};

        int totalUnits = 0;
        int peakMonth = 1;
        int peakUnits = monthlyUnits[0];

        // First pass: total usage and peak month (1-based)
        for (int i = 0; i < monthlyUnits.length; i++) {
            totalUnits += monthlyUnits[i];
            if (monthlyUnits[i] > peakUnits) {
                peakUnits = monthlyUnits[i];
                peakMonth = i + 1;
            }
        }

        double average = (double) totalUnits / monthlyUnits.length;

        // Second pass: count months strictly above average
        int aboveAverageCount = 0;
        for (int units : monthlyUnits) {
            if (units > average) {
                aboveAverageCount++;
            }
        }

        System.out.printf("6-Month Average : %.2f units%n", average);
        System.out.printf("Peak Month : Month %d (%d units)%n", peakMonth, peakUnits);
        System.out.printf("Above-Average Mos : %d%n", aboveAverageCount);
    }
}
