// Product is an abstract class because we do not want to create a general product directly.
// We will create Electronics, Furniture, or Accessories products.
public abstract class Product {

    // Private variables show encapsulation.
    private int productId;
    private String productName;
    private int quantity;
    private double price;

    // Constructor is used to give values when a product object is created.
    public Product(int productId, String productName, int quantity, double price) {
        this.productId = productId;
        this.productName = productName;
        this.quantity = quantity;
        this.price = price;
    }

    // Getter method for productId.
    public int getProductId() {
        return productId;
    }

    // Setter method for productId.
    public void setProductId(int productId) {
        this.productId = productId;
    }

    // Getter method for productName.
    public String getProductName() {
        return productName;
    }

    // Setter method for productName.
    public void setProductName(String productName) {
        this.productName = productName;
    }

    // Getter method for quantity.
    public int getQuantity() {
        return quantity;
    }

    // Setter method for quantity.
    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }

    // Getter method for price.
    public double getPrice() {
        return price;
    }

    // Setter method for price.
    public void setPrice(double price) {
        this.price = price;
    }

    // This method calculates value of one product type.
    public double calculateProductValue() {
        return quantity * price;
    }

    // Abstract method must be written in child classes.
    public abstract String getProductType();

    // This method displays product details on the console.
    public void displayProductDetails() {
        System.out.println("Product Type  : " + getProductType());
        System.out.println("Product ID    : " + productId);
        System.out.println("Product Name  : " + productName);
        System.out.println("Quantity      : " + quantity);
        System.out.println("Price         : " + price);
        System.out.println("Total Value   : " + calculateProductValue());
    }
}
