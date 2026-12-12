import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.DoubleSummaryStatistics;

class StudentInfo {
    int id;
    String name;
    String course;
    double marks;

    StudentInfo(int id, String name, String course, double marks) {
        this.id = id;
        this.name = name;
        this.course = course;
        this.marks = marks;
    }

    public String toString() {
        return name + " (" + course + ", " + marks + ")";
    }
}

public class Lab19_CollectorsAnalytics {
    public static void main(String[] args) {
        List<StudentInfo> students = Arrays.asList(
                new StudentInfo(1, "Aman", "CSE", 82),
                new StudentInfo(2, "Riya", "ECE", 91),
                new StudentInfo(3, "Kabir", "CSE", 45),
                new StudentInfo(4, "Neha", "ECE", 68)
        );

        List<StudentInfo> studentList =
                students.stream().collect(Collectors.toList());
        System.out.println("Student list: " + studentList);

        Set<String> courses = students.stream()
                .map(student -> student.course)
                .collect(Collectors.toSet());
        System.out.println("Unique courses: " + courses);

        String names = students.stream()
                .map(student -> student.name)
                .collect(Collectors.joining(", "));
        System.out.println("Student names: " + names);

        Map<String, List<StudentInfo>> groups = students.stream()
                .collect(Collectors.groupingBy(student -> student.course));
        System.out.println("Students grouped by course: " + groups);

        Map<Boolean, List<StudentInfo>> result = students.stream()
                .collect(Collectors.partitioningBy(student -> student.marks >= 50));
        System.out.println("Pass and fail groups: " + result);

        long count = students.stream().collect(Collectors.counting());
        System.out.println("Total students: " + count);

        DoubleSummaryStatistics stats = students.stream()
                .collect(Collectors.summarizingDouble(student -> student.marks));

        System.out.println("Average marks: " + stats.getAverage());
        System.out.println("Minimum marks: " + stats.getMin());
        System.out.println("Maximum marks: " + stats.getMax());
    }
}
