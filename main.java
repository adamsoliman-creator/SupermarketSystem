
import java.util.Scanner;

public class main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create managers
        InventoryManager inventoryManager = new InventoryManager();
        RequestManager requestManager = new RequestManager();

        // Create products
        product milk = new product("P001", "Whole Milk", "Dairy");
        product bread = new product("P002", "White Bread", "Bakery");
        product eggs = new product("P003", "Eggs", "Dairy");

        // Add products
        inventoryManager.addProduct(milk);
        inventoryManager.addProduct(bread);
        inventoryManager.addProduct(eggs);

        // Create stores
        store store1 = new store("S001", "Hayes Supermarket");
        store store2 = new store("S002", "London Supermarket");

        inventoryManager.addStore(store1);
        inventoryManager.addStore(store2);

        // Create distribution centres
        DistributionCentre centre1 =
                new DistributionCentre("DC001", "London Warehouse");

        DistributionCentre centre2 =
                new DistributionCentre("DC002", "Manchester Warehouse");

        inventoryManager.addDistributionCentre(centre1);
        inventoryManager.addDistributionCentre(centre2);

        // Add stock to distribution centres
        centre1.addStock("P001", 500);
        centre1.addStock("P002", 300);
        centre1.addStock("P003", 200);

        centre2.addStock("P001", 400);
        centre2.addStock("P002", 250);
        centre2.addStock("P003", 150);

        // Add initial stock to stores
        store1.addStock("P001", 20);
        store1.addStock("P002", 15);
        store1.addStock("P003", 10);

        store2.addStock("P001", 30);
        store2.addStock("P002", 20);
        store2.addStock("P003", 15);

        int choice = 0;

        // Main menu
        while (choice != 7) {

            System.out.println("\n===== SUPERMARKET STOCK SYSTEM =====");
            System.out.println("1. View Products");
            System.out.println("2. View Store Stock");
            System.out.println("3. View Distribution Centre Stock");
            System.out.println("4. Submit Replenishment Request");
            System.out.println("5. Process Replenishment Requests");
            System.out.println("6. View Outstanding Requests");
            System.out.println("7. Exit");

            System.out.print("Enter your choice: ");

            choice = input.nextInt();
            input.nextLine();

            // View products
            if (choice == 1) {

                System.out.println("\nAvailable Products:");

                for (int i = 0; i < inventoryManager.getProducts().size(); i++) {

                    product currentProduct =
                            inventoryManager.getProducts().get(i);

                    System.out.println(
                            currentProduct.getProductID() + " - " +
                            currentProduct.getProductName() + " - " +
                            currentProduct.getCategory()
                    );

                }

            }

            // View store stock
            else if (choice == 2) {

                System.out.println("\nStore Stock:");

                for (int i = 0; i < inventoryManager.getStores().size(); i++) {

                    store currentStore =
                            inventoryManager.getStores().get(i);

                    System.out.println("\n" + currentStore.getStoreName());

                    for (int j = 0; j < inventoryManager.getProducts().size(); j++) {

                        product currentProduct =
                                inventoryManager.getProducts().get(j);

                        System.out.println(
                                currentProduct.getProductName() + ": " +
                                currentStore.getStock(currentProduct.getProductID())
                        );

                    }

                }

            }




            
            // View distribution centre stock
            else if (choice == 3) {

                System.out.println("\nDistribution Centre Stock:");

                for (int i = 0; i < inventoryManager.getCentres().size(); i++) {

                    DistributionCentre currentCentre =
                            inventoryManager.getCentres().get(i);

                    System.out.println("\n" + currentCentre.getCentreName());

                    for (int j = 0; j < inventoryManager.getProducts().size(); j++) {

                        product currentProduct =
                                inventoryManager.getProducts().get(j);

                        System.out.println(
                                currentProduct.getProductName() + ": " +
                                currentCentre.getStock(currentProduct.getProductID())
                        );

                    }

                }

            }

            // Submit replenishment request
            else if (choice == 4) {

                System.out.print("Enter Request ID: ");
                String requestID = input.nextLine();

                System.out.print("Enter Store ID: ");
                String storeID = input.nextLine();

                System.out.print("Enter Product ID: ");
                String productID = input.nextLine();

                System.out.print("Enter Quantity Required: ");
                int quantity = input.nextInt();
                input.nextLine();

                System.out.print("Enter Priority (High, Medium, Low): ");
                String priority = input.nextLine();

                store selectedStore = null;

                for (int i = 0; i < inventoryManager.getStores().size(); i++) {

                    store currentStore = inventoryManager.getStores().get(i);

                    if (currentStore.getStoreID().equals(storeID)) {

                        selectedStore = currentStore;
                        break;

                    }

                }

                product selectedProduct =
                        inventoryManager.searchProduct(productID);

                if (selectedStore != null && selectedProduct != null
                        && quantity > 0
                        && (priority.equalsIgnoreCase("High")
                        || priority.equalsIgnoreCase("Medium")
                        || priority.equalsIgnoreCase("Low"))) {

                    ReplenishmentRequest request =
                            new ReplenishmentRequest(
                                    requestID,
                                    storeID,
                                    productID,
                                    quantity,
                                    selectedStore.getStock(productID),
                                    priority
                            );

                    requestManager.addRequest(request);

                    System.out.println("Request successfully registered.");

                } else {

                    System.out.println("Invalid request information.");

                }

            }

            // Process requests
            else if (choice == 5) {

                requestManager.processRequests(inventoryManager);

            }

            // View outstanding requests
            else if (choice == 6) {

                requestManager.displayRequests();

            }

            // Exit
            else if (choice == 7) {

                System.out.println("Exiting Supermarket Stock System.");

            }

            else {

                System.out.println("Invalid choice. Please try again.");

            }

        }

        input.close();

    }

}
