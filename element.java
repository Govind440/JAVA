// WAP a java program using lambda expression to check wheather a number lies between two given numbers.
import java.util.*;
interface Check{
    boolean check(int a, int b, int c);
}
public class element {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number to check: ");
        int num = sc.nextInt();
        System.out.println("Enter the first number: ");
        int a = sc.nextInt();
        System.out.println("Enter the second number: ");
        int b = sc.nextInt();

        Check check = (x, y, z) -> (x > y && x < z) || (x < y && x > z);
        boolean result = check.check(num, a, b);
        if(result){
            System.out.println(num + " lies between " + a + " and " + b);
        } else {
            System.out.println(num + " does not lie between " + a + " and " + b);
        }
    }
}


