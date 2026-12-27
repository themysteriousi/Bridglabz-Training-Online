import java.util.Scanner;

public class PowerWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number and power: ");
        int num = sc.nextInt();
        int power = sc.nextInt();

        if (power >= 0) {
            long result = 1;
            int count = 0;

            while (count < power) {
                result *= num;
                count++;
            }

            System.out.println("Result = " + result);
        } else {
            System.out.println("Power must be >= 0");
        }

        sc.close();
    }
}
