public class Repayment {
    private int paymentId;
    private Loan loan;
    private double amountPaid;
    private String paymentDate;
    private double remainingBalance;

    public Repayment() {
    }

    public Repayment(int paymentId, Loan loan, double amountPaid, String paymentDate, double remainingBalance) {
        this.paymentId = paymentId;
        this.loan = loan;
        this.amountPaid = amountPaid;
        this.paymentDate = paymentDate;
        this.remainingBalance = remainingBalance;
    }

    public int getPaymentId() {
        return paymentId;
    }

    public void setPaymentId(int paymentId) {
        this.paymentId = paymentId;
    }

    public Loan getLoan() {
        return loan;
    }

    public void setLoan(Loan loan) {
        this.loan = loan;
    }

    public double getAmountPaid() {
        return amountPaid;
    }

    public void setAmountPaid(double amountPaid) {
        this.amountPaid = amountPaid;
    }

    public String getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(String paymentDate) {
        this.paymentDate = paymentDate;
    }

    public double getRemainingBalance() {
        return remainingBalance;
    }

    public void setRemainingBalance(double remainingBalance) {
        this.remainingBalance = remainingBalance;
    }

    @Override
    public String toString() {
        return "Repayment [paymentId=" + paymentId + ", loan=" + loan + ", amountPaid=" + amountPaid + ", paymentDate="
                + paymentDate + ", remainingBalance=" + remainingBalance + "]";
    }

    public double calculateRemainingBalance(){
        return loan.getLoanAmount() - amountPaid;

    }

    
}
