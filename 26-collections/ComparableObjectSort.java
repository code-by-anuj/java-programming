import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

class Student implements Comparable<Student> {
    int rollNumber;
    String name;

    Student(int rollNumber, String name) {
        this.rollNumber = rollNumber;
        this.name = name;
    }

    @Override
    public int compareTo(Student other) {
        return Integer.compare(rollNumber, other.rollNumber);
    }

    @Override
    public String toString() {
        return rollNumber + " - " + name;
    }
}

public class ComparableObjectSort {
    public static void main(String[] args) {
        List<Student> students = new ArrayList<>();
        students.add(new Student(103, "Riya"));
        students.add(new Student(101, "Amit"));
        students.add(new Student(102, "Neha"));

        Collections.sort(students);
        for (Student student : students) {
            System.out.println(student);
        }
    }
}