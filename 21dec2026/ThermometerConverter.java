public class ThermometerConverter {
    private static final double FEVER_THRESHOLD_C = 37.5;

    public static void main(String[] args) {
        double celsius = 38.0;

        double fahrenheit = (celsius * 9.0 / 5.0) + 32.0;
        String status = (celsius >= FEVER_THRESHOLD_C) ? "Fever Alert" : "Normal Reading";

        System.out.printf("%-10s: %.2f C%n", "Celsius", celsius);
        System.out.printf("%-10s: %.2f F%n", "Fahrenheit", fahrenheit);
        System.out.printf("%-10s: %s%n", "Status", status);
    }
}
