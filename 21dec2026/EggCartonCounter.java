public class EggCartonCounter {
    private static final int TRAY_CAPACITY = 12;

    public static void main(String[] args) {
        int totalEggs = 149;

        int fullTrays = totalEggs / TRAY_CAPACITY;
        int leftoverEggs = totalEggs % TRAY_CAPACITY;

        System.out.printf("%-14s: %d%n", "Total Eggs", totalEggs);
        System.out.printf("%-14s: %d%n", "Full Trays(12)", fullTrays);
        System.out.printf("%-14s: %d%n", "Leftover Eggs", leftoverEggs);
    }
}
