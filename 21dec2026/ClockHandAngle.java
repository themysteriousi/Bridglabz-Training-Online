public class ClockHandAngle {
    public static void main(String[] args) {
        int hour = 3;
        int minute = 30;

        double hourAngle = (hour % 12) * 30.0 + minute * 0.5;
        double minuteAngle = minute * 6.0;
        double diff = Math.abs(hourAngle - minuteAngle);
        double smallerAngle = (diff > 180.0) ? 360.0 - diff : diff;

        System.out.printf("Smaller Hand Angle at %d:%02d -> %.1f degrees%n",
            hour, minute, smallerAngle);
    }
}
