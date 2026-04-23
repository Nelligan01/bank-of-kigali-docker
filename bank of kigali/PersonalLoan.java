public class PersonalLoan extends LoanManager{

    private String guarantorName;

    public PersonalLoan(String officerName, String branchLocation, String guarantorName) {
        super(officerName, branchLocation);
        this.guarantorName = guarantorName;
    }

    public PersonalLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, String guarantorName) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.guarantorName = guarantorName;
    }

    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt() {
        return "Personal Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Guarantor Name: " + guarantorName + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override
    public String generateLoanReport() {
        return super.generateLoanReport() + "\nGuarantor Name: " + guarantorName;                
    }

    @Override
    public String toString() {
        return  super.toString() + "PersonalLoan [guarantorName=" + guarantorName + "]";
    }
    
    
    
}
