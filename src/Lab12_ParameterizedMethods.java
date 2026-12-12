import java.util.*;

class StudentDetails {
    int id;
    String name;
    double marks;

    StudentDetails(int id, String name, double marks) {
        this.id = id;
        this.name = name;
        this.marks = marks;
    }

    void display() {
        System.out.println("ID: " + id + ", Name: " + name + ", Marks: " + marks);
    }
}

public class Lab12_ParameterizedMethods {
    static void addStudent(ArrayList<StudentDetails> list, int id, String name, double marks) {
        list.add(new StudentDetails(id, name, marks));
        System.out.println("Student added using method parameters.");
    }

    static void searchStudent(ArrayList<StudentDetails> list, int searchId) {
        for (StudentDetails student : list) {
            if (student.id == searchId) {
                student.display();
                return;
            }
        }
        System.out.println("Student not found.");
    }

    static void updateMarks(ArrayList<StudentDetails> list, int id, double newMarks) {
        for (StudentDetails student : list) {
            if (student.id == id) {
                student.marks = newMarks;
                System.out.println("Marks updated.");
                return;
            }
        }
        System.out.println("Student not found.");
    }

    public static void main(String[] args) {
        ArrayList<StudentDetails> students = new ArrayList<>();

        addStudent(students, 1, "Aman", 85.5);
        addStudent(students, 2, "Riya", 91.0);

        System.out.println("\nSearch result:");
        searchStudent(students, 1);

        updateMarks(students, 2, 95.0);

        System.out.println("\nUpdated records:");
        for (StudentDetails student : students) {
            student.display();
        }
    }
}
