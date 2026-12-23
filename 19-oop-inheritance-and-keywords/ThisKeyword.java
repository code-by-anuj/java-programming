class Student {
    private String name;
    private int age;

    Student(String name, int age) {
        this.name = name;
        this.age = age;
    }

    void display() {
        System.out.println("Name: " + this.name);
        System.out.println("Age: " + this.age);
    }
}

public class ThisKeyword {
    public static void main(String[] args) {
        Student student = new Student("Anuj", 20);

        student.display();
    }
}
