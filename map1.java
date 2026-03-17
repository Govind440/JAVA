import java.util.HashMap;
import java.util.Map;
public class map1{
    public static void main(String[] args) {
        Map<Integer,String>m=new HashMap<>();
        m.put(1,"One");
        m.put(2,"Two");
        m.put(3,"Three");
        System.out.println(m);
        m.put(null,"shyam");
        m.put(5,null);
        System.out.println(m);
        m.put(null,null);
        System.out.println(m);
        m.remove(1);
        System.out.println(m);
        System.out.println(m.containsKey(7));
        System.out.println(m.containsValue("shyam"));
        System.out.println(m.keySet());
        System.out.println(m.values());

    }
}