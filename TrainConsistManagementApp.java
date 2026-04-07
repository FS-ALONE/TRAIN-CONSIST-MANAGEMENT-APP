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

        // Create List of Bogies
        List<Bogie> bogies = new ArrayList<>();

        // Add Passenger Bogies
        bogies.add(new Bogie("Sleeper", 72));
        bogies.add(new Bogie("AC Chair", 56));
        bogies.add(new Bogie("First Class", 24));

        // Sort in Ascending Order (Low → High)
        bogies.sort(Comparator.comparingInt(b -> b.capacity));

        System.out.println("Bogies Sorted by Capacity (Ascending):");
        for (Bogie b : bogies) {
            b.display();
        }

        // Sort in Descending Order (High → Low)
        bogies.sort(Comparator.comparingInt((Bogie b) -> b.capacity).reversed());

        System.out.println("\nBogies Sorted by Capacity (Descending):");
        for (Bogie b : bogies) {
            b.display();
        }
    }
}