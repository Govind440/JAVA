// WAP using a lambda expression to compare two integers and return the greather number :
import java.util.*;
interface Compare {
    int compare(int a, int b);
}
public class compare {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter first number: ");
        int num1 = sc.nextInt();
        System.out.print("Enter second number: ");
        int num2 = sc.nextInt();

        Compare compare = (a, b) -> (a > b) ? a : b;
        int greater = compare.compare(num1, num2);
        System.out.println("The greater number is: " + greater);
    }
}