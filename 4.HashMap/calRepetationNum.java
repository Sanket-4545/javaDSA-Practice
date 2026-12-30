import java.util.HashMap;

public class calRepetationNum {
    public static void main(String[] args) {
        int[] arr = {4, 2, 4, 3, 2, 4, 5, 3};
        HashMap<Integer,Integer> map = new HashMap<>();
        for(int i = 0 ; i < arr.length;i++){
            if(map.containsKey(arr[i])){
                int  count = map.get(arr[i]);
                map.put(arr[i], count+1);
            }
            else{
                map.put(arr[i], 1);
            }
        }
        System.out.println(map);
    }
}
