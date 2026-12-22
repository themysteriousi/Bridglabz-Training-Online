public class IncomeTaxSlabCalculator {
    public static void main(String[] args) {
        double taxableIncome = 1400000.00;
        double baseTax = computeBaseTax(taxableIncome);
        double cess = baseTax * 0.04;
        double totalTax = baseTax + cess;
        double netTakeHome = taxableIncome - totalTax;

        System.out.printf("%-14s: Rs %.2f%n", "Base Tax", baseTax);
        System.out.printf("%-14s: Rs %.2f%n", "Cess (4%)", cess);
        System.out.printf("%-14s: Rs %.2f%n", "Total Tax", totalTax);
        System.out.printf("%-14s: Rs %.2f%n", "Net Take-Home", netTakeHome);
    }

    private static double computeBaseTax(double income) {
        double tax = 0.0;
        if (income > 1200000.0) {
            tax += (income - 1200000.0) * 0.15;
            income = 1200000.0;
        }
        if (income > 700000.0) {
            tax += (income - 700000.0) * 0.10;
            income = 700000.0;
        }
        if (income > 300000.0) {
            tax += (income - 300000.0) * 0.05;
        }
        return tax;
    }
}
