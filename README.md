# Smart Warehouse Grid Locator

## Project Overview
A spatial locator system that maps objects in a 2D warehouse grid. This Java application enables precise coordinate-based item retrieval and management using object-oriented programming principles.

**Semester:** 2nd Semester CSE  
**Subject:** Java Programming  
**Type:** College Exam Submission Project

---

## Problem Statement
Develop a spatial locator system mapping objects in a 2D warehouse grid. Create a GridItem class encapsulating item identifiers and details. Use a Warehouse class to manage a 2D array of these objects, facilitating precise coordinate-based item retrieval.

---

## Project Structure

```
SmartWareHouse.java (Main Source File)
├── GridItem class         (14 lines)
│   ├── Properties: itemId, itemName, category
│   ├── Methods: getters, setters, display()
│
├── Warehouse class        (110 lines)
│   ├── 2D Array Grid: GridItem[][]
│   ├── Methods:
│   │   ├── addItem(row, col, item)
│   │   ├── searchById(itemId)
│   │   ├── searchByName(itemName)
│   │   ├── searchByLocation(row, col)
│   │   ├── updateItem(itemId, newName, newCategory)
│   │   ├── removeItem(itemId)
│   │   ├── displayWarehouse()
│   │   ├── displayStatistics()
│   │   ├── generateReport()
│   │   └── isValid(row, col)
│
└── SmartWareHouse class   (120 lines)
    ├── Main method with menu system
    ├── Input handling methods
    └── 10 Menu-driven operations
```

---

## System Requirements

- **Java Version:** JDK 11 or higher
- **Operating System:** Windows, Linux, macOS
- **Memory:** Minimum 256 MB

---

## Compilation Instructions

### Step 1: Navigate to Project Directory
```bash
cd "c:\Users\taher\OneDrive\Desktop\Java Project"
```

### Step 2: Compile the Source Code
```bash
javac SmartWareHouse.java
```

**Expected Output:**
- SmartWareHouse.class
- Warehouse.class
- GridItem.class

---

## Execution Instructions

### Run the Program
```bash
java SmartWareHouse
```

### Expected Menu Output
```
====== SMART WAREHOUSE GRID LOCATOR ======
1. Display Warehouse
2. Search Item by ID
3. Search Item by Name
4. Search Item by Location
5. Add Item
6. Update Item
7. Remove Item
8. Warehouse Statistics
9. Generate Full Report
10. Exit
Enter Choice: 
```

---

## Features & Menu Options

### 1. Display Warehouse
Shows the complete warehouse grid with row and column labels.
```
========== WAREHOUSE GRID ==========
     Col0   Col1   Col2   Col3   Col4  
Row0 [W101] [ -- ] [ -- ] [ -- ] [ -- ]
Row1 [ -- ] [W102] [ -- ] [ -- ] [W105]
Row2 [ -- ] [ -- ] [W103] [ -- ] [ -- ]
Row3 [ -- ] [ -- ] [ -- ] [ -- ] [W104]
```

### 2. Search Item by ID
Searches for an item using its ID (e.g., W101) and displays its location and details.
```
Enter Item ID: W101
✓ Item Found at Location (0, 0)
  Item ID: W101 | Name: Laptop | Category: Electronics
```

### 3. Search Item by Name
Searches for items by name (uses nested loops for grid traversal).
```
Enter Item Name: Laptop
--- Search Results for: Laptop ---
Location (0, 0):
  Item ID: W101 | Name: Laptop | Category: Electronics
```

### 4. Search Item by Location
Retrieves item at a specific coordinate (row, col).
```
Enter Row: 0
Enter Column: 0
✓ Item at Location (0, 0):
  Item ID: W101 | Name: Laptop | Category: Electronics
```

### 5. Add Item
Adds a new item to the warehouse at specified coordinates.
```
Row: 0
Column: 1
Item ID: W106
Item Name: Printer
Category: Office
✓ Item added at (0, 1)
```

### 6. Update Item
Updates an existing item's name and category.
```
Item ID to Update: W101
New Name: Gaming Laptop
New Category: High-End Electronics
✓ Item updated successfully.
```

### 7. Remove Item
Removes an item from the warehouse.
```
Item ID to Remove: W101
✓ Item removed successfully.
```

### 8. Warehouse Statistics
Displays total, occupied, and empty slots.
```
===== WAREHOUSE STATISTICS =====
Total Slots    : 20
Occupied Slots : 5
Empty Slots    : 15
```

### 9. Generate Full Report
Generates complete inventory report with all items and statistics.
```
====== WAREHOUSE FULL REPORT ======

Location (0, 0):
  Item ID: W101 | Name: Laptop | Category: Electronics

Location (1, 1):
  Item ID: W102 | Name: Keyboard | Category: Accessories
...
===== WAREHOUSE STATISTICS =====
```

### 10. Exit
Closes the program gracefully.

---

## Sample Data (Pre-loaded)

The program initializes with 5 sample items:

| Item ID | Name | Category | Location |
|---------|------|----------|----------|
| W101 | Laptop | Electronics | (0, 0) |
| W102 | Keyboard | Accessories | (1, 1) |
| W103 | Mouse | Accessories | (2, 2) |
| W104 | Monitor | Electronics | (3, 4) |
| W105 | Desk | Furniture | (1, 4) |

---

## Key Implementation Details

### GridItem Class
- **Encapsulation:** Private properties with public getters/setters
- **Constructor:** Initializes itemId, itemName, category
- **Methods:** 
  - `display()` - prints item details

### Warehouse Class
- **2D Array Implementation:** `GridItem[][] grid` (4 rows × 5 columns)
- **Search Algorithm:** Nested loops for coordinate-based retrieval
- **Validation:** `isValid()` method ensures coordinates are within bounds
- **Operations:** CRUD (Create, Read, Update, Delete)

### Main Class (SmartWareHouse)
- **Menu-Driven Interface:** User-friendly console application
- **Input Handling:** Proper Scanner buffer management
- **Error Handling:** Validation for invalid inputs and out-of-bounds coordinates

---

## Technical Highlights

✓ **Object-Oriented Design**
- Classes for GridItem and Warehouse
- Encapsulation and data hiding

✓ **2D Array Usage**
- Efficient spatial data storage
- Coordinate-based access

✓ **Nested Loops**
- Grid traversal for searching
- Iterator pattern for reports

✓ **Input Validation**
- Coordinate boundary checking
- Empty field detection

✓ **Error Handling**
- Try-catch for invalid inputs
- User-friendly error messages

---

## Code Statistics

| Metric | Value |
|--------|-------|
| **Total Lines** | ~250 |
| **Classes** | 3 |
| **Methods** | 20+ |
| **Compilation Status** | ✓ Success |

---

## How to Test Each Feature

### Test Search by ID
```
Choice: 2
Enter Item ID: W103
```
Expected: Find Mouse at location (2, 2)

### Test Search by Name
```
Choice: 3
Enter Item Name: Keyboard
```
Expected: Find W102 at location (1, 1)

### Test Add Item
```
Choice: 5
Row: 0
Column: 3
Item ID: W106
Item Name: Printer
Category: Office
```
Expected: Item added at (0, 3)

### Test Display Warehouse
```
Choice: 1
```
Expected: 4×5 grid showing all items

### Test Generate Report
```
Choice: 9
```
Expected: Complete inventory with statistics

---

## Troubleshooting

| Issue | Solution |
|-------|----------|
| "javac: command not found" | Add Java to system PATH |
| Compilation errors | Ensure file encoding is UTF-8 |
| Input skips menu option | Program fixed with proper Scanner handling |
| Location shows empty | Verify coordinate exists in grid |

---

## Notes for Examiner

✓ **Problem Requirements Met:**
- GridItem class created ✓
- Warehouse class with 2D array ✓
- Grid population via constructors ✓
- Nested loops for searching ✓
- Coordinate-based retrieval ✓

✓ **Best Practices Applied:**
- Clean code structure
- Proper variable naming
- Input validation
- Error handling
- User-friendly interface

---

## Future Enhancements

- File I/O for persistent storage
- Database integration
- Advanced search filters
- Export to CSV/PDF
- Multi-warehouse support

---

## Author Information

**Student Name:** [Mohammad Taherul Raza]  
**ERP ID:** [RU-25-10809]  
**Subject:** OOPs with Java (2nd Semester)  
**Submission Date:** June 13, 2026

---

## License

This project is submitted for academic evaluation purposes.

---

## Support

For any questions or issues with the code, refer to the problem statement and implementation details above.

**Program Status:** ✅ Ready for College Exam Submission
