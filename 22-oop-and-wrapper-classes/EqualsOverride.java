import java.util.Objects;

class Product {
    int id;
    String name;

    Product(int id, String name) {
        this.id = id;
        this.name = name;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof Product)) {
            return false;
        }
        Product other = (Product) obj;
        return id == other.id && Objects.equals(name, other.name);
    }
}

public class EqualsOverride {
    public static void main(String[] args) {
        Product first = new Product(1, "Laptop");
        Product second = new Product(1, "Laptop");

        System.out.println(first.equals(second));
    }
}