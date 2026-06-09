// Furniture is a child class of Product.
public class Furniture extends Product {

    // Constructor sends values to the parent Product class using super().
    public Furniture(int productId, String productName, int quantity, double price) {
        super(productId, productName, quantity, price);
    }

    // Method overriding: this method gives product type for Furniture.
    @Override
    public String getProductType() {
        return "Furniture";
    }
}
