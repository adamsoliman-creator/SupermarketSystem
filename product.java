
public class product {

    // Product information
    private String productID;
    private String productName;
    private String category;

    // Constructor
    public product(String productID, String productName, String category) {

        this.productID = productID;
        this.productName = productName;
        this.category = category;

    }

    // Get product ID
    public String getProductID() {
        return productID;
    }

    // Get product name
    public String getProductName() {
        return productName;
    }

    // Get product category
    public String getCategory() {
        return category;
    }

    // Update product name
    public void setProductName(String productName) {
        this.productName = productName;
    }

    // Update product category
    public void setCategory(String category) {
        this.category = category;
    }

}
