import java.util.*;
public class hashmap {
    public static void main(String [] args){
        HashMap <String, Integer> map = new HashMap<>();
        map.put("India", 120);
        map.put("US", 50);
        map.put("China", 150);

        System.out.println(map);
        if(map.containsKey("China")){
            System.out.println("China is present in Hashmap");
        }else{
            System.out.println("China is not present in Hashmap.");
        }

        System.out.println(map.get("India"));
        System.out.println(map.get("Indonesia"));
        //Iteration

        //for(int val: arr)

        for(Map.Entry<String, Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }

        Set<String> Keys = map.keySet();
        for(String key : Keys){
            System.out.println(key+"="+ map.get(key));
        }
        map.remove("China");
        for(Map.Entry<String, Integer> e : map.entrySet()){
            System.out.println(e.getKey());
            System.out.println(e.getValue());
        }
    }
    
}
