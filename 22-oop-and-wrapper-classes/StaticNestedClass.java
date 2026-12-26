class Outer {
    private static String message = "Hello from the outer class";

    static class Nested {
        void display() {
            System.out.println(message);
        }
    }
}

public class StaticNestedClass {
    public static void main(String[] args) {
        Outer.Nested nested = new Outer.Nested();
        nested.display();
    }
}