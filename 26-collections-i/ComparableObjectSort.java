import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class ComparableObjectSort {
    static class Student implements Comparable<Student> {
        String name;
        int rollNumber;

        Student(String name, int rollNumber) {
            this.name = name;
            this.rollNumber = rollNumber;
        }

        public int compareTo(Student other) {
            return name.compareToIgnoreCase(other.name);
        }

        public String toString() {
            return rollNumber + " - " + name;
        }
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        ArrayList<Student> students = new ArrayList<>();
        int count = sc.nextInt();
        sc.nextLine();
        if (count < 0) {
            System.out.println("Invalid count");
            sc.close();
            return;
        }
        for (int i = 0; i < count; i++) {
            int rollNumber = sc.nextInt();
            sc.nextLine();
            String name = sc.nextLine();
            students.add(new Student(name, rollNumber));
        }
        Collections.sort(students);
        for (Student student : students) {
            System.out.println(student);
        }
        sc.close();
    }
}