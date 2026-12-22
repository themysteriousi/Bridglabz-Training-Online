public class LoanRiskScreener {
    public static void main(String[] args) {
        int creditScore = 780;
        double annualIncome = 900000.0;
        double debtRatio = 32.0;

        String decision = evaluateLoan(creditScore, annualIncome, debtRatio);
        System.out.println("Loan Decision: " + decision);
    }

    private static String evaluateLoan(int creditScore, double annualIncome, double debtRatio) {
        if (creditScore < 600) {
            return "Rejected";
        }
        if (creditScore >= 750 && debtRatio <= 40.0) {
            return "Approved (Prime 9.0%)";
        }
        if (creditScore >= 600 && creditScore <= 749 && debtRatio <= 35.0 && annualIncome >= 400000.0) {
            return "Approved (Standard 11.5%)";
        }
        return "Manual Review";
    }
}
