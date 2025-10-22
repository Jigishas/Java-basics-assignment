package animal;

public class Main {
    public static void main(String[] args) {
        Cat cat = new Cat("Whiskers", "Meow");
        Dog dog = new Dog("Buffy", "Woof");
        System.out.println("The " + cat.getName() + " says " + cat.getSpeak());
        System.out.println("The " + dog.getName() + " says " + dog.getSpeak());
    }
}
