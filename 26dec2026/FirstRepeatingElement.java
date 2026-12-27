import java.util.Scanner;

public class FirstRepeatingElement {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter  size:");
        int n = sc.nextInt();

        int[] numbers = new int[n];

        System.out.println("Enter nums");

        for (int i = 0; i < n; i++) {
            numbers[i] = sc.nextInt();
        }

        boolean found = false;

        for (int i = 1; i < n && !found; i++) {
            for (int j = 0; j < i; j++) {
                if (numbers[i] == numbers[j]) {
                    System.out.println("First Repeat found"
                            + numbers[i]
                            + " (at Pos" + (i + 1) + ")");

                    found = true;
                    break;
                }
            }
        }
        if (!found) {
            System.out.println("No Repeat found ");
        }

        sc.close();
    }
}