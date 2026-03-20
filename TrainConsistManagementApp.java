import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("Train Consist Management System v3.0\n");

        Set<String> bogies = new HashSet<>();

        bogies.add("BG101");
        bogies.add("BG102");
        bogies.add("BG103");

        boolean isAdded = bogies.add("BG101");

        if (!isAdded) {
            System.out.println("Duplicate bogie detected: BG101 not added.");
        }

        System.out.println("\nCurrent Bogies: " + bogies);

        String check = "BG102";
        if (bogies.contains(check)) {
            System.out.println("Bogie " + check + " exists.");
        } else {
            System.out.println("Bogie " + check + " not found.");
        }

        System.out.println("\nSystem running...");
    }
}