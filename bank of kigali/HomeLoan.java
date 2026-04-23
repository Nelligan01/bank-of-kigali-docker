public class HomeLoan extends LoanManager {
    private double homeValue;

    public HomeLoan(String officerName, String branchLocation, double homeValue) {
        super(officerName, branchLocation);
        this.homeValue = homeValue;
    }

    public HomeLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, double homeValue) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.homeValue = homeValue;
    }

    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt(){
        return "Home Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Home Value: " + homeValue + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override 
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nHome Value: " + homeValue;                
    }
    @Override
     public boolean checkEligibility(){
        if (homeValue > 10000) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + "HomeLoan [homeValue=" + homeValue + "]";
    }
   
    



}
