//write a java program using a lambda expression to sort a list of integers in descending order.[use collections.sort()]
import java.util.*;
public class ques_4 {
    public static void main(String[] args) {
        List<Integer> numbers = Arrays.asList(5, 2, 8, 1, 4);
        
        Collections.sort(numbers, (a, b) -> b.compareTo(a));
        
        System.out.println("Sorted list in descending order: " + numbers);
    }
    

    
}
