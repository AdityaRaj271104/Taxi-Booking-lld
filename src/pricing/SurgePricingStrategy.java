package pricing;

import model.Location;
import model.VehicleType;

public class SurgePricingStrategy implements PricingStrategy {
    private final int demandCount;

    public SurgePricingStrategy(int demandCount){
        this.demandCount = demandCount;
    }

    @Override
    public double calculateFare(Location from, Location to, VehicleType vehicleType) {
        
        double baseRatePerKm;
        
        switch(vehicleType){
            case BIKE:
                baseRatePerKm = 2.0;
                break;
            case AUTO:
                baseRatePerKm = 4.0;
                break;
            case SEDAN:
                baseRatePerKm = 8.0;
                break;
            case SUV:
                baseRatePerKm = 10.0;
                break;
            default: 
                baseRatePerKm = 1.0;
        }
        double distance = from.distanceTo(to);

        double surgeMultiplier = 1 + (demandCount/10.0);

        return baseRatePerKm * distance* surgeMultiplier;
    }

}
