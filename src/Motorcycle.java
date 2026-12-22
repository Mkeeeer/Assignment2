public class Motorcycle extends Vehicle {
    private boolean Sidecar;
    public Motorcycle(String brand, int year, boolean Sidecar) {
        super(brand, year);
        this.Sidecar=Sidecar;
    }
    @Override
    public void startEngine(){
        System.out.println("Motorcycle engine started");
    }
    @Override
    public void stopEngine(){
        System.out.println("Motorcycle engine stopped");
    }
}