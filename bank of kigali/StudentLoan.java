public class StudentLoan  extends LoanManager{
    private String institutionName;

    public StudentLoan(String officerName, String branchLocation, String institutionName) {
        super(officerName, branchLocation);
        this.institutionName = institutionName;
    }

    public StudentLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, String institutionName) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.institutionName = institutionName;
    }

    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt(){
        return "Student Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Institution Name: " + institutionName + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override 
    public String generateLoanReport() {
        return super.generateLoanReport() + "\ninstitution Name: " + institutionName;                
    }
    @Override
     public boolean checkEligibility(){
        if (institutionName != null && !institutionName.isEmpty()) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + "StudentLoan [institutionName=" + institutionName + "]";
    }
   

    
}
