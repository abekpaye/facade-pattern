package services;

public class PaymentService {
    private static final String PROCESS_PAYMENT_MSG = "Processing payment of $ %d KZT for account: %s%n";

    public boolean processPayment(String accountId, int quantity) {
        //assume all products cost 1000KZT
        System.out.printf(PROCESS_PAYMENT_MSG, quantity * 1000, accountId);
        return true; //assume true
    }
}
