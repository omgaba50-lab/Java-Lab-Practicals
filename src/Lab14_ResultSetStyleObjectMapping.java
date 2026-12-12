import java.util.*;

class StudentObject {
    int id;
    String name;
    String course;
    double marks;

    StudentObject(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String toString() {
        return id + " | " + name + " | " + course + " | " + marks;
    }
}

public class Lab14_ResultSetStyleObjectMapping {
    public static void main(String[] args) {
        // Demonstrates converting row-like data into Java objects without a database.
        String[][] rows = {
            {"1", "Aman", "CSE", "85.5"},
            {"2", "Riya", "ECE", "91.0"},
            {"3", "Karan", "CSE", "78.5"}
        };

        ArrayList<StudentObject> students = new ArrayList<>();

        for (String[] row : rows) {
            int id = Integer.parseInt(row[0]);
            String name = row[1];
            String course = row[2];
            double marks = Double.parseDouble(row[3]);

            students.add(new StudentObject(id, name, course, marks));
        }

        System.out.println("Student objects created from row data:");
        for (StudentObject student : students) {
            System.out.println(student);
        }
    }
}
