

public class ReactorComponent {
    private String name;
    private double mass; // in cubic meters
    private double temperature; // in Celsius
    

    // Constructor
    public ReactorComponent(String name, double mass, double temperature) {
        this.name = name;
        this.mass = mass;
        this.temperature = temperature;
    }

    // Getter methods
    public String getName() {
        return name;
    }

    public double getMass() {
        return mass;
    }

    public double getTemperature() {
        return temperature;
    }

   

    // Setter methods
    public void setName(String name) {
        this.name = name;
    }

    public void setMass(double volume) {
        this.mass = mass;
    }

    public void setTemperature(double temperature) {
        this.temperature = temperature;
    }

    public void displayInfo() {
        System.out.println("Component Name: " + name);
        System.out.println("Mass (cubic meters): " + mass);
        System.out.println("Temperature (Celsius): " + temperature);
    }

    public static void main(String[] args) {
        
    }
}