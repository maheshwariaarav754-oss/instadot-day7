// Electronics is a child class of Product.
public class Electronics extends Product {

    // Constructor sends values to the parent Product class using super().
    public Electronics(int productId, String productName, int quantity, double price) {
        super(productId, productName, quantity, price);
    }

    // Method overriding: this method gives product type for Electronics.
    @Override
    public String getProductType() {
        return "Electronics";
    }
}
