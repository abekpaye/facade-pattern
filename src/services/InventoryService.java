package services;

public class InventoryService {
    private static final String CHECK_STOCK_MSG = "Checking stock for %d units of product: %s%n";
    private static final String REDUCE_STOCK_MSG = "Reduce stock by %d units for product: %s%n";

    public boolean checkStock(String productId, int quantity) {
        System.out.printf(CHECK_STOCK_MSG, quantity, productId);
        return true;  //assume true
    }

    public void reduceStock(String productId, int quantity) {
        System.out.printf(REDUCE_STOCK_MSG, quantity, productId);
    }
}

