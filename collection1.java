

import java.util.HashMap;
import java.util.Map;

// This program demonstrates the use of Java Collections Framework by mapping a list of strings (fruit names) and printing them out.
public class collection1{
    public static void main(String[]args){
        Map<Integer, String> fruitMap = new HashMap<>();
        fruitMap.put(1, "Apple");
        fruitMap.put(2, "Banana");
        fruitMap.put(3, "Cherry");
        for(Map.Entry<Integer, String> entry : fruitMap.entrySet()){
            System.out.println("Key: " + entry.getKey() + ", Value: " + entry.getValue());
        }

    }
}