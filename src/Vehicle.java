public abstract class Vehicle{
    private String brand;
    private int year;
    private Driver driver;
    public Vehicle(String brand, int year){
        this.brand=brand;
        this.year=year;
    }
    public abstract void startEngine();
    public abstract void stopEngine();
    public void displayInfo(){
        System.out.println("brand: "+brand);
        System.out.println("year: "+year);
    }
    public void setDriver(Driver driver){
        this.driver=driver;
    }
    public void showDriver(){
        if (driver !=null){
            driver.displayDriverInfo();
        }
    }
}