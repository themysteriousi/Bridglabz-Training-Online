import java.util.Scanner;

public class SumOfNaturalNumbersWhile {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter n: ");
        int n = sc.nextInt();

        if (n > 0) {
            long formulaSum = (long) n * (n + 1) / 2;
            long loopSum = 0;
            int i = 1;

            while (i <= n) {
                loopSum += i;
                i++;
            }

            System.out.println("Formula sum: " + formulaSum);
            System.out.println("While loop sum: " + loopSum);
            System.out.println("Both match: " + (formulaSum == loopSum));
        } else {
            System.out.println(n + " is not a natural number");
        }

        sc.close();
    }
}
