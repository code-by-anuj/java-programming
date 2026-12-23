class Parent {
    Parent() {
        System.out.println("Parent constructor called.");
    }

    void display() {
        System.out.println("Parent display method.");
    }
}

class Child extends Parent {
    Child() {
        super();
        System.out.println("Child constructor called.");
    }

    @Override
    void display() {
        super.display();
        System.out.println("Child display method.");
    }
}

public class SuperKeyword {
    public static void main(String[] args) {
        Child child = new Child();

        child.display();
    }
}
