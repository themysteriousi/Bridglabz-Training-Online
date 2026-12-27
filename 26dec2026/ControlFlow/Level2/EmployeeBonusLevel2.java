import java.util.Scanner;

public class EmployeeBonusLevel2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter salary and years of service: ");
        double salary = sc.nextDouble();
        int years = sc.nextInt();

        double bonus = 0.0;
        if (years > 5) {
            bonus = salary * 0.05;
        }

        System.out.println("Bonus = " + bonus);

        sc.close();
    }
}
