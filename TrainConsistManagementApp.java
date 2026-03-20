import java.util.LinkedList;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("Train Consist Management System v5.0\n");

        LinkedList<String> bogies = new LinkedList<>();

        String[] inputs = {"BG101", "BG102", "BG103", "BG101", "BG104"};

        for (String bogie : inputs) {

            if (!bogies.contains(bogie)) {
                bogies.add(bogie);
                System.out.println("Added: " + bogie);
            } else {
                System.out.println("Duplicate ignored: " + bogie);
            }
        }

        System.out.println("\nFinal Train Order:");
        for (String b : bogies) {
            System.out.println(b);
        }

        System.out.println("\nSystem running...");
    }
}