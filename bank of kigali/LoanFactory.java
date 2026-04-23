public class LoanFactory {

    public LoanManager createLoan(int loanId, String loanType, double loanAmount, double interestRate, double loanDuration,
            String loanStatus, String officerName, String branchLocation, String extraAttribute){
           
                if(loanType.equalsIgnoreCase("Personal")){
                    return new PersonalLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, extraAttribute);
                    } 
                else if(loanType.equalsIgnoreCase("Home")){
                    return new HomeLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, Double.parseDouble(extraAttribute));
                }
                else if(loanType.equalsIgnoreCase("business")){
                    return new BusinessLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, Double.parseDouble(extraAttribute));
                }
                else if(loanType.equalsIgnoreCase("car")){
                    return new CarLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, Double.parseDouble(extraAttribute));
                }
                else if(loanType.equalsIgnoreCase("agriculture")){
                    return new AgricultureLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, Double.parseDouble(extraAttribute));
                }
                else if(loanType.equalsIgnoreCase("student")){
                    return new StudentLoan(loanId, loanType, loanAmount, interestRate, loanDuration, loanStatus, officerName, branchLocation, extraAttribute);
                } 
                
                else{
                    System.out.println("invalid loan type!");
                    return null;
                }
    
    }
}