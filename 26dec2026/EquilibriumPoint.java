import java.util.Scanner;

public class EquilibriumPoint {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of crate ");
        int n = sc.nextInt();

        int[] weights = new int[n];
        long totalSum = 0;

        System.out.println("Enter crate weights");

        for (int i = 0; i < n; i++) {
            weights[i] = sc.nextInt();
            totalSum += weights[i];
        }

        long leftSum = 0;

        for (int i = 0; i < n; i++) {
            long rightSum = totalSum - leftSum - weights[i];

            if (leftSum == rightSum) {
                System.out.println("Balance Point: Slot " + (i + 1)
                        + " (Wt=" + weights[i] );
                sc.close();
                return;
            }

            leftSum += weights[i];
        }

        System.out.println("No Balance Point");

        sc.close();
    }
}