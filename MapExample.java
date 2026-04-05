import java.util.*;

public class MapExample {
    public static void main(String[] args) {
        HashMap<Integer, String> hashMap = new HashMap<>();
        hashMap.put(101, "Kalyani");
        hashMap.put(102, "Pooji");
        hashMap.put(103, "Madhu");
        hashMap.put(104, "Nehah");
        hashMap.put(105, "Satya");

        System.out.println("HashMap elements:");

        Set<Map.Entry<Integer, String>> set1 = hashMap.entrySet();
        Iterator<Map.Entry<Integer, String>> it1 = set1.iterator();

        while (it1.hasNext()) {
            Map.Entry<Integer, String> entry = it1.next();
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }

        
        TreeMap<Integer, String> treeMap = new TreeMap<>();

        treeMap.put(101, "Kalyani");
        treeMap.put(104, "Pooji");
        treeMap.put(105, "Madhu");
        treeMap.put(103, "Satya");
        treeMap.put(102, "Krishna");

        System.out.println("\nTreeMap elements:");

        Set<Map.Entry<Integer, String>> set2 = treeMap.entrySet();
        Iterator<Map.Entry<Integer, String>> it2 = set2.iterator();

        while (it2.hasNext()) {
            Map.Entry<Integer, String> entry = it2.next();
            System.out.println(entry.getKey() + " : " + entry.getValue());
        }
    }
}
