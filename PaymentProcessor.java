public class PaymentProcessor {
    private static final double TRANSACTION_FEE = 0.02;
    
    public static double processPayment(double amount) {
        if (amount <= 0) {
            System.out.println("Invalid amount");
            return 0;
        }
        
        double fee = amount * TRANSACTION_FEE;
        double total = amount + fee;
        
        System.out.println("Processing payment of: $" + amount);
        System.out.println("Transaction fee: $" + fee);
        System.out.println("Total amount: $" + total);
        
        return total;
    }
    
    public static void main(String[] args) {
        double result = processPayment(100.0);
        System.out.println("Final result: $" + result);
    }
}
