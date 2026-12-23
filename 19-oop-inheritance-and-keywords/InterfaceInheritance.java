interface Printable {
    void print();
}

interface Showable {
    void show();
}

class Document implements Printable, Showable {
    @Override
    public void print() {
        System.out.println("Printing document.");
    }

    @Override
    public void show() {
        System.out.println("Displaying document.");
    }
}

public class InterfaceInheritance {
    public static void main(String[] args) {
        Document document = new Document();

        document.print();
        document.show();
    }
}
