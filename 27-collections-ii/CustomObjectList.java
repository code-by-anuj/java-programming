import java.util.ArrayList;
import java.util.List;

class Book {
    private int id;
    private String title;

    Book(int id, String title) {
        this.id = id;
        this.title = title;
    }

    public String toString() {
        return id + " - " + title;
    }
}

public class CustomObjectList {
    public static void main(String[] args) {
        List<Book> books = new ArrayList<>();
        books.add(new Book(1, "Java Basics"));
        books.add(new Book(2, "Data Structures"));
        books.add(new Book(3, "Object Oriented Java"));

        for (Book book : books) {
            System.out.println(book);
        }
    }
}