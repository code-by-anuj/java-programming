public class Unboxing {
    public static void main(String[] args) {
        Integer wrappedNumber = Integer.valueOf(75);
        int number = wrappedNumber;

        System.out.println("Wrapper value: " + wrappedNumber);
        System.out.println("Primitive value: " + number);
    }
}