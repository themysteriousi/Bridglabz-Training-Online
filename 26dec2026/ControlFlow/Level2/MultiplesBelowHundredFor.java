import java.util.Scanner;

public class MultiplesBelowHundredFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number (< 100): ");
        int num = sc.nextInt();

        if (num > 0 && num < 100) {
            for (int i = 99; i >= 1; i--) {
                if (i % num == 0) {
                    System.out.println(i);
                }
            }
        } else {
            System.out.println("Enter a positive number less than 100");
        }

        sc.close();
    }
}
