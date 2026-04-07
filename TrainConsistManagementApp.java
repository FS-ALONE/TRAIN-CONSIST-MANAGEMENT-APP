import java.util.*;
import java.util.stream.*;

// Bogie Class
class Bogie {
    String name;
    int capacity;

    // Constructor
    Bogie(String name, int capacity) {
        this.name = name;
        this.capacity = capacity;
    }

    // Display Method
    void display() {
        System.out.println(name + " - Capacity: " + capacity);
    }
}

// Main Class
public class TrainConsistManagementApp {
    public static void main(String[] args) {

        // Step 1: Create List of Bogies (same as UC7)
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));

        // Step 2: Convert List to Stream and Apply Filter
        List<Bogie> filteredBogies = bogies.stream()
                .filter(b -> b.capacity > 60)   // Condition
                .collect(Collectors.toList());  // Convert back to List

        // Step 3: Display Filtered Bogies
        System.out.println("Filtered Bogies (Capacity > 60):");
        for (Bogie b : filteredBogies) {
            b.display();
        }

        // Step 4: Show Original List (to prove it is unchanged)
        System.out.println("\nOriginal Bogie List:");
        for (Bogie b : bogies) {
            b.display();
        }
    }
}