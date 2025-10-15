public class InventoryService {
    public boolean checkStock(String productId, int quantity) {
        System.out.println("Checking stock for " + quantity + " units of product: " + productId);
        return true;  //assume true
    }

    public void reduceStock(String productId, int quantity) {
        System.out.println("Reducing stock by " + quantity + " units for product: " + productId);
    }
}

