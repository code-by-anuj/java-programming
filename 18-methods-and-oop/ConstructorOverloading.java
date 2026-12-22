class Box {
    double length;
    double breadth;
    double height;

    Box() {
        length = 1;
        breadth = 1;
        height = 1;
    }

    Box(double side) {
        length = side;
        breadth = side;
        height = side;
    }

    Box(double length, double breadth, double height) {
        this.length = length;
        this.breadth = breadth;
        this.height = height;
    }

    double calculateVolume() {
        return length * breadth * height;
    }
}

public class ConstructorOverloading {
    public static void main(String[] args) {
        Box defaultBox = new Box();
        Box cube = new Box(5);
        Box box = new Box(2, 3, 4);

        System.out.println("Default box volume: " + defaultBox.calculateVolume());
        System.out.println("Cube volume: " + cube.calculateVolume());
        System.out.println("Box volume: " + box.calculateVolume());
    }
}