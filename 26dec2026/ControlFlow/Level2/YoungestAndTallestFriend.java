import java.util.Scanner;

public class YoungestAndTallestFriend {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Amar age & height: ");
        int amarAge = sc.nextInt();
        double amarHt = sc.nextDouble();

        System.out.print("Akbar age & height: ");
        int akbarAge = sc.nextInt();
        double akbarHt = sc.nextDouble();

        System.out.print("Anthony age & height: ");
        int anthonyAge = sc.nextInt();
        double anthonyHt = sc.nextDouble();

        String youngest = "Amar";
        int minAge = amarAge;
        if (akbarAge < minAge) {
            minAge = akbarAge;
            youngest = "Akbar";
        }
        if (anthonyAge < minAge) {
            minAge = anthonyAge;
            youngest = "Anthony";
        }

        String tallest = "Amar";
        double maxHt = amarHt;
        if (akbarHt > maxHt) {
            maxHt = akbarHt;
            tallest = "Akbar";
        }
        if (anthonyHt > maxHt) {
            maxHt = anthonyHt;
            tallest = "Anthony";
        }

        System.out.println("Youngest: " + youngest + " (" + minAge + ")");
        System.out.println("Tallest: " + tallest + " (" + maxHt + ")");

        sc.close();
    }
}
