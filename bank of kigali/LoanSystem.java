/*
 * if by any chance the program can't run normally in vs code pls run it manually as follow

HOW TO RUN:
 * 1. Open terminal in project folder
 * 2. Type: javac *.java
 * 3. Type: java LoanSystem
 */

public class LoanSystem {
    public static void main(String[] args) {

        InputValidator validator = new InputValidator();
        LoanFactory factory = new LoanFactory();

        System.out.println("====== BANK OF KIGALI LOAN SYSTEM ======");

        // ================= CUSTOMER =================
        System.out.println("\nEnter Customer ID:");
        int customerId = validator.validateLoanId();

        System.out.println("Enter Customer Name:");
        String name = validator.validateName();

        System.out.println("Enter National ID:");
        String nationalId = validator.validateNationalId();

        System.out.println("Enter Phone Number:");
        String phone = validator.validatePhoneNumber();

        Customer customer = new Customer(customerId, name, nationalId, phone);

        // ================= LOAN =================
        System.out.println("\nEnter Loan ID:");
        int loanId = validator.validateLoanId();

        System.out.println("Enter Loan Type (Personal, Home, Business, Car, Agricultural, Student):");
        String loanType = validator.validateLoanType();

        System.out.println("Enter Loan Amount:");
        double amount = validator.validateLoanAmount();

        System.out.println("Enter Interest Rate:");
        double rate = validator.validateInterestRate();

        System.out.println("Enter Loan Duration (in years):");
        double duration = validator.validateLoanDuration();

      

        System.out.println("Enter Officer Name:");
        String officer = validator.validateName();

        System.out.println("Enter Branch Location:");
        String branch = validator.validateName();

        // Extra attribute (depends on loan type)
        String extra;
if (loanType.equalsIgnoreCase("Personal")) {
    System.out.println("Enter Guarantor Name:");
    extra = validator.validateName();
} else if (loanType.equalsIgnoreCase("Home")) {
    System.out.println("Enter Property Value (e.g. 80000):");
    extra = String.valueOf(validator.validateLoanAmount());
} else if (loanType.equalsIgnoreCase("Car")) {
    System.out.println("Enter Car Value (e.g. 15000):");
    extra = String.valueOf(validator.validateLoanAmount());
} else if (loanType.equalsIgnoreCase("Business")) {
    System.out.println("Enter Business Revenue (e.g. 50000):");
    extra = String.valueOf(validator.validateLoanAmount());
} else if (loanType.equalsIgnoreCase("Student")) {
    System.out.println("Enter University/Institution Name:");
    extra = validator.validateName();
} else {
    System.out.println("Enter Farm Size in hectares (e.g. 5):");
    extra = String.valueOf(validator.validateLoanAmount());
}

        // Create Loan using Factory (POLYMORPHISM )
        LoanManager loan = factory.createLoan(
                loanId, loanType, amount, rate, duration,
                "Pending", officer, branch, extra
        );

        if (loan == null) {
            System.out.println("Loan creation failed!");
            return;
        }

        // ================= VALIDATION =================
        if (!loan.validateLoanDetails()) {
            System.out.println("Invalid loan details!");
            return;
        }

        // ================= APPROVAL =================
        loan.approveLoan();

        // ================= PAYMENT =================
        System.out.println("\nEnter Payment ID:");
        int paymentId = validator.validateLoanId();

        System.out.println("Enter Amount to Pay:");
        double paidAmount = validator.validateLoanAmount();

        
        System.out.println("Enter Payment Date:");
        String date = validator.validateName();

        Repayment repayment = new Repayment(
                paymentId,
                loan,
                paidAmount,
                date,
                loan.calculateRemainingBalance()
        );

        // ================= OUTPUT =================
        System.out.println("\n====== CUSTOMER DETAILS ======");
        System.out.println(customer);

        System.out.println("\n====== LOAN DETAILS ======");
        System.out.println(loan.generateLoanReport());

        System.out.println("\n====== PAYMENT PROCESS ======");
        System.out.println(loan.processPayment());
        System.out.println(loan.generatePaymentReceipt());

        System.out.println("\n====== REPAYMENT SUMMARY ======");
        System.out.println(repayment);

        System.out.println("\n====== SYSTEM COMPLETE ======");
    }
}