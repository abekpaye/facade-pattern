import facade.OrderFacade;

import java.util.Scanner;

public class Demo {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Enter account ID: ");
        String accountId = scanner.nextLine();

        System.out.print("Enter product ID: ");
        String productId = scanner.nextLine();

        System.out.print("Enter quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter address: ");
        String address = scanner.nextLine();

        OrderFacade orderFacade = new OrderFacade();
        orderFacade.placeOrder(accountId, productId, quantity, address);
    }
}