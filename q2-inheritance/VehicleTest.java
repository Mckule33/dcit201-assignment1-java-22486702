/*
 Name: Mawulawoe Kodjo Kulekpo
 Student ID: 22486702
 Question: 2 - Inheritance
*/

public class VehicleTest {

    public static void main(String[] args) {

        Vehicle[] vehicles = {
            new Trotro("GR-9070-24", 15, 10.00, "Accra-Kasoa"),
            new Taxi("GT-5678-24", 20.00, true),
            new IntercityBus("GW-9012-24", 50, 40.00, "STC"),
            new VipBus("GV-3456-24", 30, 60.00, "VIP Jeoun", true)
        };

        for (Vehicle vehicle : vehicles) {
            System.out.println(vehicle.getDetails());
            System.out.printf("Fare for 20 km: GHS %.2f%n",
                    vehicle.calculateFare(20));
            System.out.println();
        }
    }
}