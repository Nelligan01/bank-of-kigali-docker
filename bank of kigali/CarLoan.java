public class CarLoan extends LoanManager {
    private double carValue;

    public CarLoan(String officerName, String branchLocation, double carValue) {
        super(officerName, branchLocation);
        this.carValue = carValue;
    }

    public CarLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, double carValue) {
        super(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation);
        this.carValue = carValue;
    }
    @Override
    public double calculateMonthlyInstallment() {
        double monthlyInterestRate = getInterestRate() / 12 / 100;
        double numberOfPayments = getLoanDuration() * 12;
        return (getLoanAmount() * monthlyInterestRate) / (1 - Math.pow(1 + monthlyInterestRate, -numberOfPayments));
    }
    @Override
    public String generatePaymentReceipt(){
        return "Car Loan Payment Receipt: \n" +
                "Loan ID: " + getLoanId() + "\n" +
                "car Value: " + carValue + "\n" +
                "Amount Paid: " + calculateMonthlyInstallment() + "\n" +
                "Remaining Balance: " + calculateRemainingBalance();
    }
    @Override 
    public String generateLoanReport() {
        return super.generateLoanReport() + "\ncar Value: " + carValue;                
    }
    @Override
     public boolean checkEligibility(){
        if (carValue > 10000) {
            return true;
        } else {
            return false;
        }
    }

    @Override
    public String toString() {
        return super.toString() + "CarLoan [carValue=" + carValue + "]";
    }
   
    



}


    
    
    

