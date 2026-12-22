public class BakeryReceiptTotal {
    private static final double LOAF_PRICE = 40.00;
    private static final double BUN_PRICE = 15.00;
    private static final double CARRY_BAG_FEE = 5.00;

    public static void main(String[] args) {
        int loaves = 3;
        int butterBuns = 4;

        double loafSubtotal = loaves * LOAF_PRICE;
        double bunSubtotal = butterBuns * BUN_PRICE;
        double totalPayable = loafSubtotal + bunSubtotal + CARRY_BAG_FEE;

        String loafLabel = String.format("Bread Loaves (%d x Rs %.2f)", loaves, LOAF_PRICE);
        String bunLabel = String.format("Butter Buns (%d x Rs %.2f)", butterBuns, BUN_PRICE);

        System.out.printf("%-27s: Rs %.2f%n", loafLabel, loafSubtotal);
        System.out.printf("%-27s: Rs %.2f%n", bunLabel, bunSubtotal);
        System.out.printf("%-27s: Rs %.2f%n", "Carry Bag Fee", CARRY_BAG_FEE);
        System.out.printf("%-27s: Rs %.2f%n", "Total Payable", totalPayable);
    }
}
