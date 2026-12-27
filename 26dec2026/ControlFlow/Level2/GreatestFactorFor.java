import java.util.Scanner;

public class GreatestFactorFor {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number: ");
        int num = sc.nextInt();

        int greatestFactor = 1;
        if (num > 1) {
            for (int i = num - 1; i >= 1; i--) {
                if (num % i == 0) {
                    greatestFactor = i;
                    break;
                }
            }
            System.out.println("Greatest factor = " + greatestFactor);
        } else {
            System.out.println("Enter a number greater than 1");
        }

        sc.close();
    }
}
