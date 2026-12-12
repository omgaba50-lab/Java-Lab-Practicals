import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.function.Supplier;

class EmployeeRecord {
    int id;
    String name;
    double salary;

    EmployeeRecord(int id, String name, double salary) {
        this.id = id;
        this.name = name;
        this.salary = salary;
    }

    public String toString() {
        return id + " " + name + " " + salary;
    }
}

public class Lab17_LambdaFunctionalInterfaces {
    public static void main(String[] args) {
        List<EmployeeRecord> employees = new ArrayList<>();
        employees.add(new EmployeeRecord(1, "Aman", 45000));
        employees.add(new EmployeeRecord(2, "Riya", 60000));
        employees.add(new EmployeeRecord(3, "Kabir", 35000));

        employees.sort(new Comparator<EmployeeRecord>() {
            public int compare(EmployeeRecord first, EmployeeRecord second) {
                return Double.compare(first.salary, second.salary);
            }
        });
        System.out.println("Sorted using anonymous Comparator: " + employees);

        employees.sort((first, second) ->
                Double.compare(second.salary, first.salary));
        System.out.println("Sorted using lambda: " + employees);

        Predicate<EmployeeRecord> highSalary = employee -> employee.salary >= 45000;
        Function<EmployeeRecord, String> getName =
                employee -> employee.name.toUpperCase();
        Consumer<EmployeeRecord> display = employee -> System.out.println(employee);
        Supplier<EmployeeRecord> newEmployee =
                () -> new EmployeeRecord(4, "Neha", 50000);

        System.out.println("\nEmployees with salary 45000 or more:");
        employees.stream().filter(highSalary).map(getName).forEach(System.out::println);

        System.out.println("\nAll employees:");
        employees.forEach(display);

        System.out.println("New employee from Supplier: " + newEmployee.get());
    }
}
