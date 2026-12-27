public class HandleNullPointer {
    public static void main(String[] args) {
        String name = null;

        try {
            System.out.println("Name length: " + name.length());
        } catch (NullPointerException e) {
            System.out.println("Cannot use a method on a null reference.");
        }
    }
}