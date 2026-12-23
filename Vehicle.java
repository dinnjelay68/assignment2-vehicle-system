abstract class Vehicle{
    protected String brand;
    protected int year;
    protected String model;
    private Driver driver;

    public Vehicle(String brand, String model,int year){
        this.brand=brand;
        this.model=model;
        this.year=year;
    }
    public void setDriver(Driver driver){
        this.driver=driver;
    }
    public Driver getDriver(){
        return driver;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo(){
        System.out.println(year+" "+brand+" "+model);
        if(driver!=null){
            driver.displayDriverInfo();
        }
        else{
            System.out.println("Driver:unassigned");
        }
    }
}
