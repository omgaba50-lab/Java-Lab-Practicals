import java.util.*;

class StudentData {
    int id;
    String name;
    String course;
    double marks;

    StudentData(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    void display() {
        System.out.println(id + " | " + name + " | " + course + " | " + marks);
    }
}

public class Lab11_StudentRecordOperations {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<StudentData> students = new ArrayList<>();

        System.out.print("Enter ID: ");
        int id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter name: ");
        String name = sc.nextLine();

        System.out.print("Enter course: ");
        String course = sc.nextLine();

        System.out.print("Enter marks: ");
        double marks = sc.nextDouble();

        students.add(new StudentData(id, name, course, marks));
        System.out.println("Record added.");

        System.out.println("\nAll records:");
        for (StudentData student : students) {
            student.display();
        }

        System.out.println("\nSearching for ID " + id + ":");
        for (StudentData student : students) {
            if (student.id == id) {
                student.display();
            }
        }

        sc.close();
    }
}
