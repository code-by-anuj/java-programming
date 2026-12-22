public class PassByValue {
    public static void changeValue(int number) {
        number = 100;
        System.out.println("Value inside method: " + number);
    }

    public static void main(String[] args) {
        int value = 50;

        System.out.println("Value before method call: " + value);
        changeValue(value);
        System.out.println("Value after method call: " + value);
    }
}