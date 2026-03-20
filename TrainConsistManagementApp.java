import java.util.HashMap;
import java.util.Map;

public class TrainConsistManagementApp {

    public static void main(String[] args) {

        System.out.println("Train Consist Management System v6.0\n");

        Map<String, Integer> bogieMap = new HashMap<>();

        addBogie(bogieMap, "BG101", 72);
        addBogie(bogieMap, "BG102", 60);
        addBogie(bogieMap, "BG103", 80);
        addBogie(bogieMap, "BG101", 75);

        System.out.println("\nTrain Bogie Details:");
        for (String id : bogieMap.keySet()) {
            System.out.println("Bogie: " + id + " | Capacity: " + bogieMap.get(id));
        }

        System.out.println("\nSystem running...");
    }

    static void addBogie(Map<String, Integer> map, String id, int capacity) {

        if (map.containsKey(id)) {
            System.out.println("Duplicate bogie ignored: " + id);
        } else {
            map.put(id, capacity);
            System.out.println("Added: " + id + " with capacity " + capacity);
        }
    }
}