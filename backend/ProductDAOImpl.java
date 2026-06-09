import java.util.ArrayList;

public class ProductDAOImpl implements ProductDAO {
    private ArrayList<Product> products = new ArrayList<Product>();

    public ProductDAOImpl() {
        products.add(new Electronics(1, "Laptop", 10, 50000));
    }

    @Override
    public void addProduct(Product product) {
        if (findProductById(product.getProductId()) != null) {
            System.out.println("Product ID already exists.");
            return;
        }
        products.add(product);
        System.out.println("Product Added!");
    }

    @Override
    public void viewProducts() {
        if (products.size() == 0) {
            System.out.println("No products available.");
            return;
        }
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);
            product.displayProductDetails();
            System.out.println("--------------------");
        }
    }

    @Override
    public void updateProduct(int productId, double newPrice) {
        Product product = findProductById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        product.setPrice(newPrice);
        System.out.println("Product Updated!");
    }

    @Override
    public void deleteProduct(int productId) {
        Product product = findProductById(productId);

        if (product == null) {
            System.out.println("Product not found.");
            return;
        }

        products.remove(product);
        System.out.println("Product Deleted!");
    }

    @Override
    public Product findProductById(int productId) {
        for (int i = 0; i < products.size(); i++) {
            Product product = products.get(i);

            if (product.getProductId() == productId) {
                return product;
            }
        }

        return null;
    }
    
    public ArrayList<Product> getProducts() {
        return products;
    }
}
