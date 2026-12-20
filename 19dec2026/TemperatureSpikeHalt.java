public class TemperatureSpikeHalt {
    public static void main(String[] args) {
        int[] readings = {4, -15, 6, 9, 7, 11};
        boolean spikeFound = false;

        for (int i = 0; i < readings.length; i++) {
            int temp = readings[i];

            if (temp < -10) {
                System.out.printf("Skipped Glitch : %d C%n", temp);
                continue;
            }

            if (temp > 8) {
                System.out.printf("Danger Spike Halted at Reading #%d (%d C)%n", i + 1, temp);
                spikeFound = true;
                break;
            }
        }

        if (!spikeFound) {
            System.out.println("All Safe");
        }
    }
}
