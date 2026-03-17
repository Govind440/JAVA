

public class ArrayOperations {

    public static void main(String[] args) {

        int arr[] = new int[10];
        int n = 5;

        arr[0]=10;
        arr[1]=20;
        arr[2]=30;
        arr[3]=40;
        arr[4]=50;

        // Insert element
        int pos = 2;
        int value = 25;

        for(int i=n;i>pos;i--){
            arr[i] = arr[i-1];
        }
        arr[pos] = value;
        n++;

        System.out.println("After Insertion:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        // Delete element
        pos = 3;

        for(int i=pos;i<n-1;i++){
            arr[i] = arr[i+1];
        }
        n--;

        System.out.println("\nAfter Deletion:");
        for(int i=0;i<n;i++){
            System.out.print(arr[i]+" ");
        }

        // Search element
        int key = 25;
        int found = -1;

        for(int i=0;i<n;i++){
            if(arr[i]==key){
                found = i;
                break;
            }
        }

        if(found!=-1)
            System.out.println("\nElement found at index "+found);
        else
            System.out.println("\nElement not found");
    }
}