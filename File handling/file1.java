import java.io.*;
public class file1 {

	public static void main(String[] args) {
	
     File F=new File("C:\\Users\\singh\\OneDrive\\Documents\\pc.txt");
     System.out.println(F.exists());
     
     
    try {
     if(F.createNewFile()) {
    	 System.out.println("successfully run");
     }
    }
    
    catch(IOException e){

     }
    
    System.out.println(F.exists());
    System.out.println(F.getName());
    System.out.println(F.getAbsolutePath());
    System.out.println(F.length());
    System.out.println(F.canWrite());
    System.out.println(F.delete());
    System.out.println(F.exists());
    
    
	}

}