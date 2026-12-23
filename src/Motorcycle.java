public class Motorcycle extends Vehicle{
    private boolean hasSidecar;
    public Motorcycle(String brand, String model, int year, boolean hasSidecar){
        super(brand, model,year);
        this.hasSidecar=hasSidecar;
    }
    @Override
    public void startEngine(){
        System.out.println(brand+" "+model+" "+year+ "motorcycle engine started");
    }
    @Override
    public void stopEngine(){
        System.out.println(brand+" "+model+" motorcycle engine stopped");
    }
    @Override
    public void displayInfo() {
        super.displayInfo();
        System.out.println("Has sidecar: " + hasSidecar);
    }


}
