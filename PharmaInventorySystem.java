import java.util.*;
import java.time.LocalDate;

class Medicine {
    String name;
    double price;
    int quantity;
    LocalDate expiryDate;

    Medicine(String name, double price, int quantity, LocalDate expiryDate) {
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.expiryDate = expiryDate;
    }

    public String toString() {
        return name + " | Price: " + price + " | Qty: " + quantity + " | Expiry: " + expiryDate;
    }
}

public class PharmaInventorySystem {

    // Linked List for inventory
    static LinkedList<Medicine> inventory = new LinkedList<>();

    // Hash Table for fast lookup
    static HashMap<String, Medicine> medicineMap = new HashMap<>();

    // Queue for billing customers
    static Queue<String> customerQueue = new LinkedList<>();

    // Deque for flexible orders
    static Deque<String> orderDeque = new ArrayDeque<>();

    // Heap for near expiry medicines
    static PriorityQueue<Medicine> expiryHeap = new PriorityQueue<>(Comparator.comparing(m -> m.expiryDate));

    static Scanner sc = new Scanner(System.in);

    // Add Medicine
    static void addMedicine() {
        System.out.print("Enter medicine name: ");
        String name = sc.next();

        System.out.print("Enter price: ");
        double price = sc.nextDouble();

        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();

        System.out.print("Enter expiry date (YYYY-MM-DD): ");
        String dateStr = sc.next();
        LocalDate expiry = LocalDate.parse(dateStr);

        Medicine m = new Medicine(name, price, qty, expiry);

        inventory.add(m);
        medicineMap.put(name, m);
        expiryHeap.add(m);

        System.out.println("Medicine Added Successfully");
    }

    // Display Medicines
    static void displayInventory() {
        for (Medicine m : inventory) {
            System.out.println(m);
        }
    }

    // Searching Medicine
    static void searchMedicine() {
        System.out.print("Enter medicine name to search: ");
        String name = sc.next();

        if (medicineMap.containsKey(name)) {
            System.out.println("Found: " + medicineMap.get(name));
        } else {
            System.out.println("Medicine not found");
        }
    }

    // Sort Medicines by Price
    static void sortByPrice() {
        inventory.sort(Comparator.comparingDouble(m -> m.price));
        System.out.println("Medicines sorted by price:");
        displayInventory();
    }

    // Sort Medicines by Expiry
    static void sortByExpiry() {
        inventory.sort(Comparator.comparing(m -> m.expiryDate));
        System.out.println("Medicines sorted by expiry:");
        displayInventory();
    }

    // Show Near Expiry Medicines (Heap)
    static void nearExpiry() {
        System.out.println("Top Near Expiry Medicine:");
        System.out.println(expiryHeap.peek());
    }

    // Queue for customer billing
    static void addCustomer() {
        System.out.print("Enter customer name: ");
        String name = sc.next();

        customerQueue.add(name);
        System.out.println("Customer added to billing queue");
    }

    static void serveCustomer() {
        if (!customerQueue.isEmpty()) {
            System.out.println("Serving: " + customerQueue.poll());
        } else {
            System.out.println("No customers");
        }
    }

    // Deque operations
    static void addOrderFront() {
        System.out.print("Enter urgent order: ");
        orderDeque.addFirst(sc.next());
    }

    static void addOrderRear() {
        System.out.print("Enter normal order: ");
        orderDeque.addLast(sc.next());
    }

    static void processOrder() {
        if (!orderDeque.isEmpty())
            System.out.println("Processing order: " + orderDeque.removeFirst());
    }

    // Stack for billing expression
    static void calculateTotalCost() {
        double total = 0;
        for (Medicine m : inventory) {
            total += m.price * m.quantity;
        }
        System.out.println("Total Inventory Cost: " + total);
    }

    public static void main(String[] args) {

        while (true) {
            System.out.println("\n--- Pharma Inventory System ---");
            System.out.println("1. Add Medicine");
            System.out.println("2. Display Inventory");
            System.out.println("3. Search Medicine");
            System.out.println("4. Sort by Price");
            System.out.println("5. Sort by Expiry");
            System.out.println("6. Show Near Expiry Medicine");
            System.out.println("7. Add Customer to Queue");
            System.out.println("8. Serve Customer");
            System.out.println("9. Add Urgent Order (Deque)");
            System.out.println("10. Add Normal Order (Deque)");
            System.out.println("11. Process Order");
            System.out.println("12. Calculate Total Cost");
            System.out.println("13. Exit");

            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    addMedicine();
                    break;
                case 2:
                    displayInventory();
                    break;
                case 3:
                    searchMedicine();
                    break;
                case 4:
                    sortByPrice();
                    break;
                case 5:
                    sortByExpiry();
                    break;
                case 6:
                    nearExpiry();
                    break;
                case 7:
                    addCustomer();
                    break;
                case 8:
                    serveCustomer();
                    break;
                case 9:
                    addOrderFront();
                    break;
                case 10:
                    addOrderRear();
                    break;
                case 11:
                    processOrder();
                    break;
                case 12:
                    calculateTotalCost();
                    break;
                case 13:
                    System.exit(0);
                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}