
import java.util.ArrayList;

public class InventoryManager {

    // Lists to store system information
    private ArrayList<product> products;
    private ArrayList<store> stores;
    private ArrayList<DistributionCentre> centres;

    // Constructor
    public InventoryManager() {

        products = new ArrayList<>();
        stores = new ArrayList<>();
        centres = new ArrayList<>();

    }

    // Add a product
    public void addProduct(product newProduct) {

        products.add(newProduct);

    }

    // Remove a product
    public void removeProduct(String productID) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProductID().equals(productID)) {

                products.remove(i);
                break;

            }

        }

    }

    // Search for a product
    public product searchProduct(String productID) {

        for (int i = 0; i < products.size(); i++) {

            if (products.get(i).getProductID().equals(productID)) {

                return products.get(i);

            }

        }

        return null;

    }

    // Add a store
    public void addStore(store newStore) {

        stores.add(newStore);

    }

    // Add a distribution centre
    public void addDistributionCentre(DistributionCentre newCentre) {

        centres.add(newCentre);

    }

    // Get all products
    public ArrayList<product> getProducts() {

        return products;

    }

    // Get all stores
    public ArrayList<store> getStores() {

        return stores;

    }

    // Get all distribution centres
    public ArrayList<DistributionCentre> getCentres() {

        return centres;

    }

}
