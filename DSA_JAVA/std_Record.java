// simple student class(student record)
class student{
    int id;
    String name;
    double marks;
    void display(){
        System.out.println("ID: "+id);
        System.out.println("Name: "+name);
        System.out.println("Marks: "+marks);
    }
    public static void main(String[] args) {
        student s1 = new student();
        s1.id = 99;
        s1.name = "Govind Sharma";
        s1.marks = 85.5;
        s1.display();
    }
}