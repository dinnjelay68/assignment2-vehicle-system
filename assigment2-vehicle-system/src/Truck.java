public class Truck extends Vehicle {
    private double payloadCapacityTons;

    public Truck(String brand, String model, int year, double payloadCapacityTons) {
        super(brand, model, year);
        this.payloadCapacityTons = payloadCapacityTons;
    }

    @Override
    public void startEngine() {
        System.out.println(brand + " " + model + " truck engine started.");
    }

    @Override
    public void stopEngine() {
        System.out.println(brand + " " + model + " truck engine stopped.");
    }

    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Payload capacity: " + payloadCapacityTons + " tons");
    }
}