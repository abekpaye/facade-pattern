package services;

public class NotificationService {
    private static final String SEND_CONFIRMATION_MSG= "Sending order confirmation to %s%n";
    public void sendConfirmation(String accountId) {
        System.out.printf(SEND_CONFIRMATION_MSG, accountId);
    }
}