import java.util.ArrayList;
import java.util.Comparator;
import java.util.Scanner;

public class ComparatorObjectSort {
    static class Student {
        String name;
        int age;

        Student(String name, int age) {
            this.name = name;
            this.age = age;
        }

        public String toString() {
            return name + " - " + age;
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
            String name = sc.nextLine();
            int age = sc.nextInt();
            sc.nextLine();
            students.add(new Student(name, age));
        }
        students.sort(Comparator.comparingInt(student -> student.age));
        for (Student student : students) {
            System.out.println(student);
        }
        sc.close();
    }
}