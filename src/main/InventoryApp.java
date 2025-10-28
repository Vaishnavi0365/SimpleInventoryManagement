package main;
import dao.ProductDAO;
import model.Product;
import java.util.*;

public class InventoryApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ProductDAO dao = new ProductDAO();

        while (true) {
            System.out.println("\n--- Simple Inventory Management ---");
            System.out.println("1. Add Product");
            System.out.println("2. View All Products");
            System.out.println("3. Update Product Quantity");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            try {
                switch (choice) {
                    case 1 -> {
                        sc.nextLine();
                        System.out.print("Product Name: ");
                        String name = sc.nextLine();
                        System.out.print("Category: ");
                        String category = sc.nextLine();
                        System.out.print("Quantity: ");
                        int qty = sc.nextInt();
                        System.out.print("Price: ");
                        double price = sc.nextDouble();

                        Product p = new Product(0, name, category, qty, price);
                        dao.addProduct(p);
                        System.out.println("✅ Product added successfully!");
                    }
                    case 2 -> {
                        List<Product> list = dao.getAllProducts();
                        System.out.println("ID | Name | Category | Quantity | Price");
                        for (Product p : list) {
                            System.out.printf("%d | %s | %s | %d | %.2f%n",
                                    p.getProductId(), p.getName(), p.getCategory(), p.getQuantity(), p.getPrice());
                        }
                    }
                    case 3 -> {
                        System.out.print("Enter Product ID to update: ");
                        int id = sc.nextInt();
                        System.out.print("Enter new quantity: ");
                        int qty = sc.nextInt();
                        dao.updateProductQuantity(id, qty);
                        System.out.println("✅ Quantity updated!");
                    }
                    case 4 -> {
                        System.out.print("Enter Product ID to delete: ");
                        int id = sc.nextInt();
                        dao.deleteProduct(id);
                        System.out.println("✅ Product deleted!");
                    }
                    case 5 -> {
                        System.out.println("👋 Exiting...");
                        System.exit(0);
                    }
                    default -> System.out.println("❌ Invalid choice!");
                }
            } catch (Exception e) {
                e.printStackTrace();
            }
        }
    }
}