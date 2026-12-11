
import java.util.HashMap;

public class DistributionCentre {

    // Distribution centre info
    private String centreID;
    private String centreName;


    
    // Dc inventory
    private HashMap<String, Integer> inventory;



    // Constructor
    public DistributionCentre(String centreID, String centreName) {

        this.centreID = centreID;
        this.centreName = centreName;

        inventory = new HashMap<>();

    }



    // Get dc ID
    public String getCentreID() {
        return centreID;
    }



    // Get dc name
    public String getCentreName() {
        return centreName;
    }



    // Add stock to dc
    public void addStock(String productID, int quantity) {

        int currentStock = inventory.getOrDefault(productID, 0);

        inventory.put(productID, currentStock + quantity);

    }



    // Get available stock
    public int getStock(String productID) {

        return inventory.getOrDefault(productID, 0);

    }



    // Remove stock from dc
    public void removeStock(String productID, int quantity) {

        int currentStock = getStock(productID);

        if (quantity > 0 && currentStock >= quantity) {

            inventory.put(productID, currentStock - quantity);

        }

    }

}
