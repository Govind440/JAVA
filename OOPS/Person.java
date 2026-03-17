public class Person {
  private String name; // private = restricted access
  private int age; // private field for age

  // Getter for name
  public String getName() {
    return name;
  }

  // Setter for name
  public void setName(String newName) {
    this.name = newName;
  }

  // Getter for age
  public int getAge() {
    return age;
  }

  // Setter for age with validation
  public void setAge(int newAge) {
    if (newAge > 0) {
      this.age = newAge;
    } else {
      System.out.println("Age must be positive.");
    }
  }
}
