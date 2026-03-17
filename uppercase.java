// wap a java using a lambda expression to print all the element list in uppercase using foreach() and lambda expression    
import java.util.*;
public class uppercase {
    public static void main(String[] args) {
        List<String> list = Arrays.asList("hello", "world", "java", "lambda");
        list.forEach(s -> System.out.println(s.toUpperCase()));
    }
}


