import java.util.HashMap;

public class getOrDefault {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2 , "Python");
        System.out.println(map.getOrDefault(1, "Unknown"));
        System.out.println(map.getOrDefault(3, "Unknown"));
    }
}
