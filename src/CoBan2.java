abstract class Vehicle {
    private String name;
    private int speed;

    public Vehicle(String name, int speed) {
        this.name = name;
        this.speed = speed;
    }

    public String getName() {
        return name;
    }

    public int getSpeed() {
        return speed;
    }

    public void start() {
        System.out.println("Vehicle is starting...");
    }

    public abstract void displayInfo();
}

class Car extends Vehicle {
    public Car(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.println("Xe hoi: " + getName() + " | Toc do: " + getSpeed() + " km/h");
    }
}

class Bike extends Vehicle {
    public Bike(String name, int speed) {
        super(name, speed);
    }

    @Override
    public void displayInfo() {
        System.out.println("Xe may: " + getName() + " | Toc do: " + getSpeed() + " km/h");
    }
}

public class CoBan2 {
    public static void main(String[] args) {

        Vehicle car = new Car("Suzuki Wagon R", 120);
        Vehicle bike = new Bike("Honda Air Blade", 90);

        car.start();
        car.displayInfo();
        System.out.println("-----------------------------");

        bike.start();
        bike.displayInfo();
    }
}