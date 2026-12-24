import java.util.Scanner;

class Book {
    String title;
    double cost;

    Book(String title, double cost) {
        this.title = title;
        this.cost = cost;
    }

    void display() {
        System.out.println(title + " - " + cost);
    }
}

public class BookCostBubbleSort {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of books: ");
        int n = sc.nextInt();
        sc.nextLine();

        Book[] books = new Book[n];

        for (int i = 0; i < n; i++) {
            System.out.print("Enter book title: ");
            String title = sc.nextLine();

            System.out.print("Enter book cost: ");
            double cost = sc.nextDouble();
            sc.nextLine();

            books[i] = new Book(title, cost);
        }

        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (books[j].cost > books[j + 1].cost) {
                    Book temp = books[j];
                    books[j] = books[j + 1];
                    books[j + 1] = temp;
                }
            }
        }

        System.out.println("Books sorted by cost:");
        for (Book book : books) {
            book.display();
        }

        sc.close();
    }
}
