public interface Payable {
    public String processPayment();
    public double calculateRemainingBalance();
    public String generatePaymentReceipt();
}
