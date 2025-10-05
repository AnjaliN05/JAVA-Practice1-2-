import java.util.*;

class Student {
    String name;
    double marks;

    // Constructor
    Student(String name, double marks) {
        this.name = name;
        this.marks = marks;
    }

    @Override
    public String toString() {
        return name + " | Marks: " + marks;
    }
}

public class StudentStreamDemo {
    public static void main(String[] args) {
        // Create a list of students
        List<Student> students = Arrays.asList(
            new Student("Anjali", 82),
            new Student("Rahul", 74),
            new Student("Priya", 91),
            new Student("Karan", 68),
            new Student("Simran", 78)
        );

        System.out.println("Students scoring above 75% (sorted by marks):");

        students.stream()
                .filter(s -> s.marks > 75)                  // Filter marks > 75
                .sorted(Comparator.comparingDouble(s -> s.marks)) // Sort by marks ascending
                .map(s -> s.name)                           // Extract names
                .forEach(System.out::println);              // Print names
    }
}
