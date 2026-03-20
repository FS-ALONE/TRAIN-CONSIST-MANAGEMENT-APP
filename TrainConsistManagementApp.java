import java.util.HashSet;
import java.util.Set;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("Train Consist Management System v4.0\n");

        Set<String> bogies = new HashSet<>();

        String[] inputs = {"BG101", "BG102", "BG103", "BG101", "BG104", "BG102"};

        for (String bogie : inputs) {
            boolean added = bogies.add(bogie);

            if (!added) {
                System.out.println("Duplicate ignored: " + bogie);
            }
        }

        System.out.println("\nFinal Unique Bogies:");
        for (String b : bogies) {
            System.out.println(b);
        }

        System.out.println("\nSystem running...");
    }
}