import java.util.ArrayList;
import java.util.List;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("Train Consist Management System v2.0\n");

        List<String> bogies = new ArrayList<>();

        bogies.add("S1");
        bogies.add("S2");
        bogies.add("S3");

        System.out.println("Bogies after addition: " + bogies);

        bogies.remove("S2");

        System.out.println("Bogies after removal: " + bogies);

        String checkBogie = "S3";
        if (bogies.contains(checkBogie)) {
            System.out.println("Bogie " + checkBogie + " exists in the train.");
        } else {
            System.out.println("Bogie " + checkBogie + " does not exist.");
        }

        System.out.println("\nSystem running...");
    }
}