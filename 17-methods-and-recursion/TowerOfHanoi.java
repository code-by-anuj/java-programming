import java.util.Scanner;

public class TowerOfHanoi {
    static void solve(int disks, char from, char auxiliary, char to) {
        if (disks == 0) return;
        solve(disks - 1, from, to, auxiliary);
        System.out.println("Move disk " + disks + " from " + from + " to " + to);
        solve(disks - 1, auxiliary, from, to);
    }

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int disks = sc.nextInt();
        if (disks < 0 || disks > 20) {
            System.out.println("Enter a disk count from 0 to 20");
        } else {
            solve(disks, 'A', 'B', 'C');
        }
        sc.close();
    }
}