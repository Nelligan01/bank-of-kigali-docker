import java.util.Scanner;

public class InputValidator {
    Scanner sc = new Scanner(System.in);

public String validateName() {
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else {
            return input;
        }
    }
}    

public double validateLoanAmount(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else {
            try {
                double amount = Double.parseDouble(input);
                if (amount <= 0) {
                    System.out.println("Must be positive!");
                } else {
                    return amount; // ← only returns when valid!
                }
            } catch (NumberFormatException e) {
                System.out.println("Must be a number!");
            }
        }
    }
}

public double validateInterestRate(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else {
            try {
                double rate = Double.parseDouble(input);
                if (rate <= 0) {
                    System.out.println("Must be positive!");
                } else {
                    return rate; // ← only returns when valid!
                }
            } catch (NumberFormatException e) {
                System.out.println("Must be a number!");
            }
        }
    }
  
}

public String validatePhoneNumber(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else if (!input.matches("\\d{10}")) {
            System.out.println("Must be a 10-digit number!");
        } else {
            return input; // ← only returns when valid!
        }
    }

}

public String validateNationalId(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else if (!input.matches("\\d{14}")) {
            System.out.println("Must be a 14-digit number!");
        } else {
            return input; // ← only returns when valid!
        }
    }
}

public int validateLoanId(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else {
            try {
                int id = Integer.parseInt(input);
                if (id <= 0) {
                    System.out.println("Must be positive!");
                } else {
                    return id; // ← only returns when valid!
                }
            } catch (NumberFormatException e) {
                System.out.println("Must be a number!");
            }
        }
    }
}

public int validateLoanDuration(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else {
            try {
                int duration = Integer.parseInt(input);
                if (duration <= 0) {
                    System.out.println("Must be positive!");
                } else {
                    return duration; // ← only returns when valid!
                }
            } catch (NumberFormatException e) {
                System.out.println("Must be a number!");
            }
        }
    }
}

public String validateLoanType(){
    while (true) {
        String input = sc.nextLine();
        if (input.isEmpty()) {
            System.out.println("Cannot be empty!");
        } else if (!input.equalsIgnoreCase("Personal") && !input.equalsIgnoreCase("Business")
                   && !input.equalsIgnoreCase("car") && !input.equalsIgnoreCase("Home")
                   && !input.equalsIgnoreCase("agriculture") && !input.equalsIgnoreCase("student")) {
            System.out.println("Must be 'Personal' or 'Business' or 'Car' or 'Home' or 'Agricultural' or 'Student'!");
        } else {
            return input; // ← only returns when valid!
        }
    }
}

}

