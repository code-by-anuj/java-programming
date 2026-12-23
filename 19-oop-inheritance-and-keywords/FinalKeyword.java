final class Utility {
    void display() {
        System.out.println("This is a final class.");
    }
}

class Parent {
    final void show() {
        System.out.println("This is a final method.");
    }
}

class Child extends Parent {
}

public class FinalKeyword {
    public static void main(String[] args) {
        final int number = 100;

        System.out.println("Final variable: " + number);

        Child child = new Child();
        child.show();

        Utility utility = new Utility();
        utility.display();
    }
}
