package model;

public class Cab {
    private final String id;
    private final String driverName;
    private Location location;
    private boolean isAvailable;
    private final VehicleType vehicleType;

    public Cab(String id, String driverName, Location location, VehicleType vehicleType){
        this.driverName = driverName;
        this.id = id;
        this.location = location;
        this.isAvailable = true;
        this.vehicleType = vehicleType;
    }

    public String getId(){
        return id;
    }

    public String getDriverName(){
        return driverName;
    }

    public Location getLocation(){
        return location;
    }

    public boolean getIsAvailable(){
        return isAvailable;
    }

    public void assignToRide(){
        isAvailable = false;
    }

    public VehicleType getVehicleType(){
        return vehicleType;
    }

}
