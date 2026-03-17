package DSA_JAVA;
public class ArrayOperations_insert {

    public static void main(String[] args) {

      int[] arr = new int[10];
      int n=5;
      arr[0]=10;
      arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50;

        int pos=2;
        int value=25;
        for(int i=n;i>pos;i--){
            arr[i]=arr[i-1];
        }
        arr[pos]=value;
        n++;
        System.out.println("After Insertion");
        for(int i=0;i<n;i++){
            System.out.println(arr[i]+" ");
        }
    }
}