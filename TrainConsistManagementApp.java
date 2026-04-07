class CargoSafetyException extends RuntimeException {
    public CargoSafetyException(String message) {
        super(message);
    }
}

// Step 2: Goods Bogie Class
class GoodsBogie {
    String type;
    String cargo;

    GoodsBogie(String type) {
        this.type = type;
    }

    // Method to assign cargo safely
    void assignCargo(String cargo) {
        try {
            // Step 3: Validate Rule
            if (type.equalsIgnoreCase("Rectangular") && cargo.equalsIgnoreCase("Petroleum")) {
                throw new CargoSafetyException("Unsafe Assignment: Petroleum cannot be loaded in Rectangular bogie");
            }

            // Safe assignment
            this.cargo = cargo;
            System.out.println(type + " Bogie successfully assigned cargo: " + cargo);

        } catch (CargoSafetyException e) {
            // Step 4: Handle Exception
            System.out.println("Error: " + e.getMessage());

        } finally {
            // Step 5: Always Executes
            System.out.println("Cargo assignment attempt completed for " + type + " bogie\n");
        }
    }

    void display() {
        System.out.println(type + " Bogie carrying: " + (cargo != null ? cargo : "No Cargo"));
    }
}

// Step 6: Main Class
public class TrainConsistManagementApp {
    public static void main(String[] args) {

        GoodsBogie b1 = new GoodsBogie("Cylindrical");
        GoodsBogie b2 = new GoodsBogie("Rectangular");

        // Safe Assignment
        b1.assignCargo("Petroleum");

        // Unsafe Assignment (will trigger exception)
        b2.assignCargo("Petroleum");

        // Another Safe Assignment (program continues)
        b2.assignCargo("Coal");

        // Final Status
        System.out.println("Final Bogie Status:");
        b1.display();
        b2.display();
    }
}