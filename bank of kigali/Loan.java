public abstract class Loan {
    private int loanId;
    private String loanType;
    private double loanAmount;
    private double interestRate;
    private double loanDuration;
    private String loanStatus;

    

    public Loan() {
    }

    

    @Override
    public String toString() {
        return "Loan [loanId=" + loanId + ", loanType=" + loanType + ", loanAmount=" + loanAmount + ", interestRate="
                + interestRate + ", loanDuration=" + loanDuration + ", loanStatus=" + loanStatus + "]";
    }



    public Loan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus) {
        this.loanId = loanId;
        this.loanType = loanType;
        this.loanAmount = loanAmount;
        this.interestRate = interestRate;
        this.loanDuration = loanDuration;
        this.loanStatus = loanStatus;
    }

    public int getLoanId() {
        return loanId;
    }

    public void setLoanId(int loanId) {
        this.loanId = loanId;
    }

    public String getLoanType() {
        return loanType;
    }

    public void setLoanType(String loanType) {
        this.loanType = loanType;
    }

    public double getLoanAmount() {
        return loanAmount;
    }

    public void setLoanAmount(double loanAmount) {
        this.loanAmount = loanAmount;
    }

    public double getInterestRate() {
        return interestRate;
    }

    public void setInterestRate(double interestRate) {
        this.interestRate = interestRate;
    }

    public double getLoanDuration() {
        return loanDuration;
    }

    public void setLoanDuration(double loanDuration) {
        this.loanDuration = loanDuration;
    }

    public String getLoanStatus() {
        return loanStatus;
    }

    public void setLoanStatus(String loanStatus) {
        this.loanStatus = loanStatus;
    }

    public abstract double calculateInterest();
    public abstract double calculateMonthlyInstallment();
    public abstract boolean checkEligibility();
    public abstract boolean approveLoan();
    public abstract boolean rejectLoan();
    public abstract double calculateTotalRepayment();
    public abstract String generateLoanReport();
    public abstract boolean validateLoanDetails();

    

    

}
