import java.util.Scanner;

public class FirstNonRepeatingCharacter {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter a string: ");
        String str = sc.nextLine();

        int[] frequency = new int[Character.MAX_VALUE + 1];

        for (int i = 0; i < str.length(); i++) {
            frequency[str.charAt(i)]++;
        }

        int index = -1;
        for (int i = 0; i < str.length(); i++) {
            if (frequency[str.charAt(i)] == 1) {
                index = i;
                break;
            }
        }

        if (index >= 0) {
            System.out.println("First non-repeating character: " + str.charAt(index));
        } else {
            System.out.println("No non-repeating character");
        }

        sc.close();
    }
}
