public class LoanManager extends Loan implements Payable {
    private String officerName;
    private String branchLocation;

    public double calculateInterest() {
     double interest = (getLoanAmount() * getInterestRate() * getLoanDuration()) / 100;
     return interest;
    }
    public double calculateMonthlyInstallment(){
        double monthlyInstallment = (getLoanAmount() + calculateInterest()) / (getLoanDuration() * 12);
        return monthlyInstallment;
    }
    public boolean checkEligibility(){
        if (getLoanAmount() < 10000) {
            return true;
        } else {
            return false;
        }
    }
    public boolean approveLoan() {
        if (checkEligibility()) {
            setLoanStatus("Approved");
            return true;
        } else {
            setLoanStatus("Rejected");
            return false;
        }
    }
    public boolean rejectLoan() {
        setLoanStatus("Rejected");
        return true;
    }
    public double calculateTotalRepayment(){
        return getLoanAmount() + calculateInterest();
    }
    public String generateLoanReport(){
        return "Loan Report: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Loan Type: " + getLoanType() + "\n" +
                "Loan Amount: " + getLoanAmount() + "\n" +
                "Interest Rate: " + getInterestRate() + "\n" +
                "Loan Duration: " + getLoanDuration() + "\n" +
                "Loan Status: " + getLoanStatus();
    }
    public boolean validateLoanDetails(){
        if (getLoanAmount() <= 0 || getInterestRate() <= 0 || getLoanDuration() <= 0) {
            return false;
        } else {
            return true;
        }
    }

    public String processPayment() {
        return "Processing payment for Loan ID: " + getLoanId();
    }

    public double calculateRemainingBalance() {
        return calculateTotalRepayment() - calculateMonthlyInstallment();
    }

    public String generatePaymentReceipt(){
        return "Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }


    public LoanManager(String officerName, String branchLocation) {
        this.officerName = officerName;
        this.branchLocation = branchLocation;
    }
    public LoanManager(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus);
        this.officerName = officerName;
        this.branchLocation = branchLocation;
    }
    public String getOfficerName() {
        return officerName;
    }
    public void setOfficerName(String officerName) {
        this.officerName = officerName;
    }
    public String getBranchLocation() {
        return branchLocation;
    }
    public void setBranchLocation(String branchLocation) {
        this.branchLocation = branchLocation;
    }
    @Override
    public String toString() {
        return super.toString() +  "LoanManager [officerName=" + officerName + ", branchLocation=" + branchLocation + "]";
    }




    


    

    

}
