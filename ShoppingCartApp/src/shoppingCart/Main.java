package shoppingCart;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        CartService cartService = new CartService();
        Scanner sc = new Scanner(System.in);
        int choice;

        // Sample products
        Product p1 = new Product(1, "Laptop", 800.00);
        Product p2 = new Product(2, "Phone", 500.00);
        Product p3 = new Product(3, "Headphones", 100.00);

        do {
            System.out.println("\n--- Shopping Cart Menu ---");
            System.out.println("1. Add Product to Cart");
            System.out.println("2. Update Product Quantity");
            System.out.println("3. Remove Product from Cart");
            System.out.println("4. View Cart");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Available Products:");
                    System.out.println(p1);
                    System.out.println(p2);
                    System.out.println(p3);
                    System.out.print("Enter Product ID: ");
                    int id = sc.nextInt();
                    System.out.print("Enter Quantity: ");
                    int qty = sc.nextInt();
                    if (id == 1) cartService.addProduct(p1, qty);
                    else if (id == 2) cartService.addProduct(p2, qty);
                    else if (id == 3) cartService.addProduct(p3, qty);
                    else System.out.println("Invalid Product ID.");
                    break;

                case 2:
                    System.out.print("Enter Product ID to Update: ");
                    id = sc.nextInt();
                    System.out.print("Enter New Quantity: ");
                    qty = sc.nextInt();
                    cartService.updateProductQuantity(id, qty);
                    break;

                case 3:
                    System.out.print("Enter Product ID to Remove: ");
                    id = sc.nextInt();
                    cartService.removeProduct(id);
                    break;

                case 4:
                    cartService.displayCart();
                    break;

                case 5:
                    System.out.println("Exiting...");
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        } while (choice != 5);

        sc.close();
    }
}
