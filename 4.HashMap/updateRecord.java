import java.util.HashMap;

/**
 * updateRecord
 */
public class updateRecord {

    public static void main(String[] args) {
        HashMap<Integer, String> map = new HashMap<>();
        map.put(101, "Sanket");
        map.put(102, "Ram");
        map.put(103, "Tejas");
        map.put(102,"rehul");
        System.out.println(map);
        System.out.print(map.size());
    }
} 