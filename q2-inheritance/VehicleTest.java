import java.util.Locale;

public class VehicleTest {
    public static void main(String[] args) {
        Vehicle[] fleet = {
            new Trotro("GR-1234-24", 15, 5.0, "Circle - Madina"),
            new Taxi("GW-4410-23", 10.0, true),
            new IntercityBus("GT-8821-25", 45, 30.0, "STC"),
            new VipBus("GE-9002-26", 36, 40.0, "VIP Jeoun", true)
        };

        double distanceKm = 20.0;

        for (Vehicle vehicle : fleet) {
            double fare = vehicle.calculateFare(distanceKm);
            System.out.printf(
                Locale.US,
                "%s | %.0fkm Fare: GHS %.2f%n",
                vehicle.getDetails(),
                distanceKm,
                fare
            );
        }
    }
}