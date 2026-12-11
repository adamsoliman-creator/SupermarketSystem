
import java.util.ArrayList;

public class RequestManager {


    
    // Store replenishment requests
    private ArrayList<ReplenishmentRequest> requests;



    // Constructor
    public RequestManager() {

        requests = new ArrayList<>();

    }



    // Register a new request
    public void addRequest(ReplenishmentRequest request) {

        requests.add(request);

    }



    // Process replenishment requests
    public void processRequests(InventoryManager inventoryManager) {

        String[] priorities = {"High", "Medium", "Low"};



        // Process requests according to priority
        for (int p = 0; p < priorities.length; p++) {

            for (int i = 0; i < requests.size(); i++) {

                ReplenishmentRequest request = requests.get(i);

                if (request.getPriority().equalsIgnoreCase(priorities[p])) {

                    store selectedStore = null;
                    DistributionCentre selectedCentre = null;



                    // Find the store
                    for (int s = 0; s < inventoryManager.getStores().size(); s++) {

                        store currentStore = inventoryManager.getStores().get(s);

                        if (currentStore.getStoreID().equals(request.getStoreID())) {

                            selectedStore = currentStore;
                            break;

                        }

                    }



                    
                    // Find distribution centre with enough stock
                    for (int d = 0; d < inventoryManager.getCentres().size(); d++) {

                        DistributionCentre currentCentre =
                                inventoryManager.getCentres().get(d);

                        if (currentCentre.getStock(request.getProductID())
                                >= request.getQuantityRequired()) {

                            selectedCentre = currentCentre;
                            break;

                        }

                    }




                    // Allocate stock if everything is available
                    if (selectedStore != null && selectedCentre != null) {

                        selectedCentre.removeStock(
                                request.getProductID(),
                                request.getQuantityRequired()
                        );

                        selectedStore.addStock(
                                request.getProductID(),
                                request.getQuantityRequired()
                        );

                        System.out.println("Request " + request.getRequestID()
                                + " successfully fulfilled.");

                        requests.remove(i);
                        i--;

                    }

                }

            }

        }

    }




    // Display remaining requests
    public void displayRequests() {

        for (int i = 0; i < requests.size(); i++) {

            System.out.println("Request ID: "
                    + requests.get(i).getRequestID());

            System.out.println("Priority: "
                    + requests.get(i).getPriority());




        }

    }

}
