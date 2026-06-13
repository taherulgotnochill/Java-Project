import java.util.Scanner;

class GridItem {
    private String itemId;
    private String itemName;
    private String category;

    public GridItem(String itemId, String itemName, String category) {
        this.itemId = itemId;
        this.itemName = itemName;
        this.category = category;
    }

    public String getItemId() { return itemId; }
    public String getItemName() { return itemName; }
    public String getCategory() { return category; }
    public void setItemName(String name) { this.itemName = name; }
    public void setCategory(String cat) { this.category = cat; }

    public void display() {
        System.out.println("  Item ID: " + itemId + " | Name: " + itemName + " | Category: " + category);
    }
}

class Warehouse {
    private GridItem[][] grid;
    private int rows, cols;

    public Warehouse(int rows, int cols) {
        this.rows = rows;
        this.cols = cols;
        this.grid = new GridItem[rows][cols];
    }

    public void addItem(int row, int col, GridItem item) {
        if (isValid(row, col)) {
            if (grid[row][col] != null) {
                System.out.println("✗ Location already occupied.");
            } else {
                grid[row][col] = item;
                System.out.println("✓ Item added at (" + row + ", " + col + ")");
            }
        } else {
            System.out.println("✗ Invalid coordinates.");
        }
    }

    public void displayWarehouse() {
        System.out.println("\n========== WAREHOUSE GRID ==========");
        System.out.print("     ");
        for (int j = 0; j < cols; j++) System.out.printf("Col%-3d", j);
        System.out.println();

        for (int i = 0; i < rows; i++) {
            System.out.printf("Row%d ", i);
            for (int j = 0; j < cols; j++) {
                String item = grid[i][j] == null ? "[ -- ]" : "[" + grid[i][j].getItemId() + "]";
                System.out.printf("%-9s", item);
            }
            System.out.println();
        }
    }

    public void searchById(String itemId) {
        if (itemId == null || itemId.trim().isEmpty()) {
            System.out.println("✗ Item ID cannot be empty.");
            return;
        }
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null && grid[i][j].getItemId().equalsIgnoreCase(itemId.trim())) {
                    System.out.println("\n✓ Item Found at Location (" + i + ", " + j + ")");
                    grid[i][j].display();
                    return;
                }
            }
        }
        System.out.println("✗ Item not found.");
    }

    public void searchByName(String itemName) {
        if (itemName == null || itemName.trim().isEmpty()) {
            System.out.println("✗ Item Name cannot be empty.");
            return;
        }
        
        boolean found = false;
        System.out.println("\n--- Search Results for: " + itemName + " ---");
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null && grid[i][j].getItemName().equalsIgnoreCase(itemName.trim())) {
                    System.out.println("Location (" + i + ", " + j + "):");
                    grid[i][j].display();
                    found = true;
                }
            }
        }
        if (!found) System.out.println("✗ Item not found.");
    }

    public void searchByLocation(int row, int col) {
        if (!isValid(row, col)) {
            System.out.println("✗ Invalid coordinates.");
            return;
        }
        if (grid[row][col] != null) {
            System.out.println("\n✓ Item at Location (" + row + ", " + col + "):");
            grid[row][col].display();
        } else {
            System.out.println("✗ Location is empty.");
        }
    }

    public void updateItem(String itemId, String newName, String newCategory) {
        if (itemId == null || itemId.trim().isEmpty()) {
            System.out.println("✗ Item ID cannot be empty.");
            return;
        }
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null && grid[i][j].getItemId().equalsIgnoreCase(itemId.trim())) {
                    grid[i][j].setItemName(newName.trim());
                    grid[i][j].setCategory(newCategory.trim());
                    System.out.println("✓ Item updated successfully.");
                    return;
                }
            }
        }
        System.out.println("✗ Item not found.");
    }

    public void removeItem(String itemId) {
        if (itemId == null || itemId.trim().isEmpty()) {
            System.out.println("✗ Item ID cannot be empty.");
            return;
        }
        
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null && grid[i][j].getItemId().equalsIgnoreCase(itemId.trim())) {
                    grid[i][j] = null;
                    System.out.println("✓ Item removed successfully.");
                    return;
                }
            }
        }
        System.out.println("✗ Item not found.");
    }

    public void displayStatistics() {
        int occupied = 0;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null) occupied++;
            }
        }
        System.out.println("\n===== WAREHOUSE STATISTICS =====");
        System.out.println("Total Slots    : " + (rows * cols));
        System.out.println("Occupied Slots : " + occupied);
        System.out.println("Empty Slots    : " + (rows * cols - occupied));
    }

    public void generateReport() {
        System.out.println("\n====== WAREHOUSE FULL REPORT ======");
        boolean hasItems = false;
        for (int i = 0; i < rows; i++) {
            for (int j = 0; j < cols; j++) {
                if (grid[i][j] != null) {
                    System.out.println("\nLocation (" + i + ", " + j + "):");
                    grid[i][j].display();
                    hasItems = true;
                }
            }
        }
        if (!hasItems) System.out.println("No items in warehouse.");
        displayStatistics();
    }

    private boolean isValid(int row, int col) {
        return row >= 0 && row < rows && col >= 0 && col < cols;
    }
}

public class SmartWareHouse {
    static Scanner sc = new Scanner(System.in);
    static Warehouse warehouse = new Warehouse(4, 5);

    public static void main(String[] args) {
        warehouse.addItem(0, 0, new GridItem("W101", "Laptop", "Electronics"));
        warehouse.addItem(1, 1, new GridItem("W102", "Keyboard", "Accessories"));
        warehouse.addItem(2, 2, new GridItem("W103", "Mouse", "Accessories"));
        warehouse.addItem(3, 4, new GridItem("W104", "Monitor", "Electronics"));
        warehouse.addItem(1, 4, new GridItem("W105", "Desk", "Furniture"));

        int choice;
        do {
            displayMenu();
            choice = readChoice();

            switch (choice) {
                case 1:
                    warehouse.displayWarehouse();
                    break;
                case 2:
                    searchById();
                    break;
                case 3:
                    searchByName();
                    break;
                case 4:
                    searchByLocation();
                    break;
                case 5:
                    addNewItem();
                    break;
                case 6:
                    updateExistingItem();
                    break;
                case 7:
                    removeExistingItem();
                    break;
                case 8:
                    warehouse.displayStatistics();
                    break;
                case 9:
                    warehouse.generateReport();
                    break;
                case 10:
                    System.out.println("Thank You!");
                    break;
                default:
                    System.out.println("Invalid Choice.");
            }
        } while (choice != 10);

        sc.close();
    }

    static void displayMenu() {
        System.out.println("\n====== SMART WAREHOUSE GRID LOCATOR ======");
        System.out.println("1. Display Warehouse");
        System.out.println("2. Search Item by ID");
        System.out.println("3. Search Item by Name");
        System.out.println("4. Search Item by Location");
        System.out.println("5. Add Item");
        System.out.println("6. Update Item");
        System.out.println("7. Remove Item");
        System.out.println("8. Warehouse Statistics");
        System.out.println("9. Generate Full Report");
        System.out.println("10. Exit");
        System.out.print("Enter Choice: ");
    }

    static int readChoice() {
        try {
            int choice = sc.nextInt();
            sc.nextLine();
            return choice;
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }

    static void searchById() {
        System.out.print("Enter Item ID: ");
        String id = sc.nextLine().trim();
        warehouse.searchById(id);
    }

    static void searchByName() {
        System.out.print("Enter Item Name: ");
        String name = sc.nextLine().trim();
        warehouse.searchByName(name);
    }

    static void searchByLocation() {
        System.out.print("Enter Row: ");
        int row = readIntInput();
        System.out.print("Enter Column: ");
        int col = readIntInput();
        warehouse.searchByLocation(row, col);
    }

    static void addNewItem() {
        System.out.print("Row: ");
        int row = readIntInput();
        System.out.print("Column: ");
        int col = readIntInput();
        System.out.print("Item ID: ");
        String id = sc.nextLine().trim();
        System.out.print("Item Name: ");
        String name = sc.nextLine().trim();
        System.out.print("Category: ");
        String cat = sc.nextLine().trim();
        warehouse.addItem(row, col, new GridItem(id, name, cat));
    }

    static void updateExistingItem() {
        System.out.print("Item ID to Update: ");
        String id = sc.nextLine().trim();
        System.out.print("New Name: ");
        String newName = sc.nextLine().trim();
        System.out.print("New Category: ");
        String newCat = sc.nextLine().trim();
        warehouse.updateItem(id, newName, newCat);
    }

    static void removeExistingItem() {
        System.out.print("Item ID to Remove: ");
        String id = sc.nextLine().trim();
        warehouse.removeItem(id);
    }

    static int readIntInput() {
        try {
            int value = sc.nextInt();
            sc.nextLine();
            return value;
        } catch (Exception e) {
            sc.nextLine();
            return -1;
        }
    }
}