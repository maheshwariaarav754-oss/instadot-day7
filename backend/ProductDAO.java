public interface ProductDAO {

    void addProduct(Product product);

    void viewProducts();

    void updateProduct(int productId, double newPrice);

    void deleteProduct(int productId);

    Product findProductById(int productId);
}
