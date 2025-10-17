package facade;
import services.*;

public class OrderFacade {
    private final InventoryService inventory;
    private final PaymentService payment;
    private final ShippingService shipping;
    private final NotificationService notification;

    public OrderFacade() {
        this.inventory = new InventoryService();
        this.payment = new PaymentService();
        this.shipping = new ShippingService();
        this.notification = new NotificationService();
    }

    public void placeOrder(String accountId, String productId, int quantity, String address) {
        System.out.println("Starting order process...");

        if (inventory.checkStock(productId, quantity)) {
            if (payment.processPayment(accountId, quantity)) {
                inventory.reduceStock(productId, quantity);
                shipping.arrangeShipping(productId, address);
                notification.sendConfirmation(accountId);
                System.out.println("Order placed successfully!");
            } else {
                System.out.println("Payment failed. Order cancelled.");
            }
        } else {
            System.out.println("Product out of stock. Order cancelled.");
        }
    }
}