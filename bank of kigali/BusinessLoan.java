public class BusinessLoan extends LoanManager {
    private double businessRevenue;

    public BusinessLoan(String officerName, String branchLocation, double businessValue) {
        super(officerName, branchLocation);
        this.businessRevenue = businessValue;
    }

    public BusinessLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, double businessValue) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.businessRevenue = businessValue;
    }

    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt(){
        return "Business Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Business Revenue: " + businessRevenue + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override 
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nBusiness Revenue: " + businessRevenue;                
    }
    @Override
     public boolean checkEligibility(){
        if (businessRevenue > 10000) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + "BusinessLoan [business revenue =" + businessRevenue + "]";
    }

}
