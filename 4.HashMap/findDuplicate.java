import java.util.HashMap;
public class findDuplicate {
    public static void main(String[] args) {
        int[] arr = {10, 20, 30, 20, 40, 10, 50, 30};
        HashMap<Integer,Integer>map = new HashMap<>();
        for(int i = 0 ; i<arr.length;i++){
            if(map.containsKey(arr[i])){
                int frequency = map.get(arr[i]);
                map.put(arr[i], frequency + 1);
            }
            else{
                map.put(arr[i], 1);
            }
          
        }
     for (Integer key : map.keySet()) {

    if (map.get(key) > 1) {
        System.out.println(key);
    }

}

}
    }

