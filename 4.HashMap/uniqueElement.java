import java.util.HashMap;

public class uniqueElement {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10, 50, 60};
        HashMap<Integer, Integer> map = new HashMap<>();
        for(int i = 0 ; i<arr.length; i++){
            if (map.containsKey(arr[i])) {
                int count = map.get(arr[i]);
                map.put(arr[i], count + 1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        for (Integer key : map.keySet()) {

    if (map.get(key) == 1) {
        System.out.println(key);
    }

}
    }
}
