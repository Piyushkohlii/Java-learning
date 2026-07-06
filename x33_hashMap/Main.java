
import java.util.HashMap;


public class Main {

    public static void main(String[] args) {
        
        // hash map : a data structure that stores key-value pairs
        //            keys are unique , but values can be duplicated
        //            does not maintain any order , but is memory efficient
        //            hashmap<key,value>

        HashMap<String , Double> map =  new HashMap<>();

        map.put("apple", 0.50); // we use put method to insert elements in a hashmap
        map.put("orange" , 0.75);
        map.put("banana",0.25);
        // map.put("orange" , 0.90); // by this you will not be able to insert a new element iwth the same name of key as previous element but it will override its value with the new element
        // map.remove("apple"); // we can remove any element by adding its key

        // System.out.println(map.get("apple")); // we can get the value of any key by get method
        // System.out.println(map.containsKey("pineapple")); // we can check if a key exist or not 
        // System.out.println(map.containsValue(0.25));
        // System.out.println(map.size());

        // System.out.println(map);

        for(String key : map.keySet()){ // key set is used to get all the keys
            System.out.println(key + ": $" + map.get(key));
        }
    }

}
