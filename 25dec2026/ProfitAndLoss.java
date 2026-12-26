public class ProfitAndLoss {
    public static void main(String[] args) {
        int costPrice = 129;
        int sellingPrice = 191;

        int profit = sellingPrice - costPrice;
        double profitPercentage = ((double) profit / costPrice) * 100.0;

        System.out.printf(
                "The Cost Price is INR %d and Selling Price is INR %d%nThe Profit is INR %d and the Profit Percentage is %.2f%%%n",
                costPrice, sellingPrice, profit, profitPercentage);
    }
}
