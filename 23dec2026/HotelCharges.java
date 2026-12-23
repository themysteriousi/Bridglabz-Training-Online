import java.util.Scanner;

public class HotelCharges {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter room type s,d,u ");
        char roomType = sc.next().charAt(0);

        System.out.print("Enter number of nights: ");
        int nights = sc.nextInt();

        System.out.print("Peak season true or false: ");
        boolean isPeakSeason = sc.nextBoolean();

        System.out.print("Weekend true or false: ");
        boolean isWeekend = sc.nextBoolean();

        System.out.print("Breakfast t or f: ");
        boolean hasBreakfast = sc.nextBoolean();

        double nightlyRate;

        if (roomType == 'S') {
            nightlyRate = 2500;
        } else if (roomType == 'D') {
            nightlyRate = 4000;
        } else if (roomType == 'U') {
            nightlyRate = 7000;
        } else {
            System.out.println("Invalid room type");
            sc.close();
            return;
        }

        if (isPeakSeason) {
            nightlyRate += nightlyRate * 0.25;
        }

        if (isWeekend) {
            nightlyRate += 500;
        }

        if (hasBreakfast) {
            nightlyRate += 350;
        }

        double totalCharges = nightlyRate * nights;

        System.out.printf("Nightly Rate: Rs %.2f%n", nightlyRate);
        System.out.printf("%d-Night Total: Rs %.2f%n", nights, totalCharges);

        sc.close();
    }
}