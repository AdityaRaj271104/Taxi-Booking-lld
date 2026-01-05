package Service;

import java.util.HashMap;
import java.util.Map;
import model.Driver;
import model.Location;

public class DriverService {
     private final Map<String, Driver> drivers = new HashMap<>();

    public Driver regesterDriver(String id, String name){
        Driver driver = new Driver(id, name);
        drivers.put(id, driver);
        return driver;
    }

    public Driver getDriver(String id){
        return drivers.get(id);
    }

    public void triggerRideAcceptance(String Driver, Double fare, Location dropLocation){
        //send notification
    }
}
