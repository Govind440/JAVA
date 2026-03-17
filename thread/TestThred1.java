class thred1 extends Thread{
    public void run(){
        System.out.println("Thread is running...");
    }  
}
public class TestThred1 {
    public static void main(String[] args) {
        thred1 t1 = new thred1();
        t1.start();
    }
}
