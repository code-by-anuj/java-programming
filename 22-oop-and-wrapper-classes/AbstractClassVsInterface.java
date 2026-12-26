abstract class Animal {
    abstract void sound();

    void sleep() {
        System.out.println("Animal is sleeping");
    }
}

interface Pet {
    void play();
}

class Dog extends Animal implements Pet {
    void sound() {
        System.out.println("Dog barks");
    }

    public void play() {
        System.out.println("Dog is playing");
    }
}

public class AbstractClassVsInterface {
    public static void main(String[] args) {
        Dog dog = new Dog();
        dog.sound();
        dog.sleep();
        dog.play();
    }
}