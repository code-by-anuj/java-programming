public class VotingEligibility {

    public static void main(String[] args) {

        int age = 54;

        if (age >= 18) {
            System.out.println("Eligible for Voting");
        } else if (age < 0) {
            System.out.println("Invalid Age");
        } else {
            System.out.println("Not Eligible for Voting");
        }
    }
}
