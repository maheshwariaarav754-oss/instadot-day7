public class TestDAO {

    public static void main(String[] args) {

        ProductDAO productDAO = new ProductDAOImpl();

        Product phone =
                new Electronics(2, "Mobile Phone", 5, 20000);

        Product chair =
                new Furniture(3, "Chair", 15, 1500);

        Product mouse =
                new Accessories(4, "Mouse", 20, 500);

        productDAO.addProduct(phone);
        productDAO.addProduct(chair);
        productDAO.addProduct(mouse);

        System.out.println("\nProducts after adding:");
        productDAO.viewProducts();

        productDAO.updateProduct(2, 18000);

        System.out.println("\nProducts after updating price:");
        productDAO.viewProducts();

        productDAO.deleteProduct(3);

        System.out.println("\nProducts after deleting:");
        productDAO.viewProducts();

        System.out.println("Program Executed Successfully");
    }
}
