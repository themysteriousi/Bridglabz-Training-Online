public class MaximumSubarraySum {
    public static void main(String[] args) {

        int[] profits = { -2, 1, -3, 4, -1, 2, 1, -5 };

        int currentSum = profits[0];
        int maxSum = profits[0];

        for (int i = 1; i < profits.length; i++) {
            currentSum = Math.max(profits[i],
                    currentSum + profits[i]);

            maxSum = Math.max(maxSum, currentSum);
        }

        System.out.println("Best Unbroken Streak Totll " + maxSum);
    }
}