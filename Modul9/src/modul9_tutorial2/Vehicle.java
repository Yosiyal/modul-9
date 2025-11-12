package modul9_tutorial2;

public class Vehicle {
    private String name;

    public Vehicle(String name) {
        this.name = name;
    }

    public void display() {
        System.out.println("Vehicle: " + name);
    }

    public String getName() {
        return name;
    }
}
