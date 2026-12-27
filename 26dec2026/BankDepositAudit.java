import java.util.Scanner;
public class BankDepositAudit {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of deposits: ");
        int n = sc.nextInt();

        int[] deposits = new int[n];

        System.out.println("Enter deposit amounts:");
        for (int i = 0; i < n; i++) {
            deposits[i] = sc.nextInt();
        }
        long total = 0;
        for (int deposit : deposits) {
            if (deposit == 0) {
                System.out.println("Skipped canceled slip");
                continue;
            }
            if (deposit == 99999) {
                System.out.println("Emergency freeze triggered!");
                break;
            }
            total += deposit;
            System.out.println("Counted slip rs" + deposit);
        }
        System.out.println("Audited Valid Total" + total);

        sc.close();
    }
}