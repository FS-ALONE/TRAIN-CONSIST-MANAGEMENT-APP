import java.util.*;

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

        // Step 1: Create List of Bogies
        List<Bogie> bogies = new ArrayList<>();
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));
        bogies.add(new Bogie("Sleeper", 70));

        // Step 2: Stream → map → reduce
        int totalSeats = bogies.stream()
                .map(b -> b.capacity)           // Extract capacity
                .reduce(0, Integer::sum);       // Aggregate (sum)

        // Step 3: Display Total
        System.out.println("Total Seating Capacity of Train: " + totalSeats);

        // Step 4: Show Original List (unchanged proof)
        System.out.println("\nOriginal Bogie List:");
        for (Bogie b : bogies) {
            b.display();
        }
    }
}