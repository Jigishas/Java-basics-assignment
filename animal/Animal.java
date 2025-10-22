package animal;

public class Animal {
    private String name;

    // Constructor (removed static)
    public Animal(String name) {
        this.name = name;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }
}

class Cat extends Animal {
    private String speak;

    // Constructor
    public Cat(String name, String speak) {
        super(name);
        this.speak = speak;
    }

    // Getter methods (fixed to return values)
    @Override
    public String getName() {
        return super.getName(); // Return the actual name
    }

    public String getSpeak() { // Renamed for convention
        return this.speak; // Return the speak value
    }

    // Setter methods
    public void setSpeak(String speak) { // Renamed
        this.speak = speak;
    }
}

class Dog extends Animal {
    private String speak;

    // Constructor
    public Dog(String name, String speak) {
        super(name);
        this.speak = speak;
    }

    // Getter methods (fixed)
    @Override
    public String getName() {
        return super.getName(); // Return the actual name
    }

    public String getSpeak() { // Renamed
        return this.speak; // Return the speak value
    }

    // Setter methods
    public void setSpeak(String speak) { // Renamed
        this.speak = speak;
    }
}
