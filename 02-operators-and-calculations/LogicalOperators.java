public class LogicalOperators {
    public static void main(String[] args) {

        int a = 10;
        int b = 20;

        // Relational operators
        System.out.println("Equal: " + (a == b));
        System.out.println("Not Equal: " + (a != b));
        System.out.println("Greater Than: " + (a > b));
        System.out.println("Less Than: " + (a < b));
        System.out.println("Greater or Equal: " + (a >= b));
        System.out.println("Less or Equal: " + (a <= b));

        // Logical operators
        System.out.println("AND: " + (a > 0 && b > 0));
        System.out.println("OR: " + (a > 0 || b < 0));
        System.out.println("NOT: " + !(a < b));
    }
}
