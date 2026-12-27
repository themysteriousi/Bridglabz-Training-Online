import java.util.Scanner;
import java.util.ArrayList;

public class PrimeFactorization {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a number");
        int n = sc.nextInt();
        int originalNumber = n;

        ArrayList<Integer> factors = new ArrayList<>();

        for (int d = 2; d <= Math.sqrt(n); d++) {
            while (n % d == 0) {
                factors.add(d);
                n = n / d;
            }
        }

        if (n > 1) {
            factors.add(n);
        }

        System.out.println("Prima Factors of "
                + originalNumber +  factors);

        sc.close();
    }
}