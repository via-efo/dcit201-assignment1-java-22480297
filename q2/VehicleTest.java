
public class VehicleTest {

    public static void main(String[] args) {

        // Creating the vehicles
        Trotro trotro = new Trotro("GR-1234-24", 15, 10.0, "Madina - Circle");

        Taxi taxi = new Taxi("GR-5678-24", 15.0, true);

        IntercityBus bus = new IntercityBus("AS-2345-24", 40, 50.0, "STC");

        VipBus vip = new VipBus("GT-6789-24", 30, 80.0, "VIP Jeoun", true);

        // Storing the vehicles in an array
        Vehicle[] vehicles = {trotro, taxi, bus, vip};

        // Printing details and fares
        for (int i = 0; i < vehicles.length; i++) {

            System.out.println(vehicles[i].getDetails());

            System.out.println("Fare for 20 km: GHS "
                    + vehicles[i].calculateFare(20));

            System.out.println();
        }
    }
}
