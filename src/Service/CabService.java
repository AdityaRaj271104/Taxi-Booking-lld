package Service;
import model.Cab;
import model.Location;
import model.VehicleType;

import java.util.*;


public class CabService {
    private final List<Cab> cabs = new ArrayList<>();

    public void registerCab(String id, String driverName, Location location, VehicleType vehicleType){
        cabs.add(new Cab(id, driverName, location, vehicleType));
    }
    public Cab getCab(int index){
        return cabs.get(index);

    }

    public List<Cab> findNearestAvailableCab(Location riderLocation, VehicleType vehicleType){
        double minDistance = Double.MAX_VALUE;
        List<Cab> nearestCabs = new ArrayList<>();
        for(Cab cab: cabs){
            if(cab.getIsAvailable() && cab.getVehicleType() == vehicleType){
               double distance =  cab.getLocation().distanceTo(riderLocation);

               if(distance < minDistance){
                nearestCabs.add(cab);
               }
            }
        }

        return nearestCabs;
        
    }

}
