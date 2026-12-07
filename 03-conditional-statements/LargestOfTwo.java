public class LargestOfTwo {

    public static void main(String[] args) {

        int a = 98654;
        int b = 98556;

        if (a > b) {
            System.out.println(a + " is Largest");
        } else if (a < b) {
            System.out.println(b + " is Largest");
        } else {
            System.out.println("Both are Equal");
        }
    }
}
