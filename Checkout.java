  class InsufficientFundsException extends Exception {
    InsufficientFundsException(String msg) { super(msg); }
}

class NegativeAmountException extends Exception {
    NegativeAmountException(String msg) { super(msg); }
}

public class SimpleCheckout {
    public static void main(String[] args) {

        double balance = 5000, cartTotal = 7000; // Change to test

        System.out.println("Database connecting...");

        try {
            if(cartTotal < 0) throw new NegativeAmountException("Amount cannot be negative!");
            if(cartTotal > balance) throw new InsufficientFundsException("Insufficient balance!");
            System.out.println("Payment successful: " + cartTotal);
        } 
        catch(Exception e) {
            System.out.println("Error: " + e.getMessage());
        } 
        finally {
            System.out.println("Database connection closed.");
        }
    }
}