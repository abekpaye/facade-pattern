package services;

public class ShippingService {
    private static final String ARRANGE_SHIPPING_MSG = "Shipping product %s to %s%n";

    public void arrangeShipping(String productId, String address) {
        System.out.printf(ARRANGE_SHIPPING_MSG, productId, address);
    }
}
