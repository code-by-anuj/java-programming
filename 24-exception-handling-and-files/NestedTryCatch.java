public class NestedTryCatch {
    public static void main(String[] args) {
        try {
            int[] numbers = {10, 20, 30};

            try {
                int result = numbers[1] / 0;
                System.out.println(result);
            } catch (ArithmeticException e) {
                System.out.println("Cannot divide by zero.");
            }

            System.out.println(numbers[5]);
        } catch (ArrayIndexOutOfBoundsException e) {
            System.out.println("The requested array position does not exist.");
        }
    }
}