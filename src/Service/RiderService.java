package Service;
import model.Rider;
import java.util.*;

public class RiderService {
    private final Map<String, Rider> riders = new HashMap<>();

    public Rider regesterRider(String id, String name){
        Rider rider = new Rider(id, name);
        riders.put(id, rider);
        return rider;
    }

    public Rider getRider(String id){
        return riders.get(id);
    }
}
