public class thred3  extends Thread{
    public void run(){
        for(int i=0; i<=6; i++){
            try{
                Thread.sleep(5000);
            }catch(InterruptedException e){
                System.out.println(e);
            }
            System.out.println(i);
        }
    }  
    public static void main(String[] args) {
        thred3 t1 = new thred3();
        t1.start();
    }
    
}
