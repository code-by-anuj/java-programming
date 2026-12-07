public class DivisibilityCheck {

    public static void main(String[] args) {

        int n = 646435;

        if (n % 5 == 0 && n % 11 == 0) {
            System.out.println("Divisible");
        } else {
            System.out.println("Not Divisible");
        }
    }
}
