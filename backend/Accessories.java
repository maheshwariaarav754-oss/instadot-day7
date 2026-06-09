// Accessories is a child class of Product.
public class Accessories extends Product {

    // Constructor sends values to the parent Product class using super().
    public Accessories(int productId, String productName, int quantity, double price) {
        super(productId, productName, quantity, price);
    }

    // Method overriding: this method gives product type for Accessories.
    @Override
    public String getProductType() {
        return "Accessories";
    }
}
