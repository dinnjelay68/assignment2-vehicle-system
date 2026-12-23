public class Main {
    public static void main(String[] args) {
        Driver driver1 = new Driver("Aruzhan", "KZ-10492");
        Driver driver2 = new Driver("Daniyar", "KZ-88321");

        Vehicle car = new Car("Toyota", "Camry", 2023, 4);
        Vehicle motorcycle = new Motorcycle("Yamaha", "MT-07", 2022, false);
        Vehicle truck = new Truck("Volvo", "FH16", 2024, 25.0);

        car.setDriver(driver1);
        truck.setDriver(driver2);

        Vehicle[] fleet = {car, motorcycle, truck};

        for (Vehicle vehicle : fleet) {
            vehicle.displayInfo();
            vehicle.startEngine();
            vehicle.stopEngine();
            System.out.println("---");
        }

        motorcycle.setDriver(driver1);
        motorcycle.displayInfo();
    }
}