public class VowelConsonant {

    public static void main(String[] args) {

        char ag = 'a';

        if (ag == 'a' || ag == 'A' ||
            ag == 'e' || ag == 'E' ||
            ag == 'i' || ag == 'I' ||
            ag == 'o' || ag == 'O' ||
            ag == 'u' || ag == 'U') {

            System.out.println("Vowel");

        } else if ((ag >= 'a' && ag <= 'z') ||
                   (ag >= 'A' && ag <= 'Z')) {

            System.out.println("Consonant");

        } else {
            System.out.println("Invalid Character");
        }
    }
}
