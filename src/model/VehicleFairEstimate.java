package model;

public class VehicleFairEstimate {
    private final VehicleType vehicleType;
    private final double estimatedPrice;

    public VehicleFairEstimate(VehicleType vehicleType, double estimatedPrice){
        this.vehicleType = vehicleType;
        this.estimatedPrice = estimatedPrice;
    }

    public VehicleType getVehicleType(){
        return vehicleType;
    }

    public double getEstimatedPrice(){
        return estimatedPrice;
    }

    @Override
    public String toString(){
        return vehicleType +"  - $"+ estimatedPrice;
    }

}
