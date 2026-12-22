public class Main {
    public static void main(String[] args) {
        Car car=new Car("Toyota", 2026, 8, "Petrol");
        Motorcycle motorcycle=new Motorcycle("Hondatiger", 2030, false);
        Truck truck=new Truck("Volvo", 2009, 67.0, 3);
        Driver driver1=new Driver("Respect", "122323");
        Driver driver2=new Driver("Sigma", "676767");
        car.setDriver(driver1);
        motorcycle.setDriver(driver2);
        truck.setDriver(driver1);
        Vehicle[] vehicles={car,motorcycle,truck};
        for (int i=0; i<vehicles.length; i++) {
            vehicles[i].startEngine();
            vehicles[i].displayInfo();
            vehicles[i].stopEngine();
            vehicles[i].showDriver();
            System.out.println();
        }
    }
}