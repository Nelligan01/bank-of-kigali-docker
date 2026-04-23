public class AgricultureLoan extends LoanManager{
    private double farmSize;

    public AgricultureLoan(String officerName, String branchLocation, double farmSize) {
        super(officerName, branchLocation);
        this.farmSize = farmSize;
    }

    public AgricultureLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, double farmSize) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.farmSize = farmSize;
    }
    
    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt(){
        return "agriculture Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Farm Size: " + farmSize + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override 
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nFarm Size: " + farmSize;                
    }
    @Override
     public boolean checkEligibility(){
        if (farmSize > 0) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + "Agriculture Loan [farmSize=" + farmSize + "]";
    }
   
    
}
