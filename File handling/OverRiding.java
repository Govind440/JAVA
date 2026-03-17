class vehicle{
    void run(){
        System.out.println("Vehicle is running");
    }
}
// creating a child class
class bike2 extends vehicle{
    void run(){
        System.out.println("Bike is running safely");
    }
}
public class OverRiding{
    public static void main(String[] args) {
        bike2 obj = new bike2();
        obj.run(); // calling the method
    }
}