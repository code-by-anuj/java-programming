public class VarargsExample {
    public static int calculateSum(int... numbers) {
        int sum = 0;

        for (int number : numbers) {
            sum += number;
        }

        return sum;
    }

    public static void main(String[] args) {
        System.out.println("Sum of 2 numbers: " + calculateSum(10, 20));
        System.out.println("Sum of 4 numbers: " + calculateSum(10, 20, 30, 40));
        System.out.println("Sum of 5 numbers: " + calculateSum(1, 2, 3, 4, 5));
    }
}