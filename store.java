
import java.util.HashMap;

public class store {

    // Store information
    private String storeID;
    private String storeName;

    // Store inventory
    private HashMap<String, Integer> inventory;

    // Constructor
    public store(String storeID, String storeName) {

        this.storeID = storeID;
        this.storeName = storeName;

        inventory = new HashMap<>();

    }

    // Get store ID
    public String getStoreID() {
        return storeID;
    }

    // Get store name
    public String getStoreName() {
        return storeName;
    }

    // Add stock to the store
    public void addStock(String productID, int quantity) {

        int currentStock = inventory.getOrDefault(productID, 0);

        inventory.put(productID, currentStock + quantity);

    }

    // Get stock quantity
    public int getStock(String productID) {

        return inventory.getOrDefault(productID, 0);

    }

    // Remove stock from the store
    public void removeStock(String productID, int quantity) {

        int currentStock = getStock(productID);

        if (quantity > 0 && currentStock >= quantity) {

            inventory.put(productID, currentStock - quantity);

        }

    }

}
