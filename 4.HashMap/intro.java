// Practice Question 1: Basic HashMap Operations
// Create a Java HashMap<Integer, String> and perform these operations:
// 1. Add 1 → "Apple".
// 2. Add 2 → "Banana".
// 3. Add 3 → "Mango".
// 4. Print the value associated with key 2 using get().
// 5. Check whether key 3 exists using containsKey().
// 6. Print the total number of entries using size().
// 7. Remove key 1 using remove().
// 8. Print the updated size.
import java.util.HashMap;

public class intro {
public static void main(String[] args) {
    HashMap<Integer,String> map = new HashMap<>();
    map.put(1, "Apple");
    map.put(2,"Banana" );
    map.put(3,"Mango" );
    
System.out.println(map.get(2));
System.out.println(map.containsKey(3));
System.out.println(map.size());
System.out.println(map.remove(1));
System.out.print(map.size());


}

    
}