
import java.util.HashMap;

public class DistributionCentre {

    // Distribution centre information
    private String centreID;
    private String centreName;

    // Distribution centre inventory
    private HashMap<String, Integer> inventory;

    // Constructor
    public DistributionCentre(String centreID, String centreName) {

        this.centreID = centreID;
        this.centreName = centreName;

        inventory = new HashMap<>();

    }

    // Get distribution centre ID
    public String getCentreID() {
        return centreID;
    }

    // Get distribution centre name
    public String getCentreName() {
        return centreName;
    }

    // Add stock to distribution centre
    public void addStock(String productID, int quantity) {

        int currentStock = inventory.getOrDefault(productID, 0);

        inventory.put(productID, currentStock + quantity);

    }

    // Get available stock
    public int getStock(String productID) {

        return inventory.getOrDefault(productID, 0);

    }

    // Remove stock from distribution centre
    public void removeStock(String productID, int quantity) {

        int currentStock = getStock(productID);

        if (quantity > 0 && currentStock >= quantity) {

            inventory.put(productID, currentStock - quantity);

        }

    }

}
