import java.util.Scanner;

class Student {
    int rollNumber;
    String name;
    double marks;

    void displayDetails() {
        System.out.println("Roll number: " + rollNumber);
        System.out.println("Name: " + name);
        System.out.println("Marks: " + marks);
    }
}

public class StudentObjects {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        Student student = new Student();

        System.out.print("Enter roll number: ");
        student.rollNumber = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter name: ");
        student.name = sc.nextLine();

        System.out.print("Enter marks: ");
        student.marks = sc.nextDouble();

        System.out.println("\nStudent details:");
        student.displayDetails();

        sc.close();
    }
}