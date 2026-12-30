import java.util.HashMap;

public class getOrDefault {
    public static void main(String[] args) {
        HashMap<Integer,String> map = new HashMap<>();
        map.put(1, "Java");
        map.put(2 , "Python");
        map.putIfAbsent(3, "SQl");//put the value an key if absent
        System.out.println(map.getOrDefault(1, "Unknown"));
        System.out.println(map.getOrDefault(3, "Unknown"));
        System.out.println(map.keySet()); //print the key only
        System.out.println(map.values());//print value only
        System.out.println(map.entrySet());//prin key and value
        System.out.println(map.containsKey(2));//checking whether key is present or not
        System.out.println(map.containsValue("C++"));//check whether the value present or not
        map.clear();
        System.out.println(map.size());
    }
}
