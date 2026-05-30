package isp.lab6.exercise2;

public class Exercise2 {
    public static void main(String[] args) {
        VehicleRegistry registry = new VehicleRegistry();

        Vehicle v1 = new Vehicle("VIN001", "CJ01ABC", "Dacia", "Logan", 2020);
        Vehicle v2 = new Vehicle("VIN002", "CJ02ABC", "BMW", "X5", 2022);
        Vehicle v3 = new Vehicle("VIN001", "CJ99XYZ", "Audi", "A4", 2021);

        registry.addVehicle(v1);
        registry.addVehicle(v2);
        registry.addVehicle(v3);

        registry.displayVehicles();

        System.out.println("Contains VIN001: " + registry.containsVehicle("VIN001"));

        registry.removeVehicle("VIN002");

        registry.displayVehicles();
    }
}