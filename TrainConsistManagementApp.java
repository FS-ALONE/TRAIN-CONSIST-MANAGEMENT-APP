import java.util.*;

public class TrainConsistManagementApp {
    public static void main(String[] args) {

        // Step 1: Create array of Bogie IDs (unsorted)
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Step 2: Take input from user
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String searchKey = sc.nextLine();

        // Step 3: Linear Search Logic
        boolean found = false;

        for (int i = 0; i < bogieIds.length; i++) {
            if (bogieIds[i].equals(searchKey)) {
                found = true;
                System.out.println("Bogie ID found at position: " + i);
                break; // stop immediately when found
            }
        }

        // Step 4: Result if not found
        if (!found) {
            System.out.println("Bogie ID not found.");
        }

        sc.close();
    }
}