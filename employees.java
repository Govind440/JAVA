//write a java program to filter employees whose salary is greather than 60,000 and return their names in uppercase using map():-
import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;
class Employees {
    private String name;
    private int salary;

    public Employees(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public int getSalary() {
        return salary;
    }
}

public class employees {
    public static void main(String[] args) {
        List<Employees> employees = new ArrayList<>();
        employees.add(new Employees("Alice", 70000));
        employees.add(new Employees("Bob", 50000));
        employees.add(new Employees("Charlie", 80000));

        List<String> filteredNames = employees.stream()
                .filter(emp -> emp.getSalary() > 60000)
                .map(Employees::getName)
                .map(String::toUpperCase)
                .collect(Collectors.toList());

        System.out.println(filteredNames);
    }
}

