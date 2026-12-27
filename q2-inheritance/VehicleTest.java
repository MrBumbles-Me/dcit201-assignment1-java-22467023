// Name: Wumbei Ayman Saani Wumbei
// Student ID: 22467023
// Question: 2 - Inheritance

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Vehicle("GR-1234-25", 40, 10.0),
            new Trotro("GR-5678-25", 18, 5.0, "Madina to Circle"),
            new Taxi("GR-9012-25", 15.0, true),
            new IntercityBus("GR-3456-25", 50, 20.0, "VIP Jeoun"),
            new VipBus("GR-7890-25", 45, 30.0, "STC", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.println("Fare for 20 km: GHS "
                    + vehicle.calculateFare(20));
            System.out.println("--------------------------------");
        }
    }
}
