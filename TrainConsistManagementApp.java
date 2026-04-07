import java.util.*;

public class TrainConsistManagementApp {
    public static void main(String[] args) {

        // Step 1: Sorted array of Bogie IDs (VERY IMPORTANT)
        String[] bogieIds = {"BG101", "BG205", "BG309", "BG412", "BG550"};

        // Step 2: Take input
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter Bogie ID to search: ");
        String key = sc.nextLine();

        // Step 3: Initialize pointers
        int low = 0;
        int high = bogieIds.length - 1;
        boolean found = false;

        // Step 4: Binary Search Logic
        while (low <= high) {
            int mid = (low + high) / 2;

            int result = key.compareTo(bogieIds[mid]);

            if (result == 0) {
                System.out.println("Bogie ID found at position: " + mid);
                found = true;
                break;
            } 
            else if (result > 0) {
                low = mid + 1; // search right half
            } 
            else {
                high = mid - 1; // search left half
            }
        }

        // Step 5: Not found case
        if (!found) {
            System.out.println("Bogie ID not found.");
        }

        sc.close();
    }
}