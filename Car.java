public class Car extends Vehicle {
    private int doors;

    public Car(String brand, String model, int year, int doors) {
        super(brand, model, year);
        this.doors = doors;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " " + model + " car engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " " + model + " car engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Doors: " + doors);
    }
}