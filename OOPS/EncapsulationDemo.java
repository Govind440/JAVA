public class EncapsulationDemo {
    public static void main(String[] args) {
        // Create a Person instance
        Person person = new Person();

        // Set name and age using setters
        person.setName("John Doe");
        person.setAge(30);

        // Retrieve and print values using getters
        System.out.println("Name: " + person.getName());
        System.out.println("Age: " + person.getAge());

        // Demonstrate validation: try setting invalid age
        person.setAge(-5); // This should print "Age must be positive."
        System.out.println("Age after invalid set: " + person.getAge()); // Should still be 30
    }
}

class Person {
    private String name;
    private int age;

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public int getAge() {
        return age;
    }

    public void setAge(int age) {
        if (age > 0) {
            this.age = age;
        } else {
            System.out.println("Age must be positive.");
        }
    }
}
