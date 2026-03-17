public class palindrome {
      public static void main(String[] args) {
            int number = 121; // Example number
            String str = Integer.toString(number);
            String reversedStr = new StringBuilder(str).reverse().toString();
            
            if (str.equals(reversedStr)) {
                  System.out.println(number + " is a palindrome.");
            } else {
                  System.out.println(number + " is not a palindrome.");
            }
      }
}
