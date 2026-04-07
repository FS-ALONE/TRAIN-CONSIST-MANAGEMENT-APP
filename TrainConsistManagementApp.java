import java.util.*;

public class TrainConsistManagementApp {
    public static void main(String[] args) {

        // Step 1: Create bogie collection (try empty list to test)
        List<String> bogieIds = new ArrayList<>();
        // Uncomment below to test valid case
        // bogieIds.add("BG101");
        // bogieIds.add("BG205");

        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        try {
            // Step 2: Defensive Check
            if (bogieIds.isEmpty()) {
                throw new IllegalStateException("Cannot perform search: No bogies available in the train.");
            }

            // Step 3: Linear Search (can be replaced with binary)
            boolean found = false;

            for (String id : bogieIds) {
                if (id.equals(key)) {
                    System.out.println("Bogie ID found: " + id);
                    found = true;
                    break;
                }
            }

            if (!found) {
                System.out.println("Bogie ID not found.");
            }

        } catch (IllegalStateException e) {
            // Step 4: Handle Exception
            System.out.println("Error: " + e.getMessage());
        }

        sc.close();
    }
}