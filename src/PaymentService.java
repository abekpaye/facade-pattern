class PaymentService {
    public boolean processPayment(String accountId, int quantity) {
        //assume all products cost 1000 tenge
        System.out.println("Processing payment of $" + quantity * 1000 + "KZT for account: " + accountId);
        return true; //assume true
    }
}
