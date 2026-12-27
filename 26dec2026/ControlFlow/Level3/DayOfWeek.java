// Program to compute the day of the week (0=Sunday .. 6=Saturday) from command-line date arguments
public class DayOfWeek {
    public static void main(String[] args) {
        // Validate command-line arguments
        if (args.length < 3) {
            System.out.println("Usage: java DayOfWeek <month> <day> <year>");
            return;
        }

        // Parse month (m), day (d), and year (y) from command-line arguments
        int m = Integer.parseInt(args[0]);
        int d = Integer.parseInt(args[1]);
        int y = Integer.parseInt(args[2]);

        // Apply Gregorian calendar day-of-week formulas using integer division
        int y0 = y - (14 - m) / 12;
        int x = y0 + y0 / 4 - y0 / 100 + y0 / 400;
        int m0 = m + 12 * ((14 - m) / 12) - 2;
        int d0 = (d + x + (31 * m0) / 12) % 7;

        // Display day of week index (0 = Sunday, 1 = Monday, ..., 6 = Saturday)
        System.out.println(d0);
    }
}
