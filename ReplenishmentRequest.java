
public class ReplenishmentRequest {


    // Request information
    private String requestID;
    private String storeID;
    private String productID;

    private int quantityRequired;
    private int currentStock;

    private String priority;




    // Constructor
    public ReplenishmentRequest(String requestID, String storeID,
                                String productID, int quantityRequired,
                                int currentStock, String priority) {

        this.requestID = requestID;
        this.storeID = storeID;
        this.productID = productID;
        this.quantityRequired = quantityRequired;
        this.currentStock = currentStock;
        this.priority = priority;

    }




    // Get request ID
    public String getRequestID() {
        return requestID;
    }




    // Get store IDD
    public String getStoreID() {
        return storeID;
    }




    // Get product ID
    public String getProductID() {
        return productID;
    }




    // Get required quantity
    public int getQuantityRequired() {
        return quantityRequired;
    }




    // Get current stock
    public int getCurrentStock() {
        return currentStock;
    }




    // Get priority
    public String getPriority() {
        return priority;
    }




    // Update request priority
    public void setPriority(String priority) {
        this.priority = priority;
    }

}
