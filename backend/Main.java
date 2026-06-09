import java.util.Scanner;

public class Main {

    static Scanner scanner = new Scanner(System.in);

    static ProductDAO productDAO = new ProductDAOImpl();

    public static void main(String[] args) {

        int choice = 0;

        while (choice != 6) {

            System.out.println("\n===== Inventory Management System =====");
            System.out.println("1. Add Product");
            System.out.println("2. View Products");
            System.out.println("3. Search Product");
            System.out.println("4. Delete Product");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            choice = scanner.nextInt();
            scanner.nextLine();

            switch (choice) {

                case 1:
                    addProduct();
                    break;

                case 2:
                    productDAO.viewProducts();
                    break;

                case 3:
                    searchProduct();
                    break;

                case 4:
                    deleteProduct();
                    break;

                case 5:
                    System.out.println("Thank you for using the application.");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }

    public static void addProduct() {

        System.out.println("\nSelect Product Type");
        System.out.println("1. Electronics");
        System.out.println("2. Furniture");
        System.out.println("3. Accessories");

        int type = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Product ID: ");
        int productId = scanner.nextInt();
        scanner.nextLine();

        System.out.print("Enter Product Name: ");
        String productName = scanner.nextLine();

        if (productName.trim().isEmpty()) {
            System.out.println("Product Name cannot be empty");
            return;
        }

        System.out.print("Enter Quantity: ");
        int quantity = scanner.nextInt();
        scanner.nextLine();

        if (quantity <= 0) {
            System.out.println("Quantity must be greater than 0");
            return;
        }

        System.out.print("Enter Price: ");
        double price = scanner.nextDouble();
        scanner.nextLine();

        if (price <= 0) {
            System.out.println("Price must be greater than 0");
            return;
        }

        Product product = null;

        if (type == 1) {
            product = new Electronics(
                    productId,
                    productName,
                    quantity,
                    price
            );
        }
        else if (type == 2) {
            product = new Furniture(
                    productId,
                    productName,
                    quantity,
                    price
            );
        }
        else if (type == 3) {
            product = new Accessories(
                    productId,
                    productName,
                    quantity,
                    price
            );
        }

        productDAO.addProduct(product);
    }

    public static void searchProduct() {

        System.out.print("Enter Product ID: ");

        int productId = scanner.nextInt();
        scanner.nextLine();

        Product product =
                productDAO.findProductById(productId);

        if (product == null) {

            System.out.println("Product Not Found");
            return;
        }

        product.displayProductDetails();
    }

    public static void deleteProduct() {

        System.out.print("Enter Product ID: ");

        int productId = scanner.nextInt();
        scanner.nextLine();

        productDAO.deleteProduct(productId);
    }
}