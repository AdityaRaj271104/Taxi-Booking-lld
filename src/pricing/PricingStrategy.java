package pricing;

import model.Location;
import model.VehicleType;

public interface PricingStrategy {
    double calculateFare(Location from, Location to, VehicleType vehicleType);
}
